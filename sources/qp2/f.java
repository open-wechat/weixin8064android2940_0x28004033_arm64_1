package qp2;

import rd5.t0;
import rd5.u0;

/* loaded from: classes.dex */
public class f {

    /* renamed from: d, reason: collision with root package name */
    public static final c f338740d = new c(null);

    /* renamed from: a, reason: collision with root package name */
    public de5.c f338741a;

    /* renamed from: b, reason: collision with root package name */
    public s f338742b;

    /* renamed from: c, reason: collision with root package name */
    public long f338743c = 500;

    public synchronized void a() {
        de5.c cVar = this.f338741a;
        if (cVar != null) {
            cVar.cancel(false);
        }
        u0 u0Var = t0.f344539d;
        d dVar = new d(this);
        long j16 = this.f338743c;
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        this.f338741a = t0Var.z(dVar, j16, false);
    }

    public synchronized void b() {
        de5.c cVar = this.f338741a;
        if (cVar != null) {
            cVar.cancel(false);
        }
        ah0.v.V(new e(this));
    }
}
