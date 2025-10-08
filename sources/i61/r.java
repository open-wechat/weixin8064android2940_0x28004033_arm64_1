package i61;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;

/* loaded from: classes8.dex */
public class r implements com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f267261a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f267262b;

    public r(s sVar, com.tencent.mm.plugin.appbrand.service.c0 c0Var) {
        this.f267262b = sVar;
        this.f267261a = c0Var;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b
    public void a(int i16, int i17, String str, Object obj) {
        m2.j("MicroMsg.OpenVoice.JsApiCloudVoiceJoinVoIPChat", "on receiveCmdMsg callback!", null);
        this.f267262b.f267268q.x(this.f267261a, (Map) obj);
    }
}
