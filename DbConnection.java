package BusResv;

import java.sql.*;

public class DbConnection {
	private static final String url = "jdbc:mysql://127.0.0.1:3306/busresv";
	private static final String user = "root";
	private static final String password = "@05052005Santhosh";
	
	public static Connection getConnection() throws SQLException{
		return  DriverManager.getConnection(url,user,password);
	}

}
