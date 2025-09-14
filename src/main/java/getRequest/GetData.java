package getRequest;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class GetData {
	
	public static Response resp=RestAssured.get("https://reqres.in/api/users/2");
	
	public static void getStatusCode()
	{
		RestAssured.given().header("x-api-key","reqres-free-v1");
		System.out.println("Status Code Is"+resp.getStatusCode());
	}
	
	public static void getBody()
	{
		RestAssured.given().header("x-api-key","reqres-free-v1");
		System.out.println("Body Is as Follows\n");
		System.out.println("Status Code Is"+resp.asString());
	}
	
	
	public static void main(String args[])
	{
			getStatusCode();
			
			getBody();
	}
}
