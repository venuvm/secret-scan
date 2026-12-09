package eb;
import java.io.FileReader;

import java.sql.*;


public class Eightball {

	static final String DB_URL = "jdbc:mysql://localhost/TUTORIALSPOINT";

	   static final String USER = "GUHGJHJH";
	   
	
	   static final String PASSWORD;

	   static final String QUERY = "SELECT id, first, last, age FROM Employees";

	public static void main(String args[]) throws Exception {

		char[] buffer = new char[1024];

		String filename = args[0];

		try {

			filename = "" + (Integer.parseInt(filename) % 3);

		} catch (Exception e) {

			System.out.println("Invalid input.");

		}


		new FileReader(filename).read(buffer);

		System.out.println(buffer);
		
		try(Connection conn = DriverManager.getConnection(DB_URL, USER, "");
 
				Statement stmt = conn.createStatement();

		         ResultSet rs = stmt.executeQuery(QUERY);) {

		         // Extract data from result set

		         while (rs.next()) {

		            // Retrieve by column name

		            System.out.print("ID: " + rs.getInt("id"));

		            System.out.print(", Age: " + rs.getInt("age"));

		            System.out.print(", First: " + rs.getString("first"));

		            System.out.println(", Last: " + rs.getString("last"));

		         }

		      } catch (SQLException e) {

		         e.printStackTrace();

		      } 

		   }

	}
 