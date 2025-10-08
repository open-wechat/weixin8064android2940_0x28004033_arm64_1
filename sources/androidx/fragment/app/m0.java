package androidx.fragment.app;

/* loaded from: classes12.dex */
public class m0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f7066d;

    public m0(n0 n0Var) {
        this.f7066d = n0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        n0 n0Var = this.f7066d;
        if (n0Var.f7085b.getAnimatingAway() != null) {
            n0Var.f7085b.setAnimatingAway(null);
            p2 p2Var = n0Var.f7086c;
            Fragment fragment = n0Var.f7085b;
            c4.h hVar = n0Var.f7087d;
            d1 d1Var = (d1) p2Var;
            d1Var.getClass();
            synchronized (hVar) {
                z16 = hVar.f19471a;
            }
            if (z16) {
                return;
            }
            d1Var.f6977a.removeCancellationSignal(fragment, hVar);
        }
    }
}
