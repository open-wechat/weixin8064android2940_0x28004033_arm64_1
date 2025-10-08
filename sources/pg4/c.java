package pg4;

import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class c extends x95.a {

    /* renamed from: d, reason: collision with root package name */
    public String f327115d = "";

    public c(String str) {
        HashMap map = new HashMap();
        map.put("pin", str);
        setRequestData(map);
    }

    @Override // x95.a
    public int K() {
        return 3;
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        this.f327115d = jSONObject.optString("payu_reference");
    }
}
