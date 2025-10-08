package xh4;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lxh4/f;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "plugin-websearch_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class f extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        String strOptString;
        StringBuilder sb6 = new StringBuilder("invoke, reqData: ");
        sb6.append(jSONObject != null ? jSONObject.toString() : null);
        m2.j("MicroMsg.LiteAppJsApiGetExpConfig", sb6.toString(), null);
        if (jSONObject != null) {
            try {
                strOptString = jSONObject.optString("key");
            } catch (Exception e16) {
                m2.n("MicroMsg.LiteAppJsApiGetExpConfig", e16, "invoke", new Object[0]);
                this.f134947f.a("Error");
                return;
            }
        } else {
            strOptString = null;
        }
        String strJ = strOptString != null ? qy1.d.g().j(strOptString, jSONObject != null ? jSONObject.optString("defValue") : null, (jSONObject != null ? jSONObject.optInt("skipReport") : -1) <= 0, true) : null;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.putOpt("retCode", "0");
        jSONObject2.putOpt("configResult", strJ);
        m2.j("MicroMsg.LiteAppJsApiGetExpConfig", "invoke, expValue: " + strJ, null);
        this.f134947f.d(jSONObject2, false);
    }
}
