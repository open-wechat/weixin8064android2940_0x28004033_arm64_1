package qe;

import android.content.Context;
import rd5.t0;
import rd5.u0;

/* loaded from: classes6.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f335825d;

    public n(Context context) {
        this.f335825d = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        jc1.l.b("");
        u0 u0Var = t0.f344539d;
        m mVar = new m(this.f335825d);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.z(mVar, 1000L, false);
    }
}
