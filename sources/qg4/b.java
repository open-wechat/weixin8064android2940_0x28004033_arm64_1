package qg4;

import gl.d4;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class b extends x95.a {

    /* renamed from: d, reason: collision with root package name */
    public boolean f336928d;

    /* renamed from: e, reason: collision with root package name */
    public String f336929e;

    public b(String str, String str2, String str3) {
        HashMap map = new HashMap();
        map.put(d4.COL_ID, str2);
        map.put("answer", str3);
        map.put("payu_reference", str);
        setRequestData(map);
    }

    @Override // x95.a
    public int K() {
        return 18;
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        this.f336928d = jSONObject.optBoolean("verified");
        this.f336929e = jSONObject.optString("payu_reference");
    }
}
