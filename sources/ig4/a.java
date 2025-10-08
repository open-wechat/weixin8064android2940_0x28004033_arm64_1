package ig4;

import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class a extends x95.a {
    public a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        HashMap map = new HashMap();
        map.put("bank_type", str);
        map.put("information", str2);
        map.put("name_on_card", str3);
        map.put("card_number", str4);
        map.put("card_expiry", str5);
        map.put("description", str6);
        map.put("cvv", str7);
        map.put("pin", str8);
        setRequestData(map);
    }

    @Override // x95.a
    public int K() {
        return 0;
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
    }
}
