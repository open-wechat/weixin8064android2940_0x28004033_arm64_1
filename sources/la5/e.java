package la5;

import rd5.t0;

/* loaded from: classes8.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f f297055d;

    public e(f fVar) {
        this.f297055d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((d) this.f297055d.f297060d).run();
        ((t0) t0.f344539d).h(this.f297055d.f297059c, "LogcatCatcher");
    }
}
