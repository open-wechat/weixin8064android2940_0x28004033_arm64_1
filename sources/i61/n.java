package i61;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public class n implements com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f267243a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f267244b;

    public n(s sVar, com.tencent.mm.plugin.appbrand.service.c0 c0Var) {
        this.f267244b = sVar;
        this.f267243a = c0Var;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b
    public void a(int i16, int i17, String str, Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        m2.j("MicroMsg.OpenVoice.JsApiCloudVoiceJoinVoIPChat", "hy: on room member changed! %s", arrayList);
        s sVar = this.f267244b;
        if (arrayList != null) {
            sVar.f267275x = Math.max(sVar.f267275x, arrayList.size());
        }
        Map mapH = sVar.H(arrayList);
        ((HashMap) mapH).put("errCode", 0);
        d1 d1Var = sVar.f267264m;
        d1Var.u(this.f267243a);
        m2.j("MicroMsg.OpenVoice.onVoIPChatMembersChangedJsEvent", "hy: dispatch member change", null);
        d1Var.t(mapH);
        d1Var.m();
    }
}
