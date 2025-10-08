package i61;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;

/* loaded from: classes8.dex */
public class o implements com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f267245a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f267246b;

    public o(s sVar, com.tencent.mm.plugin.appbrand.service.c0 c0Var) {
        this.f267246b = sVar;
        this.f267245a = c0Var;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b
    public void a(int i16, int i17, String str, Object obj) {
        Map map = (Map) obj;
        m2.j("MicroMsg.OpenVoice.JsApiCloudVoiceJoinVoIPChat", "hy: on room video member changed!", null);
        map.put("errCode", 0);
        g1 g1Var = this.f267246b.f267265n;
        g1Var.u(this.f267245a);
        m2.j("MicroMsg.OpenVoice.onVoIPVideoMembersChanged", "hy: video member changed.", null);
        g1Var.t(map);
        g1Var.m();
    }
}
