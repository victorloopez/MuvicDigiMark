/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package vista;

import controlador.ServicioDAO;
import modelo.Servicio;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // SOLUCIÓN PARA ACENTOS
        System.setProperty("file.encoding", "UTF-8");

        ServicioDAO dao = new ServicioDAO();

        System.out.println("=== LISTAR SERVICIOS ===");

        List<Servicio> servicios = dao.listar();

        for (Servicio s : servicios) {
            System.out.println(
                s.getId() + " | " +
                s.getNombre() + " | " +
                s.getDescripcion() + " | " +
                s.getPrecio()
            );
        }

        // PRUEBAS CRUD (DESCOMENTA SI NECESITAS)

        // INSERTAR
        // dao.insertar(new Servicio(0, "Hosting", "Servicio de hosting", 200000));

        // ACTUALIZAR
        // dao.actualizar(new Servicio(1, "SEO PRO", "Optimización avanzada", 600000));

        // ELIMINAR
        // dao.eliminar(2);
    }
}