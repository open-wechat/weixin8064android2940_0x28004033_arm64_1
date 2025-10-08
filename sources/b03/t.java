package b03;

import android.content.Context;
import b32.a1;
import bv4.n0;
import dz0.w6;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;

/* loaded from: classes.dex */
public class t extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (jSONObject == null) {
            this.f134947f.a("data is null");
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("extInfo", new JSONObject(jSONObject.optString("extInfo")));
            Context contextXg = ((w6) ((f5) n0.c(f5.class))).Xg();
            ((f5) n0.c(f5.class)).getClass();
            a1.f11528a.B(contextXg, jSONObject2.toString(), null, null);
            this.f134947f.b();
        } catch (JSONException unused) {
            this.f134947f.a("fail");
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
