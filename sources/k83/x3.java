package k83;

/* loaded from: classes7.dex */
public final class x3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d4 f287678d;

    public x3(d4 d4Var) {
        this.f287678d = d4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16;
        q3 q3Var = this.f287678d.f287347d;
        if (q3Var != null) {
            q3Var.d();
            z16 = true;
        } else {
            z16 = false;
        }
        if (z16) {
            rd5.u0 u0Var = rd5.t0.f344539d;
            w3 w3Var = new w3(this.f287678d);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(w3Var, 2000L, false);
        }
    }
}
