package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public abstract class u2 {
    public static b0 a(q2 q2Var, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            q2Var = null;
        }
        return new t2(q2Var);
    }

    public static final void b(th5.l lVar, CancellationException cancellationException) {
        int i16 = q2.K0;
        q2 q2Var = (q2) lVar.get(p2.f293217d);
        if (q2Var != null) {
            q2Var.b(cancellationException);
        }
    }

    public static /* synthetic */ void c(th5.l lVar, CancellationException cancellationException, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            cancellationException = null;
        }
        b(lVar, cancellationException);
    }

    public static final Object d(q2 q2Var, Continuation continuation) {
        o2.a(q2Var, null, 1, null);
        Object objS = ((b3) q2Var).S(continuation);
        return objS == uh5.a.f373049d ? objS : oh5.f0.f319900a;
    }

    public static void e(th5.l lVar, CancellationException cancellationException, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            cancellationException = null;
        }
        q2 q2Var = (q2) lVar.get(p2.f293217d);
        if (q2Var != null) {
            a3 a3Var = new a3((b3) q2Var, null);
            vk5.m mVar = new vk5.m();
            mVar.f384148g = uh5.f.a(a3Var, mVar, mVar);
            while (mVar.hasNext()) {
                ((q2) mVar.next()).b(cancellationException);
            }
        }
    }

    public static final void f(q2 q2Var) {
        if (!q2Var.a()) {
            throw ((b3) q2Var).C();
        }
    }

    public static final void g(th5.l lVar) {
        int i16 = q2.K0;
        q2 q2Var = (q2) lVar.get(p2.f293217d);
        if (q2Var != null) {
            f(q2Var);
        }
    }

    public static final q2 h(th5.l lVar) {
        int i16 = q2.K0;
        q2 q2Var = (q2) lVar.get(p2.f293217d);
        if (q2Var != null) {
            return q2Var;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + lVar).toString());
    }

    public static final boolean i(th5.l lVar) {
        int i16 = q2.K0;
        q2 q2Var = (q2) lVar.get(p2.f293217d);
        return q2Var != null && q2Var.a();
    }
}
