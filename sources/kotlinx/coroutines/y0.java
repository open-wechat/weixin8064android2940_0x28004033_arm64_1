package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public abstract class y0 {
    public static final x0 a(th5.l lVar) {
        int i16 = q2.K0;
        if (lVar.get(p2.f293217d) == null) {
            lVar = lVar.plus(u2.a(null, 1, null));
        }
        return new kotlinx.coroutines.internal.h(lVar);
    }

    public static final x0 b() {
        Object objA = r3.a(null, 1, null);
        o0 o0Var = p1.f293214a;
        return new kotlinx.coroutines.internal.h(((b3) objA).plus(kotlinx.coroutines.internal.b0.f293133a));
    }

    public static final void c(x0 x0Var, CancellationException cancellationException) {
        th5.l f7257e = x0Var.getF7257e();
        int i16 = q2.K0;
        q2 q2Var = (q2) f7257e.get(p2.f293217d);
        if (q2Var != null) {
            q2Var.b(cancellationException);
        } else {
            throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + x0Var).toString());
        }
    }

    public static void d(x0 x0Var, String str, Throwable th6, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            th6 = null;
        }
        c(x0Var, d2.a(str, th6));
    }

    public static /* synthetic */ void e(x0 x0Var, CancellationException cancellationException, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            cancellationException = null;
        }
        c(x0Var, cancellationException);
    }

    public static final Object f(di5.p pVar, Continuation continuation) {
        kotlinx.coroutines.internal.h0 h0Var = new kotlinx.coroutines.internal.h0(continuation.getContext(), continuation);
        Object objB = bl5.a.b(h0Var, h0Var, pVar);
        uh5.a aVar = uh5.a.f373049d;
        return objB;
    }

    public static final void g(x0 x0Var) {
        u2.g(x0Var.getF7257e());
    }

    public static final boolean h(x0 x0Var) {
        th5.l f7257e = x0Var.getF7257e();
        int i16 = q2.K0;
        q2 q2Var = (q2) f7257e.get(p2.f293217d);
        if (q2Var != null) {
            return q2Var.a();
        }
        return true;
    }

    public static final x0 i(x0 x0Var, th5.l lVar) {
        return new kotlinx.coroutines.internal.h(x0Var.getF7257e().plus(lVar));
    }
}
