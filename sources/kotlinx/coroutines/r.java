package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.DispatchedContinuation;

/* loaded from: classes12.dex */
public class r extends m1 implements q, vh5.e {

    /* renamed from: g */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f293219g = AtomicIntegerFieldUpdater.newUpdater(r.class, "_decision");

    /* renamed from: h */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f293220h = AtomicReferenceFieldUpdater.newUpdater(r.class, Object.class, "_state");
    private volatile /* synthetic */ int _decision;
    private volatile /* synthetic */ Object _state;

    /* renamed from: d */
    public final Continuation f293221d;

    /* renamed from: e */
    public final th5.l f293222e;

    /* renamed from: f */
    public r1 f293223f;

    public r(Continuation continuation, int i16) {
        super(i16);
        this.f293221d = continuation;
        this.f293222e = continuation.getContext();
        this._decision = 0;
        this._state = b.f292796d;
    }

    public final void a(di5.l lVar, Throwable th6) {
        try {
            lVar.invoke(th6);
        } catch (Throwable th7) {
            t0.a(this.f293222e, new g0("Exception in invokeOnCancellation handler for " + this, th7));
        }
    }

    public final void b(n nVar, Throwable th6) {
        try {
            nVar.a(th6);
        } catch (Throwable th7) {
            t0.a(this.f293222e, new g0("Exception in invokeOnCancellation handler for " + this, th7));
        }
    }

    public final void c(di5.l lVar, Throwable th6) {
        try {
            lVar.invoke(th6);
        } catch (Throwable th7) {
            t0.a(this.f293222e, new g0("Exception in resume onCancellation handler for " + this, th7));
        }
    }

    @Override // kotlinx.coroutines.m1
    public void cancelCompletedResult$kotlinx_coroutines_core(Object obj, Throwable th6) {
        while (true) {
            Object obj2 = this._state;
            if (obj2 instanceof i3) {
                throw new IllegalStateException("Not completed".toString());
            }
            if (obj2 instanceof d0) {
                return;
            }
            boolean z16 = true;
            if (obj2 instanceof c0) {
                c0 c0Var = (c0) obj2;
                if (!(!(c0Var.f292806e != null))) {
                    throw new IllegalStateException("Must be called at most once".toString());
                }
                c0 c0VarA = c0.a(c0Var, null, null, null, null, th6, 15, null);
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f293220h;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, c0VarA)) {
                        break;
                    } else if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        z16 = false;
                        break;
                    }
                }
                if (z16) {
                    n nVar = c0Var.f292803b;
                    if (nVar != null) {
                        b(nVar, th6);
                    }
                    di5.l lVar = c0Var.f292804c;
                    if (lVar != null) {
                        c(lVar, th6);
                        return;
                    }
                    return;
                }
            } else {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f293220h;
                c0 c0Var2 = new c0(obj2, null, null, null, th6, 14, null);
                while (true) {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj2, c0Var2)) {
                        break;
                    } else if (atomicReferenceFieldUpdater2.get(this) != obj2) {
                        z16 = false;
                        break;
                    }
                }
                if (z16) {
                    return;
                }
            }
        }
    }

    public boolean d(Throwable th6) {
        Object obj;
        boolean z16;
        boolean z17;
        do {
            obj = this._state;
            z16 = false;
            if (!(obj instanceof i3)) {
                return false;
            }
            z17 = obj instanceof n;
            u uVar = new u(this, th6, z17);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f293220h;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, uVar)) {
                    z16 = true;
                    break;
                }
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
        } while (!z16);
        n nVar = z17 ? (n) obj : null;
        if (nVar != null) {
            b(nVar, th6);
        }
        f();
        g(this.resumeMode);
        return true;
    }

    public final void e() {
        r1 r1Var = this.f293223f;
        if (r1Var == null) {
            return;
        }
        r1Var.dispose();
        this.f293223f = h3.f293123d;
    }

    public final void f() {
        if (isReusable()) {
            return;
        }
        e();
    }

    /* JADX WARN: Finally extract failed */
    public final void g(int i16) {
        boolean z16;
        while (true) {
            int i17 = this._decision;
            if (i17 != 0) {
                if (i17 != 1) {
                    throw new IllegalStateException("Already resumed".toString());
                }
                z16 = false;
            } else if (f293219g.compareAndSet(this, 0, 2)) {
                z16 = true;
                break;
            }
        }
        if (z16) {
            return;
        }
        Continuation continuation = this.f293221d;
        boolean z17 = i16 == 4;
        if (!z17 && (continuation instanceof DispatchedContinuation)) {
            boolean z18 = i16 == 1 || i16 == 2;
            int i18 = this.resumeMode;
            if (z18 == (i18 == 1 || i18 == 2)) {
                o0 o0Var = ((DispatchedContinuation) continuation).dispatcher;
                th5.l context = continuation.getContext();
                if (o0Var.v(context)) {
                    o0Var.t(context, this);
                    return;
                }
                v1 v1VarA = t3.f293325a.a();
                if (v1VarA.C()) {
                    v1VarA.A(this);
                    return;
                }
                v1VarA.B(true);
                try {
                    n1.a(this, this.f293221d, true);
                    do {
                    } while (v1VarA.E());
                } catch (Throwable th6) {
                    try {
                        handleFatalException(th6, null);
                    } finally {
                        v1VarA.z(true);
                    }
                }
                return;
            }
        }
        n1.a(this, continuation, z17);
    }

    @Override // vh5.e
    public vh5.e getCallerFrame() {
        Continuation continuation = this.f293221d;
        if (continuation instanceof vh5.e) {
            return (vh5.e) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public th5.l getContext() {
        return this.f293222e;
    }

    @Override // kotlinx.coroutines.m1
    public final Continuation getDelegate$kotlinx_coroutines_core() {
        return this.f293221d;
    }

    @Override // kotlinx.coroutines.m1
    public Throwable getExceptionalResult$kotlinx_coroutines_core(Object obj) {
        Throwable exceptionalResult$kotlinx_coroutines_core = super.getExceptionalResult$kotlinx_coroutines_core(obj);
        if (exceptionalResult$kotlinx_coroutines_core != null) {
            return exceptionalResult$kotlinx_coroutines_core;
        }
        return null;
    }

    @Override // kotlinx.coroutines.m1
    public Object getSuccessfulResult$kotlinx_coroutines_core(Object obj) {
        return obj instanceof c0 ? ((c0) obj).f292802a : obj;
    }

    public Throwable h(q2 q2Var) {
        return ((b3) q2Var).C();
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x006f, code lost:
    
        if (r1 != 2) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0072, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0073, code lost:
    
        if (r3 == false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0075, code lost:
    
        r1 = (kotlinx.coroutines.q2) r6.f293222e.get(kotlinx.coroutines.p2.f293217d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x007f, code lost:
    
        if (r1 == null) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0085, code lost:
    
        if (r1.a() == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0088, code lost:
    
        r1 = ((kotlinx.coroutines.b3) r1).C();
        cancelCompletedResult$kotlinx_coroutines_core(r0, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0091, code lost:
    
        throw r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0096, code lost:
    
        return getSuccessfulResult$kotlinx_coroutines_core(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x009b, code lost:
    
        throw ((kotlinx.coroutines.d0) r0).f292820a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0024, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0025, code lost:
    
        if (r1 == false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0029, code lost:
    
        if (r6.f293223f != null) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x002b, code lost:
    
        k();
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x002e, code lost:
    
        if (r0 == false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0030, code lost:
    
        r0 = r6.f293221d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0034, code lost:
    
        if ((r0 instanceof kotlinx.coroutines.internal.DispatchedContinuation) == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0036, code lost:
    
        r5 = (kotlinx.coroutines.internal.DispatchedContinuation) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0039, code lost:
    
        if (r5 == null) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x003b, code lost:
    
        r0 = r5.tryReleaseClaimedContinuation(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x003f, code lost:
    
        if (r0 != null) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0042, code lost:
    
        e();
        d(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x004a, code lost:
    
        return uh5.a.f373049d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x004b, code lost:
    
        if (r0 == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x004d, code lost:
    
        r0 = r6.f293221d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0051, code lost:
    
        if ((r0 instanceof kotlinx.coroutines.internal.DispatchedContinuation) == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0053, code lost:
    
        r5 = (kotlinx.coroutines.internal.DispatchedContinuation) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0056, code lost:
    
        if (r5 == null) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0058, code lost:
    
        r0 = r5.tryReleaseClaimedContinuation(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x005c, code lost:
    
        if (r0 != null) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x005f, code lost:
    
        e();
        d(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0065, code lost:
    
        r0 = r6._state;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0069, code lost:
    
        if ((r0 instanceof kotlinx.coroutines.d0) != false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x006b, code lost:
    
        r1 = r6.resumeMode;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x006d, code lost:
    
        if (r1 == 1) goto L103;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object i() {
        /*
            r6 = this;
            boolean r0 = r6.isReusable()
        L4:
            int r1 = r6._decision
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L1b
            if (r1 != r2) goto Lf
            r1 = r4
            goto L24
        Lf:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Already suspended"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L1b:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = kotlinx.coroutines.r.f293219g
            boolean r1 = r1.compareAndSet(r6, r4, r3)
            if (r1 == 0) goto L4
            r1 = r3
        L24:
            r5 = 0
            if (r1 == 0) goto L4b
            kotlinx.coroutines.r1 r1 = r6.f293223f
            if (r1 != 0) goto L2e
            r6.k()
        L2e:
            if (r0 == 0) goto L48
            kotlin.coroutines.Continuation r0 = r6.f293221d
            boolean r1 = r0 instanceof kotlinx.coroutines.internal.DispatchedContinuation
            if (r1 == 0) goto L39
            r5 = r0
            kotlinx.coroutines.internal.DispatchedContinuation r5 = (kotlinx.coroutines.internal.DispatchedContinuation) r5
        L39:
            if (r5 == 0) goto L48
            java.lang.Throwable r0 = r5.tryReleaseClaimedContinuation(r6)
            if (r0 != 0) goto L42
            goto L48
        L42:
            r6.e()
            r6.d(r0)
        L48:
            uh5.a r0 = uh5.a.f373049d
            return r0
        L4b:
            if (r0 == 0) goto L65
            kotlin.coroutines.Continuation r0 = r6.f293221d
            boolean r1 = r0 instanceof kotlinx.coroutines.internal.DispatchedContinuation
            if (r1 == 0) goto L56
            r5 = r0
            kotlinx.coroutines.internal.DispatchedContinuation r5 = (kotlinx.coroutines.internal.DispatchedContinuation) r5
        L56:
            if (r5 == 0) goto L65
            java.lang.Throwable r0 = r5.tryReleaseClaimedContinuation(r6)
            if (r0 != 0) goto L5f
            goto L65
        L5f:
            r6.e()
            r6.d(r0)
        L65:
            java.lang.Object r0 = r6._state
            boolean r1 = r0 instanceof kotlinx.coroutines.d0
            if (r1 != 0) goto L97
            int r1 = r6.resumeMode
            if (r1 == r3) goto L73
            if (r1 != r2) goto L72
            goto L73
        L72:
            r3 = r4
        L73:
            if (r3 == 0) goto L92
            th5.l r1 = r6.f293222e
            kotlinx.coroutines.p2 r2 = kotlinx.coroutines.p2.f293217d
            th5.i r1 = r1.get(r2)
            kotlinx.coroutines.q2 r1 = (kotlinx.coroutines.q2) r1
            if (r1 == 0) goto L92
            boolean r2 = r1.a()
            if (r2 == 0) goto L88
            goto L92
        L88:
            kotlinx.coroutines.b3 r1 = (kotlinx.coroutines.b3) r1
            java.util.concurrent.CancellationException r1 = r1.C()
            r6.cancelCompletedResult$kotlinx_coroutines_core(r0, r1)
            throw r1
        L92:
            java.lang.Object r0 = r6.getSuccessfulResult$kotlinx_coroutines_core(r0)
            return r0
        L97:
            kotlinx.coroutines.d0 r0 = (kotlinx.coroutines.d0) r0
            java.lang.Throwable r0 = r0.f292820a
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.r.i():java.lang.Object");
    }

    public final boolean isReusable() {
        return (this.resumeMode == 2) && ((DispatchedContinuation) this.f293221d).isReusable();
    }

    public void j() {
        r1 r1VarK = k();
        if (r1VarK != null && n()) {
            r1VarK.dispose();
            this.f293223f = h3.f293123d;
        }
    }

    public final r1 k() {
        int i16 = q2.K0;
        q2 q2Var = (q2) this.f293222e.get(p2.f293217d);
        if (q2Var == null) {
            return null;
        }
        r1 r1VarB = o2.b(q2Var, true, false, new v(this), 2, null);
        this.f293223f = r1VarB;
        return r1VarB;
    }

    public void l(di5.l lVar) {
        n l2Var = lVar instanceof n ? (n) lVar : new l2(lVar);
        while (true) {
            Object obj = this._state;
            boolean z16 = true;
            if (obj instanceof b) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f293220h;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, l2Var)) {
                        break;
                    } else if (atomicReferenceFieldUpdater.get(this) != obj) {
                        z16 = false;
                        break;
                    }
                }
                if (z16) {
                    return;
                }
            } else {
                if (obj instanceof n) {
                    o(lVar, obj);
                    throw null;
                }
                boolean z17 = obj instanceof d0;
                if (z17) {
                    d0 d0Var = (d0) obj;
                    d0Var.getClass();
                    if (!d0.f292819b.compareAndSet(d0Var, 0, 1)) {
                        o(lVar, obj);
                        throw null;
                    }
                    if (obj instanceof u) {
                        if (!z17) {
                            d0Var = null;
                        }
                        a(lVar, d0Var != null ? d0Var.f292820a : null);
                        return;
                    }
                    return;
                }
                if (obj instanceof c0) {
                    c0 c0Var = (c0) obj;
                    if (c0Var.f292803b != null) {
                        o(lVar, obj);
                        throw null;
                    }
                    if (l2Var instanceof i) {
                        return;
                    }
                    Throwable th6 = c0Var.f292806e;
                    if (th6 != null) {
                        a(lVar, th6);
                        return;
                    }
                    c0 c0VarA = c0.a(c0Var, null, l2Var, null, null, null, 29, null);
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f293220h;
                    while (true) {
                        if (atomicReferenceFieldUpdater2.compareAndSet(this, obj, c0VarA)) {
                            break;
                        } else if (atomicReferenceFieldUpdater2.get(this) != obj) {
                            z16 = false;
                            break;
                        }
                    }
                    if (z16) {
                        return;
                    }
                } else {
                    if (l2Var instanceof i) {
                        return;
                    }
                    c0 c0Var2 = new c0(obj, l2Var, null, null, null, 28, null);
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = f293220h;
                    while (true) {
                        if (atomicReferenceFieldUpdater3.compareAndSet(this, obj, c0Var2)) {
                            break;
                        } else if (atomicReferenceFieldUpdater3.get(this) != obj) {
                            z16 = false;
                            break;
                        }
                    }
                    if (z16) {
                        return;
                    }
                }
            }
        }
    }

    public boolean m() {
        return this._state instanceof i3;
    }

    public boolean n() {
        return !(this._state instanceof i3);
    }

    public final void o(di5.l lVar, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + lVar + ", already has " + obj).toString());
    }

    public String p() {
        return "CancellableContinuation";
    }

    public final boolean q() {
        Object obj = this._state;
        if ((obj instanceof c0) && ((c0) obj).f292805d != null) {
            e();
            return false;
        }
        this._decision = 0;
        this._state = b.f292796d;
        return true;
    }

    public void r(Object obj, di5.l lVar) {
        s(obj, this.resumeMode, lVar);
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
        if (thM314exceptionOrNullimpl != null) {
            obj = new d0(thM314exceptionOrNullimpl, false, 2, null);
        }
        s(obj, this.resumeMode, null);
    }

    public final void s(Object obj, int i16, di5.l lVar) {
        boolean z16;
        do {
            Object obj2 = this._state;
            z16 = false;
            if (!(obj2 instanceof i3)) {
                if (obj2 instanceof u) {
                    u uVar = (u) obj2;
                    uVar.getClass();
                    if (u.f293327c.compareAndSet(uVar, 0, 1)) {
                        if (lVar != null) {
                            c(lVar, uVar.f292820a);
                            return;
                        }
                        return;
                    }
                }
                throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
            }
            Object objU = u((i3) obj2, obj, i16, lVar, null);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f293220h;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objU)) {
                    z16 = true;
                    break;
                } else if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    break;
                }
            }
        } while (!z16);
        f();
        g(i16);
    }

    public void t(o0 o0Var, Object obj) {
        Continuation continuation = this.f293221d;
        DispatchedContinuation dispatchedContinuation = continuation instanceof DispatchedContinuation ? (DispatchedContinuation) continuation : null;
        s(obj, (dispatchedContinuation != null ? dispatchedContinuation.dispatcher : null) == o0Var ? 4 : this.resumeMode, null);
    }

    @Override // kotlinx.coroutines.m1
    public Object takeState$kotlinx_coroutines_core() {
        return this._state;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(p());
        sb6.append('(');
        sb6.append(b1.b(this.f293221d));
        sb6.append("){");
        Object obj = this._state;
        sb6.append(obj instanceof i3 ? "Active" : obj instanceof u ? "Cancelled" : "Completed");
        sb6.append("}@");
        sb6.append(b1.a(this));
        return sb6.toString();
    }

    public final Object u(i3 i3Var, Object obj, int i16, di5.l lVar, Object obj2) {
        if (obj instanceof d0) {
            return obj;
        }
        boolean z16 = true;
        if (i16 != 1 && i16 != 2) {
            z16 = false;
        }
        if (!z16 && obj2 == null) {
            return obj;
        }
        if (lVar != null || (((i3Var instanceof n) && !(i3Var instanceof i)) || obj2 != null)) {
            return new c0(obj, i3Var instanceof n ? (n) i3Var : null, lVar, obj2, null, 16, null);
        }
        return obj;
    }

    public final kotlinx.coroutines.internal.l0 v(Object obj, Object obj2, di5.l lVar) {
        kotlinx.coroutines.internal.l0 l0Var;
        boolean z16;
        do {
            Object obj3 = this._state;
            boolean z17 = obj3 instanceof i3;
            l0Var = s.f293225a;
            if (!z17) {
                if (!(obj3 instanceof c0)) {
                    return null;
                }
                if (obj2 == null || ((c0) obj3).f292805d != obj2) {
                    return null;
                }
                return l0Var;
            }
            Object objU = u((i3) obj3, obj, this.resumeMode, lVar, obj2);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f293220h;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, objU)) {
                    z16 = true;
                    break;
                }
                if (atomicReferenceFieldUpdater.get(this) != obj3) {
                    z16 = false;
                    break;
                }
            }
        } while (!z16);
        f();
        return l0Var;
    }
}
