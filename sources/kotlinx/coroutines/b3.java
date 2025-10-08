package kotlinx.coroutines;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public class b3 implements q2, y, j3 {

    /* renamed from: d */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f292797d = AtomicReferenceFieldUpdater.newUpdater(b3.class, Object.class, "_state");
    private volatile /* synthetic */ Object _parentHandle;
    private volatile /* synthetic */ Object _state;

    public b3(boolean z16) {
        this._state = z16 ? c3.f292817g : c3.f292816f;
        this._parentHandle = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Throwable] */
    public final Throwable A(Object obj) {
        CancellationException cancellationExceptionC;
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th6 = (Throwable) obj;
            return th6 == null ? new r2(x(), null, this) : th6;
        }
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        }
        b3 b3Var = (b3) ((j3) obj);
        Object objJ = b3Var.J();
        if (objJ instanceof y2) {
            cancellationExceptionC = ((y2) objJ).c();
        } else if (objJ instanceof d0) {
            cancellationExceptionC = ((d0) objJ).f292820a;
        } else {
            if (objJ instanceof j2) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objJ).toString());
            }
            cancellationExceptionC = null;
        }
        CancellationException r2Var = cancellationExceptionC instanceof CancellationException ? cancellationExceptionC : null;
        if (r2Var == null) {
            r2Var = new r2("Parent job is ".concat(b3Var.e0(objJ)), cancellationExceptionC, b3Var);
        }
        return r2Var;
    }

    public final Object B(y2 y2Var, Object obj) throws Throwable {
        Throwable thE;
        d0 d0Var = obj instanceof d0 ? (d0) obj : null;
        Throwable th6 = d0Var != null ? d0Var.f292820a : null;
        synchronized (y2Var) {
            y2Var.e();
            List<Throwable> listH = y2Var.h(th6);
            thE = E(y2Var, listH);
            if (thE != null && listH.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(listH.size()));
                for (Throwable th7 : listH) {
                    if (th7 != thE && th7 != thE && !(th7 instanceof CancellationException) && setNewSetFromMap.add(th7)) {
                        oh5.a.a(thE, th7);
                    }
                }
            }
        }
        if (thE != null && thE != th6) {
            obj = new d0(thE, false, 2, null);
        }
        if (thE != null) {
            if (w(thE) || K(thE)) {
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
                }
                d0.f292819b.compareAndSet((d0) obj, 0, 1);
            }
        }
        Y(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f292797d;
        Object k2Var = obj instanceof j2 ? new k2((j2) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, y2Var, k2Var) && atomicReferenceFieldUpdater.get(this) == y2Var) {
        }
        z(y2Var, obj);
        return obj;
    }

    public final CancellationException C() {
        CancellationException cancellationException;
        Object objJ = J();
        if (!(objJ instanceof y2)) {
            if (objJ instanceof j2) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(objJ instanceof d0)) {
                return new r2(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th6 = ((d0) objJ).f292820a;
            cancellationException = th6 instanceof CancellationException ? (CancellationException) th6 : null;
            return cancellationException == null ? new r2(x(), th6, this) : cancellationException;
        }
        Throwable thC = ((y2) objJ).c();
        if (thC == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String strConcat = getClass().getSimpleName().concat(" is cancelling");
        cancellationException = thC instanceof CancellationException ? (CancellationException) thC : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        if (strConcat == null) {
            strConcat = x();
        }
        return new r2(strConcat, thC, this);
    }

    public final Object D() throws Throwable {
        Object objJ = J();
        if (!(!(objJ instanceof j2))) {
            throw new IllegalStateException("This job has not completed yet".toString());
        }
        if (objJ instanceof d0) {
            throw ((d0) objJ).f292820a;
        }
        return c3.a(objJ);
    }

    public final Throwable E(y2 y2Var, List list) {
        Object next;
        Object obj = null;
        if (list.isEmpty()) {
            if (y2Var.e()) {
                return new r2(x(), null, this);
            }
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!(((Throwable) next) instanceof CancellationException)) {
                break;
            }
        }
        Throwable th6 = (Throwable) next;
        if (th6 != null) {
            return th6;
        }
        Throwable th7 = (Throwable) list.get(0);
        if (th7 instanceof v3) {
            Iterator it5 = list.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                Object next2 = it5.next();
                Throwable th8 = (Throwable) next2;
                if (th8 != th7 && (th8 instanceof v3)) {
                    obj = next2;
                    break;
                }
            }
            Throwable th9 = (Throwable) obj;
            if (th9 != null) {
                return th9;
            }
        }
        return th7;
    }

    public boolean F() {
        return true;
    }

    public boolean G() {
        return this instanceof a0;
    }

    public final g3 H(j2 j2Var) {
        g3 g3VarD = j2Var.d();
        if (g3VarD != null) {
            return g3VarD;
        }
        if (j2Var instanceof u1) {
            return new g3();
        }
        if (j2Var instanceof v2) {
            a0((v2) j2Var);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + j2Var).toString());
    }

    public final w I() {
        return (w) this._parentHandle;
    }

    public final Object J() {
        while (true) {
            Object obj = this._state;
            if (!(obj instanceof kotlinx.coroutines.internal.e0)) {
                return obj;
            }
            ((kotlinx.coroutines.internal.e0) obj).c(this);
        }
    }

    public boolean K(Throwable th6) {
        return false;
    }

    public void L(Throwable th6) throws Throwable {
        throw th6;
    }

    public final void M(q2 q2Var) {
        h3 h3Var = h3.f293123d;
        if (q2Var == null) {
            this._parentHandle = h3Var;
            return;
        }
        b3 b3Var = (b3) q2Var;
        b3Var.c0();
        w wVar = (w) o2.b(b3Var, true, false, new x(this), 2, null);
        this._parentHandle = wVar;
        if (Q()) {
            wVar.dispose();
            this._parentHandle = h3Var;
        }
    }

    public final r1 N(di5.l lVar) {
        return O(false, true, lVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:222:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v6, types: [kotlinx.coroutines.i2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final kotlinx.coroutines.r1 O(boolean r11, boolean r12, di5.l r13) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.b3.O(boolean, boolean, di5.l):kotlinx.coroutines.r1");
    }

    public final boolean P() {
        Object objJ = J();
        return (objJ instanceof d0) || ((objJ instanceof y2) && ((y2) objJ).e());
    }

    public final boolean Q() {
        return !(J() instanceof j2);
    }

    public boolean R() {
        return this instanceof j;
    }

    public final Object S(Continuation continuation) {
        boolean z16;
        while (true) {
            Object objJ = J();
            if (!(objJ instanceof j2)) {
                z16 = false;
                break;
            }
            if (d0(objJ) >= 0) {
                z16 = true;
                break;
            }
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (!z16) {
            u2.g(continuation.getContext());
            return f0Var;
        }
        r rVar = new r(uh5.f.b(continuation), 1);
        rVar.j();
        rVar.l(new s1(N(new m3(rVar))));
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        if (objI != aVar) {
            objI = f0Var;
        }
        return objI == aVar ? objI : f0Var;
    }

    public final boolean T(Object obj) throws Throwable {
        Object objF0;
        do {
            objF0 = f0(J(), obj);
            if (objF0 == c3.f292811a) {
                return false;
            }
            if (objF0 == c3.f292812b) {
                return true;
            }
        } while (objF0 == c3.f292813c);
        r(objF0);
        return true;
    }

    public final Object U(Object obj) throws Throwable {
        Object objF0;
        do {
            objF0 = f0(J(), obj);
            if (objF0 == c3.f292811a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                d0 d0Var = obj instanceof d0 ? (d0) obj : null;
                throw new IllegalStateException(str, d0Var != null ? d0Var.f292820a : null);
            }
        } while (objF0 == c3.f292813c);
        return objF0;
    }

    public String V() {
        return getClass().getSimpleName();
    }

    public final x W(kotlinx.coroutines.internal.t tVar) {
        while (tVar.p()) {
            tVar = tVar.n();
        }
        while (true) {
            tVar = tVar.m();
            if (!tVar.p()) {
                if (tVar instanceof x) {
                    return (x) tVar;
                }
                if (tVar instanceof g3) {
                    return null;
                }
            }
        }
    }

    public final void X(g3 g3Var, Throwable th6) throws Throwable {
        g0 g0Var = null;
        for (kotlinx.coroutines.internal.t tVarM = (kotlinx.coroutines.internal.t) g3Var.l(); !kotlin.jvm.internal.o.b(tVarM, g3Var); tVarM = tVarM.m()) {
            if (tVarM instanceof s2) {
                v2 v2Var = (v2) tVarM;
                try {
                    v2Var.u(th6);
                } catch (Throwable th7) {
                    if (g0Var != null) {
                        oh5.a.a(g0Var, th7);
                    } else {
                        g0Var = new g0("Exception in completion handler " + v2Var + " for " + this, th7);
                    }
                }
            }
        }
        if (g0Var != null) {
            L(g0Var);
        }
        w(th6);
    }

    public void Y(Object obj) {
    }

    public void Z() {
    }

    @Override // kotlinx.coroutines.q2
    public boolean a() {
        Object objJ = J();
        return (objJ instanceof j2) && ((j2) objJ).a();
    }

    public final void a0(v2 v2Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        boolean z16;
        g3 g3Var = new g3();
        v2Var.getClass();
        kotlinx.coroutines.internal.t.f293175e.lazySet(g3Var, v2Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = kotlinx.coroutines.internal.t.f293174d;
        atomicReferenceFieldUpdater2.lazySet(g3Var, v2Var);
        while (true) {
            if (v2Var.l() != v2Var) {
                break;
            }
            while (true) {
                if (atomicReferenceFieldUpdater2.compareAndSet(v2Var, v2Var, g3Var)) {
                    z16 = true;
                    break;
                } else if (atomicReferenceFieldUpdater2.get(v2Var) != v2Var) {
                    z16 = false;
                    break;
                }
            }
            if (z16) {
                g3Var.k(v2Var);
                break;
            }
        }
        kotlinx.coroutines.internal.t tVarM = v2Var.m();
        do {
            atomicReferenceFieldUpdater = f292797d;
            if (atomicReferenceFieldUpdater.compareAndSet(this, v2Var, tVarM)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == v2Var);
    }

    @Override // kotlinx.coroutines.q2
    public void b(CancellationException cancellationException) throws Throwable {
        if (cancellationException == null) {
            cancellationException = new r2(x(), null, this);
        }
        v(cancellationException);
    }

    public final void b0(kotlinx.coroutines.selects.h hVar, di5.p pVar) {
        Object objJ;
        kotlinx.coroutines.selects.f fVar;
        do {
            objJ = J();
            fVar = (kotlinx.coroutines.selects.f) hVar;
            if (fVar.y()) {
                return;
            }
            if (!(objJ instanceof j2)) {
                if (fVar.B()) {
                    if (objJ instanceof d0) {
                        fVar.A(((d0) objJ).f292820a);
                        return;
                    } else {
                        bl5.a.a(pVar, c3.a(objJ), fVar);
                        return;
                    }
                }
                return;
            }
        } while (d0(objJ) != 0);
        fVar.u(N(new o3(fVar, pVar)));
    }

    public Object c() {
        return D();
    }

    public final boolean c0() {
        int iD0;
        do {
            iD0 = d0(J());
            if (iD0 == 0) {
                return false;
            }
        } while (iD0 != 1);
        return true;
    }

    public final int d0(Object obj) {
        boolean z16 = obj instanceof u1;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f292797d;
        boolean z17 = false;
        if (z16) {
            if (((u1) obj).f293328d) {
                return 0;
            }
            u1 u1Var = c3.f292817g;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, u1Var)) {
                    z17 = true;
                    break;
                }
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            if (!z17) {
                return -1;
            }
            Z();
            return 1;
        }
        if (!(obj instanceof i2)) {
            return 0;
        }
        g3 g3Var = ((i2) obj).f293127d;
        while (true) {
            if (atomicReferenceFieldUpdater.compareAndSet(this, obj, g3Var)) {
                z17 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                break;
            }
        }
        if (!z17) {
            return -1;
        }
        Z();
        return 1;
    }

    public final String e0(Object obj) {
        if (!(obj instanceof y2)) {
            return obj instanceof j2 ? ((j2) obj).a() ? "Active" : "New" : obj instanceof d0 ? "Cancelled" : "Completed";
        }
        y2 y2Var = (y2) obj;
        return y2Var.e() ? "Cancelling" : y2Var.f() ? "Completing" : "Active";
    }

    public final Object f0(Object obj, Object obj2) throws Throwable {
        boolean z16;
        if (!(obj instanceof j2)) {
            return c3.f292811a;
        }
        boolean z17 = true;
        boolean z18 = false;
        if (((obj instanceof u1) || (obj instanceof v2)) && !(obj instanceof x) && !(obj2 instanceof d0)) {
            j2 j2Var = (j2) obj;
            Object k2Var = obj2 instanceof j2 ? new k2((j2) obj2) : obj2;
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f292797d;
                if (atomicReferenceFieldUpdater.compareAndSet(this, j2Var, k2Var)) {
                    z16 = true;
                    break;
                }
                if (atomicReferenceFieldUpdater.get(this) != j2Var) {
                    z16 = false;
                    break;
                }
            }
            if (z16) {
                Y(obj2);
                z(j2Var, obj2);
            } else {
                z17 = false;
            }
            return z17 ? obj2 : c3.f292813c;
        }
        j2 j2Var2 = (j2) obj;
        g3 g3VarH = H(j2Var2);
        if (g3VarH == null) {
            return c3.f292813c;
        }
        x xVarW = null;
        y2 y2Var = j2Var2 instanceof y2 ? (y2) j2Var2 : null;
        if (y2Var == null) {
            y2Var = new y2(g3VarH, false, null);
        }
        synchronized (y2Var) {
            if (y2Var.f()) {
                return c3.f292811a;
            }
            y2Var.i(true);
            if (y2Var != j2Var2) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f292797d;
                while (true) {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, j2Var2, y2Var)) {
                        z18 = true;
                        break;
                    }
                    if (atomicReferenceFieldUpdater2.get(this) != j2Var2) {
                        break;
                    }
                }
                if (!z18) {
                    return c3.f292813c;
                }
            }
            boolean zE = y2Var.e();
            d0 d0Var = obj2 instanceof d0 ? (d0) obj2 : null;
            if (d0Var != null) {
                y2Var.b(d0Var.f292820a);
            }
            Throwable thC = y2Var.c();
            if (!Boolean.valueOf(true ^ zE).booleanValue()) {
                thC = null;
            }
            if (thC != null) {
                X(g3VarH, thC);
            }
            x xVar = j2Var2 instanceof x ? (x) j2Var2 : null;
            if (xVar == null) {
                g3 g3VarD = j2Var2.d();
                if (g3VarD != null) {
                    xVarW = W(g3VarD);
                }
            } else {
                xVarW = xVar;
            }
            return (xVarW == null || !g0(y2Var, xVarW, obj2)) ? B(y2Var, obj2) : c3.f292812b;
        }
    }

    @Override // th5.l
    public Object fold(Object obj, di5.p operation) {
        kotlin.jvm.internal.o.g(operation, "operation");
        return operation.invoke(obj, this);
    }

    public final boolean g0(y2 y2Var, x xVar, Object obj) {
        while (o2.b(xVar.f293345h, false, false, new x2(this, y2Var, xVar, obj), 1, null) == h3.f293123d) {
            xVar = W(xVar);
            if (xVar == null) {
                return false;
            }
        }
        return true;
    }

    @Override // th5.l
    public th5.i get(th5.j jVar) {
        return th5.h.a(this, jVar);
    }

    @Override // th5.i
    public final th5.j getKey() {
        return p2.f293217d;
    }

    public void m(kotlinx.coroutines.selects.h hVar, di5.p pVar) {
        b0(hVar, pVar);
    }

    @Override // th5.l
    public th5.l minusKey(th5.j jVar) {
        return th5.h.b(this, jVar);
    }

    @Override // th5.l
    public th5.l plus(th5.l context) {
        kotlin.jvm.internal.o.g(context, "context");
        return th5.g.a(this, context);
    }

    public void r(Object obj) {
    }

    public void s(Object obj) {
        r(obj);
    }

    public final Object t(Continuation continuation) throws Throwable {
        Object objJ;
        do {
            objJ = J();
            if (!(objJ instanceof j2)) {
                if (objJ instanceof d0) {
                    throw ((d0) objJ).f292820a;
                }
                return c3.a(objJ);
            }
        } while (d0(objJ) < 0);
        w2 w2Var = new w2(uh5.f.b(continuation), this);
        w2Var.j();
        w2Var.l(new s1(N(new l3(w2Var))));
        Object objI = w2Var.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(V() + '{' + e0(J()) + '}');
        sb6.append('@');
        sb6.append(b1.a(this));
        return sb6.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:181:0x00f5, code lost:
    
        r0 = r11;
     */
    /* JADX WARN: Removed duplicated region for block: B:169:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x00c5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0040 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean u(java.lang.Object r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.b3.u(java.lang.Object):boolean");
    }

    public void v(Throwable th6) throws Throwable {
        u(th6);
    }

    public final boolean w(Throwable th6) {
        if (R()) {
            return true;
        }
        boolean z16 = th6 instanceof CancellationException;
        w wVar = (w) this._parentHandle;
        return (wVar == null || wVar == h3.f293123d) ? z16 : wVar.g(th6) || z16;
    }

    public String x() {
        return "Job was cancelled";
    }

    public boolean y(Throwable th6) {
        if (th6 instanceof CancellationException) {
            return true;
        }
        return u(th6) && F();
    }

    public final void z(j2 j2Var, Object obj) throws Throwable {
        w wVar = (w) this._parentHandle;
        if (wVar != null) {
            wVar.dispose();
            this._parentHandle = h3.f293123d;
        }
        g0 g0Var = null;
        d0 d0Var = obj instanceof d0 ? (d0) obj : null;
        Throwable th6 = d0Var != null ? d0Var.f292820a : null;
        if (j2Var instanceof v2) {
            try {
                ((v2) j2Var).u(th6);
                return;
            } catch (Throwable th7) {
                L(new g0("Exception in completion handler " + j2Var + " for " + this, th7));
                return;
            }
        }
        g3 g3VarD = j2Var.d();
        if (g3VarD != null) {
            for (kotlinx.coroutines.internal.t tVarM = (kotlinx.coroutines.internal.t) g3VarD.l(); !kotlin.jvm.internal.o.b(tVarM, g3VarD); tVarM = tVarM.m()) {
                if (tVarM instanceof v2) {
                    v2 v2Var = (v2) tVarM;
                    try {
                        v2Var.u(th6);
                    } catch (Throwable th8) {
                        if (g0Var != null) {
                            oh5.a.a(g0Var, th8);
                        } else {
                            g0Var = new g0("Exception in completion handler " + v2Var + " for " + this, th8);
                        }
                    }
                }
            }
            if (g0Var != null) {
                L(g0Var);
            }
        }
    }
}
