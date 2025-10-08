package c03;

import bv4.n0;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.lite.api.p;
import org.json.JSONException;
import org.json.JSONObject;
import s00.x0;

/* loaded from: classes.dex */
public class e extends p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (jSONObject == null) {
            this.f134947f.a("param is nil");
            return;
        }
        ((v4) ((x0) n0.c(x0.class))).hc("nativeShareToGameLive", jSONObject.optString("referrerAppId"), jSONObject.optString("extInfo"), true);
    }
}
