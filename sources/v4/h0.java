package v4;

import android.os.IBinder;

/* loaded from: classes11.dex */
public class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f378146d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k0 f378147e;

    public h0(k0 k0Var, l0 l0Var) {
        this.f378147e = k0Var;
        this.f378146d = l0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        IBinder iBinderA = ((m0) this.f378146d).a();
        n nVar = (n) this.f378147e.f378163a.f7380g.remove(iBinderA);
        if (nVar != null) {
            iBinderA.unlinkToDeath(nVar, 0);
        }
    }
}
