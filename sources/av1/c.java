package av1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f9537d;

    public c(g gVar) {
        this.f9537d = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("MicroMsg.CapturePresenter", "voice finish called force", null);
        g gVar = this.f9537d;
        if (!gVar.f9548h) {
            ((cv1.m) gVar.f9543c).e(gVar.f9549i);
        }
        gVar.f9548h = true;
    }
}
