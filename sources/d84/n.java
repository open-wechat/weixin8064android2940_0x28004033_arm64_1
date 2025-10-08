package d84;

import java.util.TimerTask;
import rd5.t0;
import y64.f0;
import z74.d0;
import z74.e0;

/* loaded from: classes9.dex */
public final class n extends TimerTask {

    /* renamed from: d */
    public final /* synthetic */ q f209048d;

    public n(q qVar) {
        this.f209048d = qVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        q qVar = this.f209048d;
        long currentPositionMs = ((f0) qVar.f209053b).getCurrentPositionMs();
        long durationMs = ((f0) qVar.f209053b).getDurationMs();
        a84.a aVar = qVar.f209055d;
        if (aVar != null) {
            e0 e0Var = (e0) aVar;
            a84.c cVar = e0Var.f442443a.f442518f;
            ((t0) t0.f344539d).B(new d0(cVar, e0Var.f442443a, currentPositionMs, durationMs));
        }
    }
}
