package j1;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class j1 implements p1 {

    /* renamed from: d */
    public final g1 f275656d;

    /* renamed from: e */
    public final e f275657e;

    /* renamed from: f */
    public final AtomicReference f275658f;

    /* renamed from: g */
    public final Object f275659g;

    /* renamed from: h */
    public final HashSet f275660h;

    /* renamed from: i */
    public final j4 f275661i;

    /* renamed from: m */
    public final k1.e f275662m;

    /* renamed from: n */
    public final HashSet f275663n;

    /* renamed from: o */
    public final k1.e f275664o;

    /* renamed from: p */
    public final List f275665p;

    /* renamed from: q */
    public final List f275666q;

    /* renamed from: r */
    public final k1.e f275667r;

    /* renamed from: s */
    public k1.b f275668s;

    /* renamed from: t */
    public boolean f275669t;

    /* renamed from: u */
    public j1 f275670u;

    /* renamed from: v */
    public int f275671v;

    /* renamed from: w */
    public final y0 f275672w;

    /* renamed from: x */
    public boolean f275673x;

    public j1(g1 parent, e applier, th5.l lVar, int i16, kotlin.jvm.internal.i iVar) {
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(applier, "applier");
        this.f275656d = parent;
        this.f275657e = applier;
        this.f275658f = new AtomicReference(null);
        this.f275659g = new Object();
        HashSet hashSet = new HashSet();
        this.f275660h = hashSet;
        j4 j4Var = new j4();
        this.f275661i = j4Var;
        this.f275662m = new k1.e();
        this.f275663n = new HashSet();
        this.f275664o = new k1.e();
        ArrayList arrayList = new ArrayList();
        this.f275665p = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f275666q = arrayList2;
        this.f275667r = new k1.e();
        this.f275668s = new k1.b(0, 1, null);
        y0 y0Var = new y0(applier, parent, j4Var, hashSet, arrayList, arrayList2, this);
        parent.j(y0Var);
        this.f275672w = y0Var;
        boolean z16 = parent instanceof a4;
        int i17 = k.f275687a;
    }

    public static final void e(j1 j1Var, boolean z16, kotlin.jvm.internal.h0 h0Var, Object obj) {
        i2 i2VarL;
        k1.e eVar = j1Var.f275662m;
        int iB = eVar.b(obj);
        if (iB < 0) {
            return;
        }
        k1.d dVarD = eVar.d(iB);
        int i16 = 0;
        while (true) {
            if (!(i16 < dVarD.f285528d)) {
                return;
            }
            int i17 = i16 + 1;
            Object obj2 = dVarD.f285529e[i16];
            if (obj2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet");
            }
            k3 k3Var = (k3) obj2;
            if (!j1Var.f275667r.c(obj, k3Var)) {
                j1 j1Var2 = k3Var.f275694a;
                i2 i2Var = i2.IGNORED;
                if (j1Var2 == null || (i2VarL = j1Var2.l(k3Var, obj)) == null) {
                    i2VarL = i2Var;
                }
                if (i2VarL != i2Var) {
                    if (!(k3Var.f275700g != null) || z16) {
                        HashSet hashSet = (HashSet) h0Var.f292782d;
                        if (hashSet == null) {
                            hashSet = new HashSet();
                            h0Var.f292782d = hashSet;
                        }
                        hashSet.add(k3Var);
                    } else {
                        j1Var.f275663n.add(k3Var);
                    }
                }
            }
            i16 = i17;
        }
    }

    @Override // j1.f1
    public boolean a() {
        return this.f275673x;
    }

    @Override // j1.f1
    public void b(di5.p content) {
        kotlin.jvm.internal.o.g(content, "content");
        if (!(!this.f275673x)) {
            throw new IllegalStateException("The composition is disposed".toString());
        }
        this.f275656d.a(this, content);
    }

    @Override // j1.f1
    public boolean c() {
        boolean z16;
        synchronized (this.f275659g) {
            z16 = this.f275668s.f285525c > 0;
        }
        return z16;
    }

    /* JADX WARN: Code restructure failed: missing block: B:231:0x000d, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:171:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x00a1 A[PHI: r8
  0x00a1: PHI (r8v6 boolean) = (r8v5 boolean), (r8v12 boolean) binds: [B:161:0x0089, B:169:0x009c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(java.util.Set r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j1.j1.d(java.util.Set, boolean):void");
    }

    @Override // j1.f1
    public void dispose() {
        synchronized (this.f275659g) {
            if (!this.f275673x) {
                this.f275673x = true;
                int i16 = k.f275687a;
                boolean z16 = this.f275661i.f275680e > 0;
                if (z16 || (true ^ this.f275660h.isEmpty())) {
                    i1 i1Var = new i1(this.f275660h);
                    if (z16) {
                        n4 n4VarH = this.f275661i.h();
                        try {
                            e1.e(n4VarH, i1Var);
                            n4VarH.e();
                            this.f275657e.clear();
                            i1Var.b();
                        } catch (Throwable th6) {
                            n4VarH.e();
                            throw th6;
                        }
                    }
                    i1Var.a();
                }
                y0 y0Var = this.f275672w;
                y0Var.f275859c.l(y0Var);
                y0Var.C.f275578a.clear();
                ((ArrayList) y0Var.f275875s).clear();
                y0Var.f275862f.clear();
                y0Var.f275878v.clear();
                y0Var.f275858b.clear();
            }
        }
        this.f275656d.m(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(java.util.List r18) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j1.j1.f(java.util.List):void");
    }

    public void g() {
        synchronized (this.f275659g) {
            this.f275672w.f275878v.clear();
            if (!this.f275660h.isEmpty()) {
                HashSet abandoning = this.f275660h;
                kotlin.jvm.internal.o.g(abandoning, "abandoning");
                new ArrayList();
                new ArrayList();
                new ArrayList();
                if (!abandoning.isEmpty()) {
                    Iterator it = abandoning.iterator();
                    while (it.hasNext()) {
                        d4 d4Var = (d4) it.next();
                        it.remove();
                        d4Var.c();
                    }
                }
            }
        }
    }

    public void h(di5.p content) {
        kotlin.jvm.internal.o.g(content, "content");
        try {
            synchronized (this.f275659g) {
                i();
                y0 y0Var = this.f275672w;
                k1.b invalidationsRequested = this.f275668s;
                this.f275668s = new k1.b(0, 1, null);
                y0Var.getClass();
                kotlin.jvm.internal.o.g(invalidationsRequested, "invalidationsRequested");
                if (!y0Var.f275862f.isEmpty()) {
                    e1.c("Expected applyChanges() to have been called".toString());
                    throw null;
                }
                y0Var.l(invalidationsRequested, content);
            }
        } catch (Throwable th6) {
            if (!this.f275660h.isEmpty()) {
                HashSet abandoning = this.f275660h;
                kotlin.jvm.internal.o.g(abandoning, "abandoning");
                new ArrayList();
                new ArrayList();
                new ArrayList();
                if (true ^ abandoning.isEmpty()) {
                    Iterator it = abandoning.iterator();
                    while (it.hasNext()) {
                        d4 d4Var = (d4) it.next();
                        it.remove();
                        d4Var.c();
                    }
                }
            }
            throw th6;
        }
    }

    public final void i() {
        AtomicReference atomicReference = this.f275658f;
        Object obj = k1.f275689a;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (kotlin.jvm.internal.o.b(andSet, obj)) {
                throw new IllegalStateException("pending composition has not been applied".toString());
            }
            if (andSet instanceof Set) {
                d((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                throw new IllegalStateException(("corrupt pendingModifications drain: " + atomicReference).toString());
            }
            for (Set set : (Set[]) andSet) {
                d(set, true);
            }
        }
    }

    public final void j() {
        AtomicReference atomicReference = this.f275658f;
        Object andSet = atomicReference.getAndSet(null);
        if (kotlin.jvm.internal.o.b(andSet, k1.f275689a)) {
            return;
        }
        if (andSet instanceof Set) {
            d((Set) andSet, false);
            return;
        }
        if (!(andSet instanceof Object[])) {
            if (andSet == null) {
                throw new IllegalStateException("calling recordModificationsOf and applyChanges concurrently is not supported".toString());
            }
            throw new IllegalStateException(("corrupt pendingModifications drain: " + atomicReference).toString());
        }
        for (Set set : (Set[]) andSet) {
            d(set, false);
        }
    }

    public void k(List references) {
        kotlin.jvm.internal.o.g(references, "references");
        if (references.size() > 0) {
            s.e.a(((oh5.l) references.get(0)).f319907d);
            throw null;
        }
        Object obj = e1.f275590a;
        try {
            this.f275672w.w(references);
        } catch (Throwable th6) {
            HashSet abandoning = this.f275660h;
            if (!abandoning.isEmpty()) {
                kotlin.jvm.internal.o.g(abandoning, "abandoning");
                new ArrayList();
                new ArrayList();
                new ArrayList();
                if (!abandoning.isEmpty()) {
                    Iterator it = abandoning.iterator();
                    while (it.hasNext()) {
                        d4 d4Var = (d4) it.next();
                        it.remove();
                        d4Var.c();
                    }
                }
            }
            throw th6;
        }
    }

    public final i2 l(k3 scope, Object obj) {
        kotlin.jvm.internal.o.g(scope, "scope");
        int i16 = scope.f275695b;
        if ((i16 & 2) != 0) {
            scope.f275695b = i16 | 4;
        }
        d dVar = scope.f275696c;
        i2 i2Var = i2.IGNORED;
        if (dVar != null && this.f275661i.j(dVar) && dVar.a() && dVar.a()) {
            return !(scope.f275697d != null) ? i2Var : n(scope, dVar, obj);
        }
        return i2Var;
    }

    public void m() {
        j1 j1Var;
        synchronized (this.f275659g) {
            for (Object obj : this.f275661i.f275681f) {
                k3 k3Var = obj instanceof k3 ? (k3) obj : null;
                if (k3Var != null && (j1Var = k3Var.f275694a) != null) {
                    j1Var.l(k3Var, null);
                }
            }
        }
    }

    public final i2 n(k3 key, d dVar, Object obj) {
        synchronized (this.f275659g) {
            j1 j1Var = this.f275670u;
            if (j1Var == null || !this.f275661i.e(this.f275671v, dVar)) {
                j1Var = null;
            }
            if (j1Var == null) {
                y0 y0Var = this.f275672w;
                if (y0Var.D && y0Var.Z(key, obj)) {
                    return i2.IMMINENT;
                }
                if (obj == null) {
                    this.f275668s.b(key, null);
                } else {
                    k1.b bVar = this.f275668s;
                    bVar.getClass();
                    kotlin.jvm.internal.o.g(key, "key");
                    if (bVar.a(key) >= 0) {
                        int iA = bVar.a(key);
                        k1.d dVar2 = (k1.d) (iA >= 0 ? bVar.f285524b[iA] : null);
                        if (dVar2 != null) {
                            dVar2.add(obj);
                        }
                    } else {
                        k1.d dVar3 = new k1.d();
                        dVar3.add(obj);
                        bVar.b(key, dVar3);
                    }
                }
            }
            if (j1Var != null) {
                return j1Var.n(key, dVar, obj);
            }
            this.f275656d.g(this);
            return this.f275672w.D ? i2.DEFERRED : i2.SCHEDULED;
        }
    }

    public final void o(Object obj) {
        i2 i2VarL;
        k1.e eVar = this.f275662m;
        int iB = eVar.b(obj);
        if (iB < 0) {
            return;
        }
        k1.d dVarD = eVar.d(iB);
        int i16 = 0;
        while (true) {
            if (!(i16 < dVarD.f285528d)) {
                return;
            }
            int i17 = i16 + 1;
            Object obj2 = dVarD.f285529e[i16];
            if (obj2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet");
            }
            k3 k3Var = (k3) obj2;
            j1 j1Var = k3Var.f275694a;
            if (j1Var == null || (i2VarL = j1Var.l(k3Var, obj)) == null) {
                i2VarL = i2.IGNORED;
            }
            if (i2VarL == i2.IMMINENT) {
                this.f275667r.a(obj, k3Var);
            }
            i16 = i17;
        }
    }

    public boolean p() {
        boolean zD;
        synchronized (this.f275659g) {
            i();
            try {
                y0 y0Var = this.f275672w;
                k1.b bVar = this.f275668s;
                this.f275668s = new k1.b(0, 1, null);
                zD = y0Var.D(bVar);
                if (!zD) {
                    j();
                }
            } catch (Throwable th6) {
                if (!this.f275660h.isEmpty()) {
                    HashSet abandoning = this.f275660h;
                    kotlin.jvm.internal.o.g(abandoning, "abandoning");
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (true ^ abandoning.isEmpty()) {
                        Iterator it = abandoning.iterator();
                        while (it.hasNext()) {
                            d4 d4Var = (d4) it.next();
                            it.remove();
                            d4Var.c();
                        }
                    }
                }
                throw th6;
            }
        }
        return zD;
    }

    /* JADX WARN: Code restructure failed: missing block: B:150:0x00d0, code lost:
    
        r8 = -(r12 + 1);
     */
    /* JADX WARN: Removed duplicated region for block: B:155:0x00dd A[PHI: r9
  0x00dd: PHI (r9v1 int) = (r9v0 int), (r9v8 int) binds: [B:121:0x007e, B:153:0x00d6] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j1.j1.q(java.lang.Object):void");
    }

    public void r(Object value) {
        kotlin.jvm.internal.o.g(value, "value");
        synchronized (this.f275659g) {
            o(value);
            k1.e eVar = this.f275664o;
            int iB = eVar.b(value);
            if (iB >= 0) {
                Iterator<E> it = eVar.d(iB).iterator();
                while (it.hasNext()) {
                    o((x1) it.next());
                }
            }
        }
    }
}
