package j1;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public abstract class r2 {
    public static final q2 a(th5.l lVar) {
        kotlin.jvm.internal.o.g(lVar, "<this>");
        int i16 = q2.H0;
        q2 q2Var = (q2) lVar.get(p2.f275762d);
        if (q2Var != null) {
            return q2Var;
        }
        throw new IllegalStateException("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.".toString());
    }

    public static final Object b(di5.l lVar, Continuation continuation) {
        return a(continuation.getContext()).q(lVar, continuation);
    }
}
