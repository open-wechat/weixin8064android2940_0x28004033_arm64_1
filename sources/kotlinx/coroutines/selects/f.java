package kotlinx.coroutines.selects;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.h0;
import kotlinx.coroutines.internal.e0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.internal.t;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r1;
import kotlinx.coroutines.s;
import th5.l;

/* loaded from: classes12.dex */
public final class f extends m implements h, Continuation, vh5.e {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f293281h = AtomicReferenceFieldUpdater.newUpdater(f.class, Object.class, "_state");

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f293282i = AtomicReferenceFieldUpdater.newUpdater(f.class, Object.class, "_result");

    /* renamed from: g, reason: collision with root package name */
    public final Continuation f293283g;
    volatile /* synthetic */ Object _state = i.f293284a;
    private volatile /* synthetic */ Object _result = i.f293286c;
    private volatile /* synthetic */ Object _parentHandle = null;

    public f(Continuation continuation) {
        this.f293283g = continuation;
    }

    public void A(Throwable th6) {
        while (true) {
            Object obj = this._result;
            Object obj2 = i.f293286c;
            boolean z16 = true;
            if (obj == obj2) {
                d0 d0Var = new d0(th6, false, 2, null);
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f293282i;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, d0Var)) {
                        break;
                    } else if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        z16 = false;
                        break;
                    }
                }
                if (z16) {
                    return;
                }
            } else {
                uh5.a aVar = uh5.a.f373049d;
                if (obj != aVar) {
                    throw new IllegalStateException("Already resumed");
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f293282i;
                Object obj3 = i.f293287d;
                while (true) {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, aVar, obj3)) {
                        break;
                    } else if (atomicReferenceFieldUpdater2.get(this) != aVar) {
                        z16 = false;
                        break;
                    }
                }
                if (z16) {
                    Continuation continuationB = uh5.f.b(this.f293283g);
                    Result.Companion companion = Result.INSTANCE;
                    continuationB.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(th6)));
                    return;
                }
            }
        }
    }

    public boolean B() {
        Object objC = C(null);
        if (objC == s.f293225a) {
            return true;
        }
        if (objC == null) {
            return false;
        }
        throw new IllegalStateException(("Unexpected trySelectIdempotent result " + objC).toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x003e, code lost:
    
        w();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0041, code lost:
    
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object C(kotlinx.coroutines.internal.q r9) {
        /*
            r8 = this;
        L0:
            java.lang.Object r0 = r8._state
            java.lang.Object r1 = kotlinx.coroutines.selects.i.f293284a
            kotlinx.coroutines.internal.l0 r2 = kotlinx.coroutines.s.f293225a
            r3 = 0
            if (r0 != r1) goto L42
            r4 = 0
            r5 = 1
            if (r9 != 0) goto L20
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.selects.f.f293281h
        Lf:
            boolean r6 = r0.compareAndSet(r8, r1, r3)
            if (r6 == 0) goto L17
            r4 = r5
            goto L1d
        L17:
            java.lang.Object r6 = r0.get(r8)
            if (r6 == r1) goto Lf
        L1d:
            if (r4 != 0) goto L3e
            goto L0
        L20:
            kotlinx.coroutines.selects.c r6 = new kotlinx.coroutines.selects.c
            r6.<init>(r9)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = kotlinx.coroutines.selects.f.f293281h
        L27:
            boolean r0 = r7.compareAndSet(r8, r1, r6)
            if (r0 == 0) goto L2f
            r4 = r5
            goto L35
        L2f:
            java.lang.Object r0 = r7.get(r8)
            if (r0 == r1) goto L27
        L35:
            if (r4 == 0) goto L0
            java.lang.Object r9 = r6.c(r8)
            if (r9 == 0) goto L3e
            return r9
        L3e:
            r8.w()
            return r2
        L42:
            boolean r1 = r0 instanceof kotlinx.coroutines.internal.e0
            if (r1 == 0) goto L76
            if (r9 == 0) goto L70
            kotlinx.coroutines.internal.d r1 = r9.a()
            boolean r2 = r1 instanceof kotlinx.coroutines.selects.a
            if (r2 == 0) goto L64
            r2 = r1
            kotlinx.coroutines.selects.a r2 = (kotlinx.coroutines.selects.a) r2
            kotlinx.coroutines.selects.f r2 = r2.f293273b
            if (r2 == r8) goto L58
            goto L64
        L58:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "Cannot use matching select clauses on the same object"
            java.lang.String r0 = r0.toString()
            r9.<init>(r0)
            throw r9
        L64:
            r2 = r0
            kotlinx.coroutines.internal.e0 r2 = (kotlinx.coroutines.internal.e0) r2
            boolean r1 = r1.b(r2)
            if (r1 == 0) goto L70
            java.lang.Object r9 = kotlinx.coroutines.internal.c.f293135b
            return r9
        L70:
            kotlinx.coroutines.internal.e0 r0 = (kotlinx.coroutines.internal.e0) r0
            r0.c(r8)
            goto L0
        L76:
            if (r9 != 0) goto L79
            return r3
        L79:
            kotlinx.coroutines.internal.o r9 = r9.f293167c
            if (r0 != r9) goto L7e
            return r2
        L7e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.selects.f.C(kotlinx.coroutines.internal.q):java.lang.Object");
    }

    @Override // vh5.e
    public vh5.e getCallerFrame() {
        Continuation continuation = this.f293283g;
        if (continuation instanceof vh5.e) {
            return (vh5.e) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public l getContext() {
        return this.f293283g.getContext();
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        while (true) {
            Object obj2 = this._result;
            Object obj3 = i.f293286c;
            boolean z16 = false;
            if (obj2 == obj3) {
                Object objB = h0.b(obj, null);
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f293282i;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, objB)) {
                        z16 = true;
                        break;
                    } else if (atomicReferenceFieldUpdater.get(this) != obj3) {
                        break;
                    }
                }
                if (z16) {
                    return;
                }
            } else {
                uh5.a aVar = uh5.a.f373049d;
                if (obj2 != aVar) {
                    throw new IllegalStateException("Already resumed");
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f293282i;
                Object obj4 = i.f293287d;
                while (true) {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, aVar, obj4)) {
                        z16 = true;
                        break;
                    } else if (atomicReferenceFieldUpdater2.get(this) != aVar) {
                        break;
                    }
                }
                if (z16) {
                    if (!Result.m317isFailureimpl(obj)) {
                        this.f293283g.resumeWith(obj);
                        return;
                    }
                    Continuation continuation = this.f293283g;
                    Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
                    o.d(thM314exceptionOrNullimpl);
                    continuation.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(thM314exceptionOrNullimpl)));
                    return;
                }
            }
        }
    }

    @Override // kotlinx.coroutines.internal.t
    public String toString() {
        return "SelectInstance(state=" + this._state + ", result=" + this._result + ')';
    }

    public void u(r1 r1Var) {
        b bVar = new b(r1Var);
        if (!y()) {
            while (!n().i(bVar, this)) {
            }
            if (!y()) {
                return;
            }
        }
        r1Var.dispose();
    }

    public final void w() {
        r1 r1Var = (r1) this._parentHandle;
        if (r1Var != null) {
            r1Var.dispose();
        }
        for (t tVarM = (t) l(); !o.b(tVarM, this); tVarM = tVarM.m()) {
            if (tVarM instanceof b) {
                ((b) tVarM).f293276g.dispose();
            }
        }
    }

    public final Object x() throws Throwable {
        boolean z16;
        if (!y()) {
            l context = getContext();
            int i16 = q2.K0;
            q2 q2Var = (q2) context.get(p2.f293217d);
            if (q2Var != null) {
                r1 r1VarB = o2.b(q2Var, true, false, new d(this), 2, null);
                this._parentHandle = r1VarB;
                if (y()) {
                    r1VarB.dispose();
                }
            }
        }
        Object obj = this._result;
        Object obj2 = i.f293286c;
        if (obj == obj2) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f293282i;
            uh5.a aVar = uh5.a.f373049d;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, aVar)) {
                    z16 = true;
                    break;
                }
                if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    z16 = false;
                    break;
                }
            }
            if (z16) {
                return uh5.a.f373049d;
            }
            obj = this._result;
        }
        if (obj == i.f293287d) {
            throw new IllegalStateException("Already resumed");
        }
        if (obj instanceof d0) {
            throw ((d0) obj).f292820a;
        }
        return obj;
    }

    public boolean y() {
        while (true) {
            Object obj = this._state;
            if (obj == i.f293284a) {
                return false;
            }
            if (!(obj instanceof e0)) {
                return true;
            }
            ((e0) obj).c(this);
        }
    }

    public void z(long j16, di5.l lVar) {
        if (j16 > 0) {
            u(j1.d(getContext()).k(j16, new e(this, lVar), getContext()));
            return;
        }
        if (B()) {
            try {
                m0.e(lVar, 1);
                Object objInvoke = lVar.invoke(this);
                if (objInvoke != uh5.a.f373049d) {
                    resumeWith(Result.m311constructorimpl(objInvoke));
                }
            } catch (Throwable th6) {
                Result.Companion companion = Result.INSTANCE;
                resumeWith(Result.m311constructorimpl(ResultKt.createFailure(th6)));
            }
        }
    }
}
