package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.b1;

/* loaded from: classes12.dex */
public class t {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f293174d = AtomicReferenceFieldUpdater.newUpdater(t.class, Object.class, "_next");

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f293175e = AtomicReferenceFieldUpdater.newUpdater(t.class, Object.class, "_prev");

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f293176f = AtomicReferenceFieldUpdater.newUpdater(t.class, Object.class, "_removedRef");
    volatile /* synthetic */ Object _next = this;
    volatile /* synthetic */ Object _prev = this;
    private volatile /* synthetic */ Object _removedRef = null;

    public void dispose() {
        q();
    }

    public final boolean i(t tVar, t tVar2) {
        boolean z16;
        f293175e.lazySet(tVar, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f293174d;
        atomicReferenceFieldUpdater.lazySet(tVar, tVar2);
        while (true) {
            if (atomicReferenceFieldUpdater.compareAndSet(this, tVar2, tVar)) {
                z16 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(this) != tVar2) {
                z16 = false;
                break;
            }
        }
        if (!z16) {
            return false;
        }
        tVar.k(tVar2);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x004a, code lost:
    
        r7 = kotlinx.coroutines.internal.t.f293174d;
        r4 = ((kotlinx.coroutines.internal.f0) r4).f293142a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0054, code lost:
    
        if (r7.compareAndSet(r3, r2, r4) == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0056, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x005c, code lost:
    
        if (r7.get(r3) == r2) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x005e, code lost:
    
        if (r5 != false) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final kotlinx.coroutines.internal.t j(kotlinx.coroutines.internal.e0 r11) {
        /*
            r10 = this;
        L0:
            java.lang.Object r0 = r10._prev
            kotlinx.coroutines.internal.t r0 = (kotlinx.coroutines.internal.t) r0
            r1 = 0
            r2 = r0
        L6:
            r3 = r1
        L7:
            java.lang.Object r4 = r2._next
            r5 = 0
            r6 = 1
            if (r4 != r10) goto L24
            if (r0 != r2) goto L10
            return r2
        L10:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = kotlinx.coroutines.internal.t.f293175e
        L12:
            boolean r1 = r7.compareAndSet(r10, r0, r2)
            if (r1 == 0) goto L1a
            r5 = r6
            goto L20
        L1a:
            java.lang.Object r1 = r7.get(r10)
            if (r1 == r0) goto L12
        L20:
            if (r5 != 0) goto L23
            goto L0
        L23:
            return r2
        L24:
            boolean r7 = r10.p()
            if (r7 == 0) goto L2b
            return r1
        L2b:
            if (r4 != r11) goto L2e
            return r2
        L2e:
            boolean r7 = r4 instanceof kotlinx.coroutines.internal.e0
            if (r7 == 0) goto L44
            if (r11 == 0) goto L3e
            r0 = r4
            kotlinx.coroutines.internal.e0 r0 = (kotlinx.coroutines.internal.e0) r0
            boolean r0 = r11.b(r0)
            if (r0 == 0) goto L3e
            return r1
        L3e:
            kotlinx.coroutines.internal.e0 r4 = (kotlinx.coroutines.internal.e0) r4
            r4.c(r2)
            goto L0
        L44:
            boolean r7 = r4 instanceof kotlinx.coroutines.internal.f0
            if (r7 == 0) goto L68
            if (r3 == 0) goto L63
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = kotlinx.coroutines.internal.t.f293174d
            kotlinx.coroutines.internal.f0 r4 = (kotlinx.coroutines.internal.f0) r4
            kotlinx.coroutines.internal.t r4 = r4.f293142a
        L50:
            boolean r8 = r7.compareAndSet(r3, r2, r4)
            if (r8 == 0) goto L58
            r5 = r6
            goto L5e
        L58:
            java.lang.Object r8 = r7.get(r3)
            if (r8 == r2) goto L50
        L5e:
            if (r5 != 0) goto L61
            goto L0
        L61:
            r2 = r3
            goto L6
        L63:
            java.lang.Object r2 = r2._prev
            kotlinx.coroutines.internal.t r2 = (kotlinx.coroutines.internal.t) r2
            goto L7
        L68:
            r3 = r4
            kotlinx.coroutines.internal.t r3 = (kotlinx.coroutines.internal.t) r3
            r9 = r3
            r3 = r2
            r2 = r9
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.t.j(kotlinx.coroutines.internal.e0):kotlinx.coroutines.internal.t");
    }

    public final void k(t tVar) {
        boolean z16;
        do {
            t tVar2 = (t) tVar._prev;
            if (l() != tVar) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f293175e;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(tVar, tVar2, this)) {
                    z16 = true;
                    break;
                } else if (atomicReferenceFieldUpdater.get(tVar) != tVar2) {
                    z16 = false;
                    break;
                }
            }
        } while (!z16);
        if (p()) {
            tVar.j(null);
        }
    }

    public final Object l() {
        while (true) {
            Object obj = this._next;
            if (!(obj instanceof e0)) {
                return obj;
            }
            ((e0) obj).c(this);
        }
    }

    public final t m() {
        t tVar;
        Object objL = l();
        f0 f0Var = objL instanceof f0 ? (f0) objL : null;
        return (f0Var == null || (tVar = f0Var.f293142a) == null) ? (t) objL : tVar;
    }

    public final t n() {
        t tVarJ = j(null);
        if (tVarJ == null) {
            Object obj = this._prev;
            while (true) {
                tVarJ = (t) obj;
                if (!tVarJ.p()) {
                    break;
                }
                obj = tVarJ._prev;
            }
        }
        return tVarJ;
    }

    public final void o() {
        t tVar = this;
        while (true) {
            Object objL = tVar.l();
            if (!(objL instanceof f0)) {
                tVar.j(null);
                return;
            }
            tVar = ((f0) objL).f293142a;
        }
    }

    public boolean p() {
        return l() instanceof f0;
    }

    public boolean q() {
        return r() == null;
    }

    public final t r() {
        t tVar;
        boolean z16;
        do {
            Object objL = l();
            if (objL instanceof f0) {
                return ((f0) objL).f293142a;
            }
            if (objL == this) {
                return (t) objL;
            }
            tVar = (t) objL;
            f0 f0VarS = tVar.s();
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f293174d;
                if (atomicReferenceFieldUpdater.compareAndSet(this, objL, f0VarS)) {
                    z16 = true;
                    break;
                }
                if (atomicReferenceFieldUpdater.get(this) != objL) {
                    z16 = false;
                    break;
                }
            }
        } while (!z16);
        tVar.j(null);
        return null;
    }

    public final f0 s() {
        f0 f0Var = (f0) this._removedRef;
        if (f0Var != null) {
            return f0Var;
        }
        f0 f0Var2 = new f0(this);
        f293176f.lazySet(this, f0Var2);
        return f0Var2;
    }

    public final int t(t tVar, t tVar2, p pVar) {
        boolean z16;
        f293175e.lazySet(tVar, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f293174d;
        atomicReferenceFieldUpdater.lazySet(tVar, tVar2);
        pVar.f293163c = tVar2;
        while (true) {
            if (atomicReferenceFieldUpdater.compareAndSet(this, tVar2, pVar)) {
                z16 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(this) != tVar2) {
                z16 = false;
                break;
            }
        }
        if (z16) {
            return pVar.c(this) == null ? 1 : 2;
        }
        return 0;
    }

    public String toString() {
        return new kotlin.jvm.internal.y(this) { // from class: kotlinx.coroutines.internal.s
            @Override // kotlin.jvm.internal.y, ki5.s
            public Object get() {
                return this.receiver.getClass().getSimpleName();
            }
        } + '@' + b1.a(this);
    }
}
