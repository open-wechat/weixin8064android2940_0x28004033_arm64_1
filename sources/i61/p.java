package i61;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public class p implements com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f267251a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f267252b;

    public p(s sVar, com.tencent.mm.plugin.appbrand.service.c0 c0Var) {
        this.f267252b = sVar;
        this.f267251a = c0Var;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b
    public void a(int i16, int i17, String str, Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        m2.j("MicroMsg.OpenVoice.JsApiCloudVoiceJoinVoIPChat", "hy: on talk member changed! %s", arrayList);
        s sVar = this.f267252b;
        Map mapH = sVar.H(arrayList);
        ((HashMap) mapH).put("errCode", 0);
        e1 e1Var = sVar.f267266o;
        e1Var.u(this.f267251a);
        m2.j("MicroMsg.OpenVoice.onVoIPChatMembersChangedJsEvent", "hy: speaker changed.", null);
        e1Var.t(mapH);
        e1Var.m();
    }
}
