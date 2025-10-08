package kotlinx.coroutines;

/* loaded from: classes11.dex */
public abstract class t0 {
    public static final void a(th5.l lVar, Throwable th6) {
        try {
            q0 q0Var = (q0) lVar.get(p0.f293213d);
            if (q0Var != null) {
                q0Var.handleException(lVar, th6);
            } else {
                s0.a(lVar, th6);
            }
        } catch (Throwable th7) {
            if (th6 != th7) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th7);
                oh5.a.a(runtimeException, th6);
                th6 = runtimeException;
            }
            s0.a(lVar, th6);
        }
    }
}
