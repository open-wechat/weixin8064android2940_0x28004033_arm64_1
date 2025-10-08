package i61;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;

/* loaded from: classes8.dex */
public class l0 implements com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f267236a;

    /* renamed from: b */
    public final /* synthetic */ n0 f267237b;

    public l0(n0 n0Var, com.tencent.mm.plugin.appbrand.service.c0 c0Var) {
        this.f267237b = n0Var;
        this.f267236a = c0Var;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b
    public void a(int i16, int i17, String str, Object obj) {
        Map map = (Map) obj;
        m2.j("MicroMsg.OpenVoice.JsApiJoin1v1VoIPChat", "on event callback!", null);
        map.put("errCode", 0);
        f1 f1Var = this.f267237b.f267267p;
        f1Var.u(this.f267236a);
        m2.j("MicroMsg.OpenVoice.onVoIPChatStateChangedJsEvent", "hy: event callback", null);
        f1Var.t(map);
        f1Var.m();
    }
}
