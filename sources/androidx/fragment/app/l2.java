package androidx.fragment.app;

/* loaded from: classes12.dex */
public class l2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p2 f7055d;

    /* renamed from: e */
    public final /* synthetic */ Fragment f7056e;

    /* renamed from: f */
    public final /* synthetic */ c4.h f7057f;

    public l2(p2 p2Var, Fragment fragment, c4.h hVar) {
        this.f7055d = p2Var;
        this.f7056e = fragment;
        this.f7057f = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        c4.h hVar = this.f7057f;
        d1 d1Var = (d1) this.f7055d;
        Fragment fragment = this.f7056e;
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
