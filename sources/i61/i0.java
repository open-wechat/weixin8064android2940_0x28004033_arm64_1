package i61;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public class i0 implements com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f267218a;

    /* renamed from: b */
    public final /* synthetic */ n0 f267219b;

    public i0(n0 n0Var, com.tencent.mm.plugin.appbrand.service.c0 c0Var) {
        this.f267219b = n0Var;
        this.f267218a = c0Var;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b
    public void a(int i16, int i17, String str, Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        m2.j("MicroMsg.OpenVoice.JsApiJoin1v1VoIPChat", "hy: on room member changed! %s", arrayList);
        n0 n0Var = this.f267219b;
        if (arrayList != null) {
            n0Var.f267275x = Math.max(n0Var.f267275x, arrayList.size());
        }
        Map mapH = n0Var.H(arrayList);
        ((HashMap) mapH).put("errCode", 0);
        d1 d1Var = n0Var.f267264m;
        d1Var.u(this.f267218a);
        m2.j("MicroMsg.OpenVoice.onVoIPChatMembersChangedJsEvent", "hy: dispatch member change", null);
        d1Var.t(mapH);
        d1Var.m();
    }
}
