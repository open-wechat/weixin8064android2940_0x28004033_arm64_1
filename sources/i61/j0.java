package i61;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;

/* loaded from: classes8.dex */
public class j0 implements com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f267222a;

    /* renamed from: b */
    public final /* synthetic */ n0 f267223b;

    public j0(n0 n0Var, com.tencent.mm.plugin.appbrand.service.c0 c0Var) {
        this.f267223b = n0Var;
        this.f267222a = c0Var;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b
    public void a(int i16, int i17, String str, Object obj) {
        Map map = (Map) obj;
        m2.j("MicroMsg.OpenVoice.JsApiJoin1v1VoIPChat", "hy: on room video member changed!", null);
        m2.j("MicroMsg.OpenVoice.JsApiJoin1v1VoIPChat", "hy: on room video member changed!\uff0c data\uff1a%s", map.toString());
        map.put("errCode", 0);
        g1 g1Var = this.f267223b.f267265n;
        g1Var.u(this.f267222a);
        m2.j("MicroMsg.OpenVoice.onVoIPVideoMembersChanged", "hy: video member changed.", null);
        g1Var.t(map);
        g1Var.m();
    }
}
