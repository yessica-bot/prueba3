package cl.duoc.viviendas.dao;

import cl.duoc.viviendas.conexion.ConexionBD;
import cl.duoc.viviendas.model.Vivienda;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.sql.PreparedStatement;
import cl.duoc.viviendas.model.Departamento;
import cl.duoc.viviendas.model.Casa;

public class ViviendaDAOImpl implements  ViviendaDAO{

    @Override
    public List<Vivienda> obtenerTodos() throws PersistenciaException {

        List<Vivienda> lista = new ArrayList<>();

        try {

            Connection con = ConexionBD.getConnection();

            String sql = "SELECT * FROM vivienda";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Vivienda vivienda;

                int idTipo = rs.getInt("id_tipo");

                if (idTipo == 1) {

                    vivienda = new Departamento(
                            rs.getString("codigo"),
                            rs.getDouble("superficie"),
                            rs.getInt("habitaciones"),
                            rs.getInt("piso"),
                            rs.getBoolean("gasto_comun_al_dia"),
                            rs.getBoolean("estacionamiento")
                    );

                } else {

                    vivienda = new Casa(
                            rs.getString("codigo"),
                            rs.getDouble("superficie"),
                            rs.getInt("habitaciones"),
                            rs.getBoolean("patio")
                    );

                }

                vivienda.setId(rs.getInt("id"));

                lista.add(vivienda);
            }

        } catch (SQLException e) {

            throw new PersistenciaException(
                    "Error al obtener las viviendas", e);
        }

        return lista;
    }


    @Override
    public void insertar(Vivienda vivienda) throws PersistenciaException {

        try {

            Connection con = ConexionBD.getConnection();

            String sql =
                    "INSERT INTO vivienda " +
                            "(id_tipo, codigo, superficie, habitaciones, " +
                            "piso, gasto_comun_al_dia, estacionamiento, patio) " +
                            "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            if (vivienda instanceof Departamento) {

                Departamento d = (Departamento) vivienda;

                ps.setInt(1, 1); // Departamento
                ps.setString(2, d.getCodigo());
                ps.setDouble(3, d.getSuperficie());
                ps.setInt(4, d.getHabitaciones());
                ps.setInt(5, d.getPiso());
                ps.setBoolean(6, d.isGastoComunAlDia());
                ps.setBoolean(7, d.isEstacionamiento());
                ps.setNull(8, java.sql.Types.BOOLEAN);

            } else if (vivienda instanceof Casa) {

                Casa c = (Casa) vivienda;

                ps.setInt(1, 2); // Casa
                ps.setString(2, c.getCodigo());
                ps.setDouble(3, c.getSuperficie());
                ps.setInt(4, c.getHabitaciones());
                ps.setNull(5, java.sql.Types.INTEGER);
                ps.setNull(6, java.sql.Types.BOOLEAN);
                ps.setNull(7, java.sql.Types.BOOLEAN);
                ps.setBoolean(8, c.isPatio());
            }

            ps.executeUpdate();

            ps.close();
            con.close();

        } /*catch (SQLException e) {

            throw new PersistenciaException(
                    "Error al insertar vivienda", e);
        }*/
        catch (SQLException e) {

            e.printStackTrace();

            throw new PersistenciaException(
                    "Error al insertar vivienda: "
                            + e.getMessage(), e);
        }
    }

    @Override
    public void actualizar(Vivienda vivienda) throws PersistenciaException {

        try {

            Connection con = ConexionBD.getConnection();

            String sql =
                    "UPDATE vivienda SET " +
                            "id_tipo = ?, " +
                            "codigo = ?, " +
                            "superficie = ?, " +
                            "habitaciones = ?, " +
                            "piso = ?, " +
                            "gasto_comun_al_dia = ?, " +
                            "estacionamiento = ?, " +
                            "patio = ? " +
                            "WHERE id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            if (vivienda instanceof Departamento) {

                Departamento d = (Departamento) vivienda;

                ps.setInt(1, 1);
                ps.setString(2, d.getCodigo());
                ps.setDouble(3, d.getSuperficie());
                ps.setInt(4, d.getHabitaciones());
                ps.setInt(5, d.getPiso());
                ps.setBoolean(6, d.isGastoComunAlDia());
                ps.setBoolean(7, d.isEstacionamiento());
                ps.setNull(8, java.sql.Types.BOOLEAN);

            } else if (vivienda instanceof Casa) {

                Casa c = (Casa) vivienda;

                ps.setInt(1, 2);
                ps.setString(2, c.getCodigo());
                ps.setDouble(3, c.getSuperficie());
                ps.setInt(4, c.getHabitaciones());
                ps.setNull(5, java.sql.Types.INTEGER);
                ps.setNull(6, java.sql.Types.BOOLEAN);
                ps.setNull(7, java.sql.Types.BOOLEAN);
                ps.setBoolean(8, c.isPatio());
            }

            ps.setInt(9, vivienda.getId());

            ps.executeUpdate();

            ps.close();
            con.close();

        } catch (SQLException e) {

            throw new PersistenciaException(
                    "Error al actualizar vivienda", e);
        }
    }

    @Override
    public void eliminar(int id) throws PersistenciaException {

        try {

            Connection con = ConexionBD.getConnection();

            String sql = "DELETE FROM vivienda WHERE id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            ps.close();
            con.close();

        } catch (SQLException e) {

            throw new PersistenciaException(
                    "Error al eliminar vivienda", e);
        }
    }
}
