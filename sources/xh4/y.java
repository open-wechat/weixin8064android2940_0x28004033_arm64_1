package xh4;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import mh4.z0;
import org.json.JSONException;
import org.json.JSONObject;
import sb0.g2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lxh4/y;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "plugin-websearch_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class y extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        String strOptString;
        m2.j("MicroMsg.LiteAppJsApiSavePermanentData", jSONObject != null ? jSONObject.toString() : null, null);
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject != null) {
            try {
                strOptString = jSONObject.optString("key", "");
            } catch (Exception unused) {
                jSONObject2.put("retCode", -1);
            }
        } else {
            strOptString = null;
        }
        if (((g2) ((z0) n0.c(z0.class))).aa().A(strOptString, jSONObject != null ? jSONObject.optString("value", "") : null)) {
            jSONObject2.put("retCode", 0);
        } else {
            jSONObject2.put("retCode", -1);
        }
        this.f134947f.d(jSONObject2, false);
    }
}
