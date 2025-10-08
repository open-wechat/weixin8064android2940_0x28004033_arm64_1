package nm4;

import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import rd5.t0;

/* loaded from: classes7.dex */
public final class p implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ r f312786d;

    public p(r rVar) {
        this.f312786d = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j jVar;
        m2.j("MicroMsg.MagicWxGameDynamicCardServiceFeatureService", "onMainSessionExposed, try preload bizHandle:" + this.f312786d.f312794m, null);
        WeakReference weakReference = this.f312786d.f312792h;
        boolean z16 = false;
        if (weakReference != null && (jVar = (j) weakReference.get()) != null && ((com.tencent.mm.ui.chatting.component.o) jVar).f187864g) {
            z16 = true;
        }
        if (z16) {
            return;
        }
        ((t0) t0.f344539d).p(new o(this.f312786d));
    }
}
