package hp;

import bv4.n0;
import com.tencent.mm.modelbase.i1;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.q0;
import com.tencent.mm.modelbase.r0;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.cc;
import org.json.JSONException;
import org.json.JSONObject;
import r53.q3;
import vj.l6;
import wq4.xn;

/* loaded from: classes7.dex */
public class f implements i1 {
    @Override // com.tencent.mm.modelbase.t0
    public void S6(r0 r0Var) {
        xn xnVar;
        com.tencent.mm.protobuf.g gVar;
        if (r0Var != null) {
            Object obj = r0Var.f66660c;
            if ((obj instanceof l6) && (xnVar = ((l6) obj).field_businessInfo) != null && (gVar = xnVar.f414489e) != null) {
                try {
                    String strI = gVar.i();
                    m2.j("FunctionMsg.NewXmlMsgExtension", "bussinessInfo:%s", strI);
                    JSONObject jSONObject = new JSONObject(strI);
                    r0Var.f66662e = jSONObject.optString("msgid");
                    r0Var.f66661d = jSONObject.optString("msgtype");
                } catch (JSONException unused) {
                }
            }
        }
        ((PluginMessengerFoundation) ((q3) n0.c(q3.class))).getClass();
        cc.f314154a.S6(r0Var);
    }

    @Override // com.tencent.mm.modelbase.t0
    public q0 v5(p0 p0Var) {
        ((PluginMessengerFoundation) ((q3) n0.c(q3.class))).getClass();
        return cc.f314154a.v5(p0Var);
    }
}
