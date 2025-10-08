package k83;

/* loaded from: classes13.dex */
public final class y3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d4 f287684d;

    public y3(d4 d4Var) {
        this.f287684d = d4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n1 n1Var;
        q3 q3Var = this.f287684d.f287347d;
        if (q3Var == null || (n1Var = q3Var.f287584m) == null) {
            return;
        }
        n1Var.f287525f = true;
        n1Var.a(n1Var.f287526g, true);
    }
}
