package xh4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import mh4.m1;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import wq4.ax6;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lxh4/o;", "Lcom/tencent/mm/plugin/lite/api/p;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "plugin-websearch_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class o extends com.tencent.mm.plugin.lite.api.p implements u0 {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) {
        m2.j("MicroMsg.LiteAppJsApiQuerySearchWeb", jSONObject != null ? jSONObject.toString() : null, null);
        m1 m1Var = new m1(jSONObject != null ? jSONObject.optString("requestId", "") : null, jSONObject != null ? jSONObject.optString("commReq", "") : null, hashCode());
        j1.d().a(2975, this);
        j1.d().g(m1Var);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws JSONException {
        if (n1Var instanceof m1) {
            m1 m1Var = (m1) n1Var;
            if (m1Var.f305232h == hashCode()) {
                j1.d().s(2975, this);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("retCode", i17);
                if (str == null) {
                    str = "";
                }
                jSONObject.put("errMsg", str);
                jSONObject.put("json", ((ax6) m1Var.f305229e.f66621b.f66604a).f395165d);
                jSONObject.put("requestId", m1Var.f305231g);
                m2.j("MicroMsg.LiteAppJsApiQuerySearchWeb", "request : " + jSONObject, null);
                this.f134947f.d(jSONObject, false);
            }
        }
    }
}
