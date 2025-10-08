package kotlinx.coroutines;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class a4 extends kotlinx.coroutines.internal.h0 {

    /* renamed from: g */
    public final ThreadLocal f292795g;

    /* JADX WARN: Illegal instructions before constructor call */
    public a4(th5.l lVar, Continuation continuation) {
        b4 b4Var = b4.f292798d;
        super(lVar.get(b4Var) == null ? lVar.plus(b4Var) : lVar, continuation);
        ThreadLocal threadLocal = new ThreadLocal();
        this.f292795g = threadLocal;
        if (continuation.getContext().get(th5.e.f364636d) instanceof o0) {
            return;
        }
        Object objC = kotlinx.coroutines.internal.r0.c(lVar, null);
        kotlinx.coroutines.internal.r0.a(lVar, objC);
        threadLocal.set(new oh5.l(lVar, objC));
    }

    public final boolean k0() {
        ThreadLocal threadLocal = this.f292795g;
        if (threadLocal.get() == null) {
            return false;
        }
        threadLocal.set(null);
        return true;
    }

    @Override // kotlinx.coroutines.internal.h0, kotlinx.coroutines.b3
    public void s(Object obj) {
        ThreadLocal threadLocal = this.f292795g;
        oh5.l lVar = (oh5.l) threadLocal.get();
        if (lVar != null) {
            kotlinx.coroutines.internal.r0.a((th5.l) lVar.f319907d, lVar.f319908e);
            threadLocal.set(null);
        }
        Continuation continuation = this.f293146f;
        Object objA = h0.a(obj, continuation);
        th5.l context = continuation.getContext();
        Object objC = kotlinx.coroutines.internal.r0.c(context, null);
        a4 a4VarC = objC != kotlinx.coroutines.internal.r0.f293172a ? l0.c(continuation, context, objC) : null;
        try {
            continuation.resumeWith(objA);
        } finally {
            if (a4VarC == null || a4VarC.k0()) {
                kotlinx.coroutines.internal.r0.a(context, objC);
            }
        }
    }
}
