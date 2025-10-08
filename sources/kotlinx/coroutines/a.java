package kotlinx.coroutines;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public abstract class a extends b3 implements Continuation, x0 {

    /* renamed from: e */
    public final th5.l f292787e;

    public a(th5.l lVar, boolean z16, boolean z17) {
        super(z17);
        if (z16) {
            M((q2) lVar.get(p2.f293217d));
        }
        this.f292787e = lVar.plus(this);
    }

    @Override // kotlinx.coroutines.b3
    public final void L(Throwable th6) {
        t0.a(this.f292787e, th6);
    }

    @Override // kotlinx.coroutines.b3
    public String V() {
        return super.V();
    }

    @Override // kotlinx.coroutines.b3
    public final void Y(Object obj) {
        if (!(obj instanceof d0)) {
            i0(obj);
        } else {
            d0 d0Var = (d0) obj;
            h0(d0Var.f292820a, d0Var.a());
        }
    }

    @Override // kotlinx.coroutines.b3, kotlinx.coroutines.q2
    public boolean a() {
        return super.a();
    }

    @Override // kotlin.coroutines.Continuation
    public final th5.l getContext() {
        return this.f292787e;
    }

    @Override // kotlinx.coroutines.x0
    /* renamed from: getCoroutineContext */
    public th5.l getF7257e() {
        return this.f292787e;
    }

    public void h0(Throwable th6, boolean z16) {
    }

    public void i0(Object obj) {
    }

    public final void j0(z0 z0Var, Object obj, di5.p pVar) {
        int iOrdinal = z0Var.ordinal();
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (iOrdinal == 0) {
            try {
                Continuation continuationB = uh5.f.b(uh5.f.a(pVar, obj, this));
                Result.Companion companion = Result.INSTANCE;
                kotlinx.coroutines.internal.i.a(continuationB, Result.m311constructorimpl(f0Var), null);
                return;
            } finally {
                Result.Companion companion2 = Result.INSTANCE;
                resumeWith(Result.m311constructorimpl(ResultKt.createFailure(th)));
            }
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                kotlin.jvm.internal.o.g(pVar, "<this>");
                Continuation continuationB2 = uh5.f.b(uh5.f.a(pVar, obj, this));
                Result.Companion companion3 = Result.INSTANCE;
                continuationB2.resumeWith(Result.m311constructorimpl(f0Var));
                return;
            }
            if (iOrdinal != 3) {
                throw new oh5.j();
            }
            try {
                th5.l lVar = this.f292787e;
                Object objC = kotlinx.coroutines.internal.r0.c(lVar, null);
                try {
                    kotlin.jvm.internal.m0.e(pVar, 2);
                    Object objInvoke = pVar.invoke(obj, this);
                    if (objInvoke != uh5.a.f373049d) {
                        resumeWith(Result.m311constructorimpl(objInvoke));
                    }
                } finally {
                    kotlinx.coroutines.internal.r0.a(lVar, objC);
                }
            } catch (Throwable th6) {
            }
        }
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Object objU = U(h0.b(obj, null));
        if (objU == c3.f292812b) {
            return;
        }
        s(objU);
    }

    @Override // kotlinx.coroutines.b3
    public String x() {
        return getClass().getSimpleName().concat(" was cancelled");
    }
}
