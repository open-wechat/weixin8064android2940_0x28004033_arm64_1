package qg4;

import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class c extends x95.a {

    /* renamed from: d, reason: collision with root package name */
    public String f336930d;

    /* renamed from: e, reason: collision with root package name */
    public String f336931e;

    public c(String str) {
        HashMap map = new HashMap();
        boolean z16 = x8.f182599a;
        map.put("payu_reference", str == null ? "" : str);
        setRequestData(map);
    }

    @Override // x95.a
    public int K() {
        return 23;
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        this.f336930d = jSONObject.optString(d4.COL_ID);
        this.f336931e = jSONObject.optString("description");
    }
}
