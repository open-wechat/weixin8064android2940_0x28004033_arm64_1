package j1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;

/* loaded from: classes12.dex */
public final class a4 extends g1 {

    /* renamed from: q, reason: collision with root package name */
    public static final l3 f275532q = new l3(null);

    /* renamed from: r, reason: collision with root package name */
    public static final kotlinx.coroutines.flow.i2 f275533r = kotlinx.coroutines.flow.h3.a(o1.b.f315885g);

    /* renamed from: a, reason: collision with root package name */
    public final h f275534a;

    /* renamed from: b, reason: collision with root package name */
    public final kotlinx.coroutines.b0 f275535b;

    /* renamed from: c, reason: collision with root package name */
    public final th5.l f275536c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f275537d;

    /* renamed from: e, reason: collision with root package name */
    public kotlinx.coroutines.q2 f275538e;

    /* renamed from: f, reason: collision with root package name */
    public Throwable f275539f;

    /* renamed from: g, reason: collision with root package name */
    public final List f275540g;

    /* renamed from: h, reason: collision with root package name */
    public final List f275541h;

    /* renamed from: i, reason: collision with root package name */
    public final List f275542i;

    /* renamed from: j, reason: collision with root package name */
    public final List f275543j;

    /* renamed from: k, reason: collision with root package name */
    public final List f275544k;

    /* renamed from: l, reason: collision with root package name */
    public final Map f275545l;

    /* renamed from: m, reason: collision with root package name */
    public final Map f275546m;

    /* renamed from: n, reason: collision with root package name */
    public kotlinx.coroutines.q f275547n;

    /* renamed from: o, reason: collision with root package name */
    public final kotlinx.coroutines.flow.i2 f275548o;

    /* renamed from: p, reason: collision with root package name */
    public final m3 f275549p;

    public a4(th5.l effectCoroutineContext) {
        kotlin.jvm.internal.o.g(effectCoroutineContext, "effectCoroutineContext");
        h hVar = new h(new o3(this));
        this.f275534a = hVar;
        int i16 = kotlinx.coroutines.q2.K0;
        kotlinx.coroutines.t2 t2Var = new kotlinx.coroutines.t2((kotlinx.coroutines.q2) effectCoroutineContext.get(kotlinx.coroutines.p2.f293217d));
        t2Var.N(new q3(this));
        this.f275535b = t2Var;
        this.f275536c = effectCoroutineContext.plus(hVar).plus(t2Var);
        this.f275537d = new Object();
        this.f275540g = new ArrayList();
        this.f275541h = new ArrayList();
        this.f275542i = new ArrayList();
        this.f275543j = new ArrayList();
        this.f275544k = new ArrayList();
        this.f275545l = new LinkedHashMap();
        this.f275546m = new LinkedHashMap();
        this.f275548o = kotlinx.coroutines.flow.h3.a(n3.Inactive);
        this.f275549p = new m3(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void n(a4 a4Var) {
        int i16;
        ph5.p0 p0Var;
        synchronized (a4Var.f275537d) {
            if (!a4Var.f275545l.isEmpty()) {
                List listR = ph5.d0.r(((LinkedHashMap) a4Var.f275545l).values());
                ((LinkedHashMap) a4Var.f275545l).clear();
                ArrayList arrayList = (ArrayList) listR;
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                int size = arrayList.size();
                for (int i17 = 0; i17 < size; i17++) {
                    s.e.a(arrayList.get(i17));
                    arrayList2.add(new oh5.l(null, ((LinkedHashMap) a4Var.f275546m).get(null)));
                }
                ((LinkedHashMap) a4Var.f275546m).clear();
                p0Var = arrayList2;
            } else {
                p0Var = ph5.p0.f327427d;
            }
        }
        int size2 = p0Var.size();
        for (i16 = 0; i16 < size2; i16++) {
            oh5.l lVar = (oh5.l) p0Var.get(i16);
            s.e.a(lVar.f319907d);
            if (((s2) lVar.f319908e) != null) {
                throw null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final j1.p1 o(j1.a4 r7, j1.p1 r8, k1.d r9) {
        /*
            r7.getClass()
            r0 = r8
            j1.j1 r0 = (j1.j1) r0
            j1.y0 r1 = r0.f275672w
            boolean r1 = r1.D
            r2 = 0
            if (r1 != 0) goto L99
            boolean r0 = r0.f275673x
            if (r0 == 0) goto L13
            goto L99
        L13:
            j1.t3 r0 = new j1.t3
            r0.<init>(r8)
            j1.z3 r1 = new j1.z3
            r1.<init>(r8, r9)
            t1.m r3 = t1.z.i()
            boolean r4 = r3 instanceof t1.e
            if (r4 == 0) goto L28
            t1.e r3 = (t1.e) r3
            goto L29
        L28:
            r3 = r2
        L29:
            if (r3 == 0) goto L8d
            t1.e r0 = r3.y(r0, r1)
            if (r0 == 0) goto L8d
            t1.m r1 = r0.i()     // Catch: java.lang.Throwable -> L88
            r3 = 0
            r4 = 1
            if (r9 == 0) goto L46
            int r5 = r9.f285528d     // Catch: java.lang.Throwable -> L44
            if (r5 <= 0) goto L3f
            r5 = r4
            goto L40
        L3f:
            r5 = r3
        L40:
            if (r5 != r4) goto L46
            r5 = r4
            goto L47
        L44:
            r8 = move-exception
            goto L84
        L46:
            r5 = r3
        L47:
            if (r5 == 0) goto L71
            j1.s3 r5 = new j1.s3     // Catch: java.lang.Throwable -> L44
            r5.<init>(r9, r8)     // Catch: java.lang.Throwable -> L44
            r9 = r8
            j1.j1 r9 = (j1.j1) r9     // Catch: java.lang.Throwable -> L44
            j1.y0 r9 = r9.f275672w     // Catch: java.lang.Throwable -> L44
            r9.getClass()     // Catch: java.lang.Throwable -> L44
            boolean r6 = r9.D     // Catch: java.lang.Throwable -> L44
            r6 = r6 ^ r4
            if (r6 == 0) goto L67
            r9.D = r4     // Catch: java.lang.Throwable -> L44
            r5.invoke()     // Catch: java.lang.Throwable -> L63
            r9.D = r3     // Catch: java.lang.Throwable -> L44
            goto L71
        L63:
            r8 = move-exception
            r9.D = r3     // Catch: java.lang.Throwable -> L44
            throw r8     // Catch: java.lang.Throwable -> L44
        L67:
            java.lang.String r8 = "Preparing a composition while composing is not supported"
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L44
            j1.e1.c(r8)     // Catch: java.lang.Throwable -> L44
            throw r2     // Catch: java.lang.Throwable -> L44
        L71:
            r9 = r8
            j1.j1 r9 = (j1.j1) r9     // Catch: java.lang.Throwable -> L44
            boolean r9 = r9.p()     // Catch: java.lang.Throwable -> L44
            r0.o(r1)     // Catch: java.lang.Throwable -> L88
            r7.q(r0)
            if (r9 == 0) goto L81
            goto L82
        L81:
            r8 = r2
        L82:
            r2 = r8
            goto L99
        L84:
            r0.o(r1)     // Catch: java.lang.Throwable -> L88
            throw r8     // Catch: java.lang.Throwable -> L88
        L88:
            r8 = move-exception
            r7.q(r0)
            throw r8
        L8d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "Cannot create a mutable snapshot of an read-only snapshot"
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L99:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: j1.a4.o(j1.a4, j1.p1, k1.d):j1.p1");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.util.Set[]] */
    public static final void p(a4 a4Var) {
        Object obj;
        Set set;
        boolean z16;
        if (!((ArrayList) a4Var.f275541h).isEmpty()) {
            ArrayList arrayList = (ArrayList) a4Var.f275541h;
            int size = arrayList.size();
            for (int i16 = 0; i16 < size; i16++) {
                Set values = (Set) arrayList.get(i16);
                ArrayList arrayList2 = (ArrayList) a4Var.f275540g;
                int size2 = arrayList2.size();
                for (int i17 = 0; i17 < size2; i17++) {
                    j1 j1Var = (j1) ((p1) arrayList2.get(i17));
                    j1Var.getClass();
                    kotlin.jvm.internal.o.g(values, "values");
                    do {
                        obj = j1Var.f275658f.get();
                        if (obj == null ? true : kotlin.jvm.internal.o.b(obj, k1.f275689a)) {
                            set = values;
                        } else if (obj instanceof Set) {
                            set = new Set[]{(Set) obj, values};
                        } else {
                            if (!(obj instanceof Object[])) {
                                throw new IllegalStateException(("corrupt pendingModifications: " + j1Var.f275658f).toString());
                            }
                            if (obj == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.collections.Set<kotlin.Any>>");
                            }
                            Set[] setArr = (Set[]) obj;
                            int length = setArr.length;
                            ?? CopyOf = Arrays.copyOf(setArr, length + 1);
                            CopyOf[length] = values;
                            set = CopyOf;
                        }
                        AtomicReference atomicReference = j1Var.f275658f;
                        while (true) {
                            if (!atomicReference.compareAndSet(obj, set)) {
                                if (atomicReference.get() != obj) {
                                    z16 = false;
                                    break;
                                }
                            } else {
                                z16 = true;
                                break;
                            }
                        }
                    } while (!z16);
                    if (obj == null) {
                        synchronized (j1Var.f275659g) {
                            j1Var.j();
                        }
                    }
                }
            }
            ((ArrayList) a4Var.f275541h).clear();
            if (a4Var.s() != null) {
                throw new IllegalStateException("called outside of runRecomposeAndApplyChanges".toString());
            }
        }
    }

    @Override // j1.g1
    public void a(p1 composition, di5.p content) {
        t1.e eVarY;
        kotlin.jvm.internal.o.g(composition, "composition");
        kotlin.jvm.internal.o.g(content, "content");
        boolean z16 = ((j1) composition).f275672w.D;
        t3 t3Var = new t3(composition);
        z3 z3Var = new z3(composition, null);
        t1.m mVarI = t1.z.i();
        t1.e eVar = mVarI instanceof t1.e ? (t1.e) mVarI : null;
        if (eVar == null || (eVarY = eVar.y(t3Var, z3Var)) == null) {
            throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot".toString());
        }
        try {
            t1.m mVarI2 = eVarY.i();
            try {
                j1 j1Var = (j1) composition;
                j1Var.h(content);
                if (!z16) {
                    t1.z.i().l();
                }
                synchronized (this.f275537d) {
                    if (((n3) ((kotlinx.coroutines.flow.g3) this.f275548o).getValue()).compareTo(n3.ShuttingDown) > 0 && !((ArrayList) this.f275540g).contains(composition)) {
                        ((ArrayList) this.f275540g).add(composition);
                    }
                }
                synchronized (this.f275537d) {
                    ArrayList arrayList = (ArrayList) this.f275544k;
                    if (arrayList.size() > 0) {
                        s.e.a(arrayList.get(0));
                        throw null;
                    }
                }
                synchronized (j1Var.f275659g) {
                    j1Var.f(j1Var.f275665p);
                    j1Var.j();
                }
                synchronized (j1Var.f275659g) {
                    if (!((ArrayList) j1Var.f275666q).isEmpty()) {
                        j1Var.f(j1Var.f275666q);
                    }
                }
                if (z16) {
                    return;
                }
                t1.z.i().l();
            } finally {
                eVarY.o(mVarI2);
            }
        } finally {
            q(eVarY);
        }
    }

    @Override // j1.g1
    public boolean c() {
        return false;
    }

    @Override // j1.g1
    public int e() {
        return 1000;
    }

    @Override // j1.g1
    public th5.l f() {
        return this.f275536c;
    }

    @Override // j1.g1
    public void g(p1 composition) {
        kotlinx.coroutines.q qVarS;
        kotlin.jvm.internal.o.g(composition, "composition");
        synchronized (this.f275537d) {
            if (((ArrayList) this.f275542i).contains(composition)) {
                qVarS = null;
            } else {
                this.f275542i.add(composition);
                qVarS = s();
            }
        }
        if (qVarS != null) {
            Result.Companion companion = Result.INSTANCE;
            qVarS.resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
        }
    }

    @Override // j1.g1
    public s2 h(t2 reference) {
        s2 s2Var;
        kotlin.jvm.internal.o.g(reference, "reference");
        synchronized (this.f275537d) {
            s2Var = (s2) this.f275546m.remove(reference);
        }
        return s2Var;
    }

    @Override // j1.g1
    public void i(Set table) {
        kotlin.jvm.internal.o.g(table, "table");
    }

    @Override // j1.g1
    public void m(p1 composition) {
        kotlin.jvm.internal.o.g(composition, "composition");
        synchronized (this.f275537d) {
            this.f275540g.remove(composition);
        }
    }

    public final void q(t1.e eVar) {
        try {
            if (eVar.t() instanceof t1.n) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.".toString());
            }
        } finally {
            eVar.c();
        }
    }

    public final void r() {
        synchronized (this.f275537d) {
            if (((n3) ((kotlinx.coroutines.flow.g3) this.f275548o).getValue()).compareTo(n3.Idle) >= 0) {
                ((kotlinx.coroutines.flow.g3) this.f275548o).i(n3.ShuttingDown);
            }
        }
        kotlinx.coroutines.o2.a(this.f275535b, null, 1, null);
    }

    public final kotlinx.coroutines.q s() {
        n3 n3Var;
        kotlinx.coroutines.flow.i2 i2Var = this.f275548o;
        int iCompareTo = ((n3) ((kotlinx.coroutines.flow.g3) i2Var).getValue()).compareTo(n3.ShuttingDown);
        List list = this.f275544k;
        List list2 = this.f275543j;
        List list3 = this.f275542i;
        List list4 = this.f275541h;
        if (iCompareTo <= 0) {
            this.f275540g.clear();
            list4.clear();
            list3.clear();
            list2.clear();
            list.clear();
            kotlinx.coroutines.q qVar = this.f275547n;
            if (qVar != null) {
                kotlinx.coroutines.p.a(qVar, null, 1, null);
            }
            this.f275547n = null;
            return null;
        }
        kotlinx.coroutines.q2 q2Var = this.f275538e;
        n3 n3Var2 = n3.PendingWork;
        h hVar = this.f275534a;
        if (q2Var == null) {
            list4.clear();
            list3.clear();
            n3Var = hVar.d() ? n3.InactivePendingWork : n3.Inactive;
        } else {
            n3Var = ((list3.isEmpty() ^ true) || (list4.isEmpty() ^ true) || (list2.isEmpty() ^ true) || (list.isEmpty() ^ true) || hVar.d()) ? n3Var2 : n3.Idle;
        }
        ((kotlinx.coroutines.flow.g3) i2Var).i(n3Var);
        if (n3Var != n3Var2) {
            return null;
        }
        kotlinx.coroutines.q qVar2 = this.f275547n;
        this.f275547n = null;
        return qVar2;
    }

    public final boolean t() {
        boolean z16;
        synchronized (this.f275537d) {
            z16 = true;
            if (!(!this.f275541h.isEmpty()) && !(!this.f275542i.isEmpty())) {
                if (!this.f275534a.d()) {
                    z16 = false;
                }
            }
        }
        return z16;
    }
}
