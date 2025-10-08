package v41;

import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f378222d;

    public e(g gVar) {
        this.f378222d = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t8 t8VarG0 = this.f378222d.f378225d.g0();
        if (t8VarG0 != null) {
            m2.j("MicroMsg.ChatToolService", "dispatch onChatToolStatusChange default", null);
            i.f378230i.a(t8VarG0, "", -1, "");
        }
    }
}
