package kotlinx.coroutines;

import com.tencent.wcdb.core.Database;
import java.util.concurrent.locks.LockSupport;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public abstract class l {
    public static final e1 a(x0 x0Var, th5.l lVar, z0 z0Var, di5.p pVar) {
        th5.l lVarB = l0.b(x0Var, lVar);
        z0Var.getClass();
        f1 d3Var = z0Var == z0.LAZY ? new d3(lVarB, pVar) : new f1(lVarB, true);
        d3Var.j0(z0Var, d3Var, pVar);
        return d3Var;
    }

    public static /* synthetic */ e1 b(x0 x0Var, th5.l lVar, z0 z0Var, di5.p pVar, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            lVar = th5.m.f364638d;
        }
        if ((i16 & 2) != 0) {
            z0Var = z0.DEFAULT;
        }
        return a(x0Var, lVar, z0Var, pVar);
    }

    public static final q2 c(x0 x0Var, th5.l lVar, z0 z0Var, di5.p pVar) {
        th5.l lVarB = l0.b(x0Var, lVar);
        z0Var.getClass();
        p3 e3Var = z0Var == z0.LAZY ? new e3(lVarB, pVar) : new p3(lVarB, true);
        e3Var.j0(z0Var, e3Var, pVar);
        return e3Var;
    }

    public static /* synthetic */ q2 d(x0 x0Var, th5.l lVar, z0 z0Var, di5.p pVar, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            lVar = th5.m.f364638d;
        }
        if ((i16 & 2) != 0) {
            z0Var = z0.DEFAULT;
        }
        return c(x0Var, lVar, z0Var, pVar);
    }

    public static final Object e(th5.l lVar, di5.p pVar) throws Throwable {
        v1 v1VarA;
        th5.l lVarA;
        Thread threadCurrentThread = Thread.currentThread();
        th5.j jVar = th5.e.f364636d;
        th5.f fVar = (th5.f) lVar.get(jVar);
        th5.m mVar = th5.m.f364638d;
        if (fVar == null) {
            v1VarA = t3.f293325a.a();
            lVarA = l0.a(mVar, lVar.plus(v1VarA), true);
            o0 o0Var = p1.f293214a;
            if (lVarA != o0Var && lVarA.get(jVar) == null) {
                lVarA = lVarA.plus(o0Var);
            }
        } else {
            if (fVar instanceof v1) {
            }
            v1VarA = (v1) t3.f293326b.get();
            lVarA = l0.a(mVar, lVar, true);
            o0 o0Var2 = p1.f293214a;
            if (lVarA != o0Var2 && lVarA.get(jVar) == null) {
                lVarA = lVarA.plus(o0Var2);
            }
        }
        j jVar2 = new j(lVarA, threadCurrentThread, v1VarA);
        jVar2.j0(z0.DEFAULT, jVar2, pVar);
        v1 v1Var = jVar2.f293192g;
        if (v1Var != null) {
            int i16 = v1.f293333h;
            v1Var.B(false);
        }
        while (!Thread.interrupted()) {
            try {
                long jD = v1Var != null ? v1Var.D() : Database.DictDefaultMatchValue;
                if (jVar2.Q()) {
                    Object objA = c3.a(jVar2.J());
                    d0 d0Var = objA instanceof d0 ? (d0) objA : null;
                    if (d0Var == null) {
                        return objA;
                    }
                    throw d0Var.f292820a;
                }
                LockSupport.parkNanos(jVar2, jD);
            } finally {
                if (v1Var != null) {
                    int i17 = v1.f293333h;
                    v1Var.z(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        jVar2.u(interruptedException);
        throw interruptedException;
    }

    public static /* synthetic */ Object f(th5.l lVar, di5.p pVar, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            lVar = th5.m.f364638d;
        }
        return e(lVar, pVar);
    }

    public static final Object g(th5.l lVar, di5.p pVar, Continuation continuation) {
        Object objK0;
        th5.l context = continuation.getContext();
        th5.l lVarPlus = !((Boolean) lVar.fold(Boolean.FALSE, k0.f293194d)).booleanValue() ? context.plus(lVar) : l0.a(context, lVar, false);
        u2.g(lVarPlus);
        if (lVarPlus == context) {
            kotlinx.coroutines.internal.h0 h0Var = new kotlinx.coroutines.internal.h0(lVarPlus, continuation);
            objK0 = bl5.a.b(h0Var, h0Var, pVar);
        } else {
            th5.e eVar = th5.e.f364636d;
            if (kotlin.jvm.internal.o.b(lVarPlus.get(eVar), context.get(eVar))) {
                a4 a4Var = new a4(lVarPlus, continuation);
                Object objC = kotlinx.coroutines.internal.r0.c(lVarPlus, null);
                try {
                    Object objB = bl5.a.b(a4Var, a4Var, pVar);
                    kotlinx.coroutines.internal.r0.a(lVarPlus, objC);
                    objK0 = objB;
                } catch (Throwable th6) {
                    kotlinx.coroutines.internal.r0.a(lVarPlus, objC);
                    throw th6;
                }
            } else {
                l1 l1Var = new l1(lVarPlus, continuation);
                try {
                    Continuation continuationB = uh5.f.b(uh5.f.a(pVar, l1Var, l1Var));
                    Result.Companion companion = Result.INSTANCE;
                    kotlinx.coroutines.internal.i.a(continuationB, Result.m311constructorimpl(oh5.f0.f319900a), null);
                    objK0 = l1Var.k0();
                } catch (Throwable th7) {
                    Result.Companion companion2 = Result.INSTANCE;
                    l1Var.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(th7)));
                    throw th7;
                }
            }
        }
        uh5.a aVar = uh5.a.f373049d;
        return objK0;
    }
}
