package i61;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public class k0 implements com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f267230a;

    /* renamed from: b */
    public final /* synthetic */ n0 f267231b;

    public k0(n0 n0Var, com.tencent.mm.plugin.appbrand.service.c0 c0Var) {
        this.f267231b = n0Var;
        this.f267230a = c0Var;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b
    public void a(int i16, int i17, String str, Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        m2.j("MicroMsg.OpenVoice.JsApiJoin1v1VoIPChat", "hy: on talk member changed! %s", arrayList);
        n0 n0Var = this.f267231b;
        Map mapH = n0Var.H(arrayList);
        ((HashMap) mapH).put("errCode", 0);
        e1 e1Var = n0Var.f267266o;
        e1Var.u(this.f267230a);
        m2.j("MicroMsg.OpenVoice.onVoIPChatMembersChangedJsEvent", "hy: speaker changed.", null);
        e1Var.t(mapH);
        e1Var.m();
    }
}
