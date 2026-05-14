

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();

        // 1. 숫자별 빈도 세기
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // 2. key들을 리스트로 만들기
        List<Integer> list = new ArrayList<>(map.keySet());

        // 3. 빈도 기준으로 내림차순 정렬
        list.sort((a, b) -> map.get(b) - map.get(a));

        // 4. 앞에서 k개 뽑기
        int[] answer = new int[k];

        for (int i = 0; i < k; i++) {
            answer[i] = list.get(i);
        }

        return answer;
    }
}