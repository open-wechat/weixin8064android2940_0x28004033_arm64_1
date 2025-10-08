package ig4;

import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class c extends x95.a {
    public c(String str, String str2) {
        HashMap map = new HashMap();
        map.put("bind_serial", str);
        map.put("payu_reference", "" + str2);
        setRequestData(map);
    }

    @Override // x95.a
    public int K() {
        return 6;
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
    }
}
