package i61;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;

/* loaded from: classes8.dex */
public class m0 implements com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f267241a;

    /* renamed from: b */
    public final /* synthetic */ n0 f267242b;

    public m0(n0 n0Var, com.tencent.mm.plugin.appbrand.service.c0 c0Var) {
        this.f267242b = n0Var;
        this.f267241a = c0Var;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b
    public void a(int i16, int i17, String str, Object obj) {
        m2.j("MicroMsg.OpenVoice.JsApiJoin1v1VoIPChat", "on receiveCmdMsg callback!", null);
        this.f267242b.f267268q.x(this.f267241a, (Map) obj);
    }
}
