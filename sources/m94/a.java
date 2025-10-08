package m94;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import wq4.ax6;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lm94/a;", "Lcom/tencent/mm/plugin/lite/api/p;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "plugin-topstory_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public class a extends com.tencent.mm.plugin.lite.api.p implements u0 {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        String strOptString;
        m2.j("MicroMsg.LiteAppJsApiQueryWebCommCgi", jSONObject != null ? jSONObject.toString() : null, null);
        if (jSONObject != null) {
            try {
                strOptString = jSONObject.optString("requestId", "");
            } catch (Exception e16) {
                m2.n("MicroMsg.LiteAppJsApiQueryWebCommCgi", e16, "invoke", new Object[0]);
                this.f134947f.a("Error");
                return;
            }
        } else {
            strOptString = null;
        }
        j1.d().g(new k94.a(strOptString, jSONObject != null ? jSONObject.optString("commReq", "") : null));
        j1.d().a(2582, this);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("retCode", i17);
            j1.d().s(2582, this);
            if (i16 == 0 && i17 == 0) {
                kotlin.jvm.internal.o.e(n1Var, "null cannot be cast to non-null type com.tencent.mm.plugin.topstory.api.netscene.NetSceneSearchWebComm");
                jSONObject.put("commResp", ((ax6) ((k94.a) n1Var).f287838e.f66621b.f66604a).f395165d);
                jSONObject.put("requestId", ((ax6) ((k94.a) n1Var).f287838e.f66621b.f66604a).f395166e);
            } else {
                m2.s("MicroMsg.LiteAppJsApiQueryWebCommCgi", "NetSceneSearchWebComm response, errType:%s, errCode:%s, errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
                kotlin.jvm.internal.o.e(n1Var, "null cannot be cast to non-null type com.tencent.mm.plugin.topstory.api.netscene.NetSceneSearchWebComm");
                jSONObject.put("requestId", ((k94.a) n1Var).f287840g);
            }
        } catch (JSONException e16) {
            m2.n("MicroMsg.LiteAppJsApiQueryWebCommCgi", e16, "onSceneEnd", new Object[0]);
            this.f134947f.a("Error");
        }
        this.f134947f.d(jSONObject, false);
    }
}
