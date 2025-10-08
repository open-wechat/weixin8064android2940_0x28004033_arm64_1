package wz2;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.service.q4;
import com.tencent.mm.plugin.lite.api.p;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class d extends p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (jSONObject == null) {
            this.f134947f.a("data is null");
            return;
        }
        String strOptString = jSONObject.optString("appId");
        if (x8.K0(strOptString)) {
            this.f134947f.a("fail: params error");
        } else {
            ((q4) n0.c(q4.class)).Tf(strOptString);
            this.f134947f.b();
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
