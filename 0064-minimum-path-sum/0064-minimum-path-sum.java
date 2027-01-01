class Solution {
    public int minPathSum(int[][] grid) {
        
        int m = grid.length ; 
        int n = grid[0].length ;

        int[][] dp = new int[m][n];

        for(int i =0; i < m; i++){
            for(int j = 0 ; j < n; j++){
                dp[i][j] = -1 ;
            }
        }

        return f(0,0,m,n,grid,dp);
    }
    public int f(int i , int j, int m, int n , int[][] grid , int[][] dp  ){

        if( i >= m || j >= n){
            return Integer.MAX_VALUE / 2;
        }

        if( i == m-1 && j == n-1){
            return grid[i][j];
        }

        if( dp[i][j] != -1){ // memoization check , or memo CHECK !
            return dp[i][j];
        }

        int down = grid[i][j] + f(i+1 , j , m , n , grid , dp);
        int right = grid[i][j]+ f(i , j+1 , m , n , grid , dp );

        return dp[i][j] = Math.min(right , down );
    }
}




/**

        int m = grid.length;  // rows
        int n = grid[0].length ; // cols

        for(int i =1 ; i < m ; i++){
            grid[i][0] += grid[i-1][0];
        }

        // 1st row
        for(int j =1; j < n; j++ ){
            grid[0][j] += grid[0][j-1];  // 0 - row same and , j-1 = col change 
        }

        for(int i = 1; i < m; i++){
            for(int j = 1; j < n; j++){

                grid[i][j] += Math.min(grid[i-1][j],grid[i][j-1]) ; 
            }
        }
        
        return grid[m-1][n-1];

 */


/**

        int ans =Integer.MAX_VALUE; 
        
        int m = grid.length ;
        int n = grid[0].length ; 
        int sum = 0 ;

        for(int i =0 ; i < grid.length ; i++){
            for(int j =0  ; j < grid[0].length ; j++){
                // right and down
                int a = grid[i][0];
                int b = grid[i][1]; 
                sum += a;
                sum += b;
                if(j == grid[m-1][n-1]){
                    
                    sum =0 ;
                }
            }
            if(sum < ans ){
                ans = sum; 
            }
        }
        return ans ; 



 */


 /**
 correct brutr force 
 
 class Solution {

    int ans = Integer.MAX_VALUE;

    public int minPathSum(int[][] grid) {

        findPath(grid, 0, 0, 0);

        return ans;
    }

    public void findPath(int[][] grid, int i, int j, int sum) {

        int m = grid.length;
        int n = grid[0].length;

        // Out of bounds
        if(i >= m || j >= n){
            return;
        }

        sum += grid[i][j];

        // Destination reached
        if(i == m-1 && j == n-1){

            ans = Math.min(ans, sum);
            return;
        }

        // Right
        findPath(grid, i, j+1, sum);

        // Down
        findPath(grid, i+1, j, sum);
    }
}
 */