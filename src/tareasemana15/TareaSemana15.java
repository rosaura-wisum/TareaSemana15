/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tareasemana15;

/**
 *
 * @author USUARIO
 */
public class TareaSemana15 {
    public static void main(String[] args) {
    // CREACION DE COLECCION
       String [][] contactos={
           {"Angel Vasquez","0967308848"},
               {"Maribel Arevalo" ,"0999201782" },
               {"Alejandra Andino","0994272239"}
       };
    
         // Instanciar Datos
        GestionContactos datos =new GestionContactos();
        
        //Mostrar inforacion almacenada
        System.out.println("---CONTACTOS GUARDADOS---");
        System.out.println(datos.mostrarContacto(contactos[0][0], contactos[0][1]));
        System.out.println(datos.mostrarContacto(contactos[1][0], contactos[1][1]));
        System.out.println(datos.mostrarContacto(contactos[2][0], contactos[2][1]));
        
        //Operacion Basica:Contar contactos
                int total= datos.contarContactos(contactos);
                System.out.println("\nTotal de contactos:"+ total);
                
                //Operacion basica Buscar contacto
                System.out.println("\n---BÚSQUEDA DE CONTACTOS---");
                System.out.println(datos.buscarContacto("Maribel Arevalo",contactos));
                System.out.println(datos.buscarContacto("Veronica Lopez",contactos));
                
    }
}

