package pg4;

import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class d extends x95.a {
    public d(String str, String str2) {
        HashMap map = new HashMap();
        map.put("payu_reference", str);
        map.put("new_pin", str2);
        setRequestData(map);
    }

    @Override // x95.a
    public int K() {
        return 19;
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        jSONObject.optString("payu_reference");
    }
}
