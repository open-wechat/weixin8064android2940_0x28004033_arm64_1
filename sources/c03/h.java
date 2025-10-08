package c03;

import bv4.n0;
import com.tencent.mm.plugin.game.p0;
import com.tencent.mm.plugin.lite.api.p;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import vt2.l1;

/* loaded from: classes.dex */
public class h extends p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (jSONObject == null) {
            this.f134947f.a("param is null");
            return;
        }
        String strOptString = jSONObject.optString("appId");
        String strOptString2 = jSONObject.optString("promotionId");
        m2.j("LiteAppJsApiOpenGameDetail", "JsApiOpenGameDetail appId:%s, promotionId:%s", strOptString, strOptString2);
        ((p0) ((l1) n0.c(l1.class))).Ia(c(), str, "", "liteapp", strOptString, strOptString2, new g(this));
    }
}
