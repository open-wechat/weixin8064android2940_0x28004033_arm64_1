package v41;

import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f378223d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f378224e;

    public f(g gVar, int i16) {
        this.f378223d = gVar;
        this.f378224e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g gVar = this.f378223d;
        t8 t8VarG0 = gVar.f378225d.g0();
        if (t8VarG0 != null) {
            m2.j("MicroMsg.ChatToolService", "dispatch onChatToolStatusChange currentChatToolMode:" + gVar.f378229h + " sendToUserName:" + gVar.f378227f, null);
            i.f378230i.a(t8VarG0, gVar.f378229h, this.f378224e, gVar.f378227f);
        }
    }
}
