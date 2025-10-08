package gj5;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kk5.z2;
import ph5.q1;
import ti5.l2;
import ti5.p1;
import ti5.r1;
import ti5.v1;
import wi5.s1;
import wi5.t1;

/* loaded from: classes14.dex */
public final class e0 extends f1 {

    /* renamed from: n */
    public final ti5.g f247593n;

    /* renamed from: o */
    public final jj5.g f247594o;

    /* renamed from: p */
    public final boolean f247595p;

    /* renamed from: q */
    public final jk5.x f247596q;

    /* renamed from: r */
    public final jk5.x f247597r;

    /* renamed from: s */
    public final jk5.x f247598s;

    /* renamed from: t */
    public final jk5.x f247599t;

    /* renamed from: u */
    public final jk5.w f247600u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(fj5.l c16, ti5.g ownerDescriptor, jj5.g jClass, boolean z16, e0 e0Var) {
        super(c16, e0Var);
        kotlin.jvm.internal.o.g(c16, "c");
        kotlin.jvm.internal.o.g(ownerDescriptor, "ownerDescriptor");
        kotlin.jvm.internal.o.g(jClass, "jClass");
        this.f247593n = ownerDescriptor;
        this.f247594o = jClass;
        this.f247595p = z16;
        fj5.d dVar = c16.f229900a;
        this.f247596q = ((jk5.u) dVar.f229866a).b(new x(this, c16));
        this.f247597r = ((jk5.u) dVar.f229866a).b(new b0(this));
        this.f247598s = ((jk5.u) dVar.f229866a).b(new z(c16, this));
        this.f247599t = ((jk5.u) dVar.f229866a).b(new y(this));
        this.f247600u = ((jk5.u) dVar.f229866a).d(new d0(this, c16));
    }

    public static final Collection v(e0 e0Var, sj5.g gVar) {
        Collection collectionE = ((d) ((jk5.o) e0Var.f247608e).invoke()).e(gVar);
        ArrayList arrayList = new ArrayList(ph5.d0.q(collectionE, 10));
        Iterator it = collectionE.iterator();
        while (it.hasNext()) {
            arrayList.add(e0Var.t((jj5.q) it.next()));
        }
        return arrayList;
    }

    public static final Collection w(e0 e0Var, sj5.g gVar) {
        Set setK = e0Var.K(gVar);
        ArrayList arrayList = new ArrayList();
        for (Object obj : setK) {
            v1 v1Var = (v1) obj;
            kotlin.jvm.internal.o.g(v1Var, "<this>");
            boolean z16 = true;
            if (!(cj5.a1.b(v1Var) != null) && cj5.j.a(v1Var) == null) {
                z16 = false;
            }
            if (!z16) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A(Set set, Collection collection, Set set2, di5.l lVar) {
        v1 v1VarJ;
        wi5.h1 h1VarJ;
        wi5.g1 g1Var;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ti5.o1 o1Var = (ti5.o1) it.next();
            ej5.d dVar = null;
            if (E(o1Var, lVar)) {
                v1 v1VarI = I(o1Var, lVar);
                kotlin.jvm.internal.o.d(v1VarI);
                if (o1Var.x()) {
                    v1VarJ = J(o1Var, lVar);
                    kotlin.jvm.internal.o.d(v1VarJ);
                } else {
                    v1VarJ = null;
                }
                if (v1VarJ != null) {
                    ((wi5.j0) v1VarJ).f();
                    ((wi5.j0) v1VarI).f();
                }
                ej5.d dVar2 = new ej5.d(this.f247593n, v1VarI, v1VarJ, o1Var);
                kk5.o0 o0Var = ((wi5.j0) v1VarI).f392355m;
                kotlin.jvm.internal.o.d(o0Var);
                ph5.p0 p0Var = ph5.p0.f327427d;
                dVar2.A0(o0Var, p0Var, p(), null, p0Var);
                wi5.g1 g1VarI = wj5.h.i(dVar2, ((ui5.b) v1VarI).getAnnotations(), false, false, false, ((wi5.w) v1VarI).getSource());
                g1VarI.f392284r = v1VarI;
                g1VarI.w0(dVar2.getType());
                if (v1VarJ != null) {
                    wi5.j0 j0Var = (wi5.j0) v1VarJ;
                    List listV = j0Var.V();
                    kotlin.jvm.internal.o.f(listV, "getValueParameters(...)");
                    ui5.a aVar = (l2) ph5.n0.X(listV);
                    if (aVar == null) {
                        throw new AssertionError("No parameter found for " + v1VarJ);
                    }
                    h1VarJ = wj5.h.j(dVar2, ((ui5.b) v1VarJ).getAnnotations(), ((ui5.b) aVar).getAnnotations(), false, false, false, j0Var.getVisibility(), ((wi5.w) v1VarJ).getSource());
                    h1VarJ.f392284r = v1VarJ;
                    g1Var = g1VarI;
                } else {
                    h1VarJ = null;
                    g1Var = g1VarI;
                }
                dVar2.y0(g1Var, h1VarJ, null, null);
                dVar = dVar2;
            }
            if (dVar != null) {
                collection.add(dVar);
                if (set2 != null) {
                    set2.add(o1Var);
                    return;
                }
                return;
            }
        }
    }

    public final Collection B() {
        boolean z16 = this.f247595p;
        ti5.g classDescriptor = this.f247593n;
        if (z16) {
            Collection collectionA = classDescriptor.g().a();
            kotlin.jvm.internal.o.f(collectionA, "getSupertypes(...)");
            return collectionA;
        }
        ((lk5.k) ((lk5.v) this.f247605b.f229900a.f229886u).f298640c).getClass();
        kotlin.jvm.internal.o.g(classDescriptor, "classDescriptor");
        Collection collectionA2 = classDescriptor.g().a();
        kotlin.jvm.internal.o.f(collectionA2, "getSupertypes(...)");
        return collectionA2;
    }

    public final v1 C(v1 v1Var, ti5.b bVar, Collection collection) {
        Collection collection2 = collection;
        boolean z16 = true;
        if (!(collection2 instanceof Collection) || !collection2.isEmpty()) {
            Iterator it = collection2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ti5.b bVar2 = (v1) it.next();
                if (!kotlin.jvm.internal.o.b(v1Var, bVar2) && ((wi5.j0) bVar2).I == null && F(bVar2, bVar)) {
                    z16 = false;
                    break;
                }
            }
        }
        if (z16) {
            return v1Var;
        }
        ti5.n0 n0VarBuild = v1Var.M().a().build();
        kotlin.jvm.internal.o.d(n0VarBuild);
        return (v1) n0VarBuild;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final ti5.v1 D(ti5.v1 r6) {
        /*
            r5 = this;
            r0 = r6
            wi5.j0 r0 = (wi5.j0) r0
            java.util.List r0 = r0.V()
            java.lang.String r1 = "getValueParameters(...)"
            kotlin.jvm.internal.o.f(r0, r1)
            java.lang.Object r0 = ph5.n0.i0(r0)
            ti5.l2 r0 = (ti5.l2) r0
            r2 = 0
            if (r0 == 0) goto L85
            r3 = r0
            wi5.t1 r3 = (wi5.t1) r3
            kk5.o0 r3 = r3.getType()
            kk5.c2 r3 = r3.w0()
            ti5.j r3 = r3.i()
            if (r3 == 0) goto L39
            sj5.e r3 = ak5.f.h(r3)
            boolean r4 = r3.e()
            if (r4 == 0) goto L31
            goto L32
        L31:
            r3 = r2
        L32:
            if (r3 == 0) goto L39
            sj5.c r3 = r3.h()
            goto L3a
        L39:
            r3 = r2
        L3a:
            sj5.c r4 = qi5.x.f337562g
            boolean r3 = kotlin.jvm.internal.o.b(r3, r4)
            if (r3 == 0) goto L43
            goto L44
        L43:
            r0 = r2
        L44:
            if (r0 != 0) goto L47
            goto L85
        L47:
            ti5.m0 r2 = r6.M()
            wi5.j0 r6 = (wi5.j0) r6
            java.util.List r6 = r6.V()
            kotlin.jvm.internal.o.f(r6, r1)
            r1 = 1
            java.util.List r6 = ph5.n0.Q(r6, r1)
            ti5.m0 r6 = r2.h(r6)
            wi5.t1 r0 = (wi5.t1) r0
            kk5.o0 r0 = r0.getType()
            java.util.List r0 = r0.u0()
            r2 = 0
            java.lang.Object r0 = r0.get(r2)
            kk5.l2 r0 = (kk5.l2) r0
            kk5.o0 r0 = r0.getType()
            ti5.m0 r6 = r6.i(r0)
            ti5.n0 r6 = r6.build()
            ti5.v1 r6 = (ti5.v1) r6
            r0 = r6
            wi5.j1 r0 = (wi5.j1) r0
            if (r0 != 0) goto L82
            goto L84
        L82:
            r0.B = r1
        L84:
            return r6
        L85:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: gj5.e0.D(ti5.v1):ti5.v1");
    }

    public final boolean E(ti5.o1 o1Var, di5.l lVar) {
        if (e.a(o1Var)) {
            return false;
        }
        ti5.q qVarI = I(o1Var, lVar);
        ti5.q qVarJ = J(o1Var, lVar);
        if (qVarI == null) {
            return false;
        }
        if (o1Var.x()) {
            return qVarJ != null && ((wi5.j0) qVarJ).f() == ((wi5.j0) qVarI).f();
        }
        return true;
    }

    public final boolean F(ti5.b bVar, ti5.b bVar2) {
        wj5.v vVarC = wj5.x.f392541d.n(bVar2, bVar, true).c();
        kotlin.jvm.internal.o.f(vVarC, "getResult(...)");
        return vVarC == wj5.v.OVERRIDABLE && !cj5.f0.f24273a.a(bVar2, bVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean G(v1 v1Var, ti5.n0 n0Var) {
        int i16 = cj5.g.f24280m;
        kotlin.jvm.internal.o.g(v1Var, "<this>");
        if (kotlin.jvm.internal.o.b(((wi5.v) v1Var).getName().h(), "removeAt") && kotlin.jvm.internal.o.b(lj5.w0.b(v1Var), cj5.g1.f24288h.f24249e)) {
            n0Var = n0Var.a();
        }
        kotlin.jvm.internal.o.d(n0Var);
        return F(n0Var, v1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final v1 H(ti5.o1 o1Var, String str, di5.l lVar) {
        v1 v1Var;
        boolean zB;
        Iterator it = ((Iterable) lVar.invoke(sj5.g.k(str))).iterator();
        do {
            v1Var = null;
            if (!it.hasNext()) {
                break;
            }
            v1 v1Var2 = (v1) it.next();
            if (((wi5.j0) v1Var2).V().size() == 0) {
                lk5.g gVar = lk5.g.f298616a;
                kk5.o0 o0Var = ((wi5.j0) v1Var2).f392355m;
                if (o0Var == null) {
                    zB = false;
                } else {
                    zB = ((lk5.v) gVar).b(o0Var, o1Var.getType());
                }
                if (zB) {
                    v1Var = v1Var2;
                }
            }
        } while (v1Var == null);
        return v1Var;
    }

    public final v1 I(ti5.o1 o1Var, di5.l lVar) {
        p1 p1VarC = o1Var.c();
        String strH = null;
        p1 p1Var = p1VarC != null ? (p1) cj5.a1.b(p1VarC) : null;
        if (p1Var != null) {
            qi5.o.A(p1Var);
            ti5.d dVarB = ak5.f.b(ak5.f.l(p1Var), false, cj5.m.f24314d, 1, null);
            if (dVarB != null) {
                Map map = cj5.k.f24305a;
                sj5.g gVar = (sj5.g) cj5.k.f24305a.get(ak5.f.g(dVarB));
                if (gVar != null) {
                    strH = gVar.h();
                }
            }
        }
        if (strH != null && !cj5.a1.d(this.f247593n, p1Var)) {
            return H(o1Var, strH, lVar);
        }
        String strH2 = o1Var.getName().h();
        kotlin.jvm.internal.o.f(strH2, "asString(...)");
        return H(o1Var, cj5.o0.a(strH2), lVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final v1 J(ti5.o1 o1Var, di5.l lVar) {
        v1 v1Var;
        kk5.o0 o0Var;
        String strH = o1Var.getName().h();
        kotlin.jvm.internal.o.f(strH, "asString(...)");
        Iterator it = ((Iterable) lVar.invoke(sj5.g.k(cj5.o0.b(strH)))).iterator();
        do {
            v1Var = null;
            if (!it.hasNext()) {
                break;
            }
            v1 v1Var2 = (v1) it.next();
            wi5.j0 j0Var = (wi5.j0) v1Var2;
            if (j0Var.V().size() == 1 && (o0Var = j0Var.f392355m) != null) {
                sj5.g gVar = qi5.o.f337498e;
                if (qi5.o.E(o0Var, qi5.w.f337534e)) {
                    lk5.g gVar2 = lk5.g.f298616a;
                    List listV = j0Var.V();
                    kotlin.jvm.internal.o.f(listV, "getValueParameters(...)");
                    if (((lk5.v) gVar2).a(((t1) ((l2) ph5.n0.x0(listV))).getType(), o1Var.getType())) {
                        v1Var = v1Var2;
                    }
                }
            }
        } while (v1Var == null);
        return v1Var;
    }

    public final Set K(sj5.g gVar) {
        Collection collectionB = B();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = collectionB.iterator();
        while (it.hasNext()) {
            ph5.h0.u(linkedHashSet, ((kk5.o0) it.next()).U().d(gVar, bj5.d.f16555h));
        }
        return linkedHashSet;
    }

    public final Set L(sj5.g gVar) {
        Collection collectionB = B();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionB.iterator();
        while (it.hasNext()) {
            Collection collectionE = ((kk5.o0) it.next()).U().e(gVar, bj5.d.f16555h);
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(collectionE, 10));
            Iterator it5 = collectionE.iterator();
            while (it5.hasNext()) {
                arrayList2.add((ti5.o1) it5.next());
            }
            ph5.h0.u(arrayList, arrayList2);
        }
        return ph5.n0.V0(arrayList);
    }

    public final boolean M(v1 v1Var, ti5.n0 n0Var) {
        String strA = lj5.w0.a(v1Var, false, false, 2, null);
        ti5.n0 n0VarA = n0Var.a();
        kotlin.jvm.internal.o.f(n0VarA, "getOriginal(...)");
        return kotlin.jvm.internal.o.b(strA, lj5.w0.a(n0VarA, false, false, 2, null)) && !F(v1Var, n0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:190:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x00e2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:270:? A[LOOP:0: B:175:0x008f->B:270:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x00dd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:275:? A[LOOP:1: B:181:0x00aa->B:275:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean N(ti5.v1 r15) {
        /*
            Method dump skipped, instructions count: 521
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gj5.e0.N(ti5.v1):boolean");
    }

    public void O(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        kotlin.jvm.internal.o.g(this.f247605b.f229900a.f229879n, "<this>");
        ti5.g scopeOwner = this.f247593n;
        kotlin.jvm.internal.o.g(scopeOwner, "scopeOwner");
    }

    @Override // dk5.t, dk5.w
    public ti5.j a(sj5.g name, bj5.a location) {
        jk5.w wVar;
        ti5.g gVar;
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        O(name, location);
        e0 e0Var = (e0) this.f247606c;
        return (e0Var == null || (wVar = e0Var.f247600u) == null || (gVar = (ti5.g) ((jk5.q) wVar).invoke(name)) == null) ? (ti5.j) ((jk5.q) this.f247600u).invoke(name) : gVar;
    }

    @Override // gj5.f1, dk5.t, dk5.s
    public Collection d(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        O(name, location);
        return super.d(name, location);
    }

    @Override // gj5.f1, dk5.t, dk5.s
    public Collection e(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        O(name, location);
        return super.e(name, location);
    }

    @Override // gj5.f1
    public Set h(dk5.i kindFilter, di5.l lVar) {
        kotlin.jvm.internal.o.g(kindFilter, "kindFilter");
        return q1.g((Set) ((jk5.o) this.f247597r).invoke(), ((Map) ((jk5.o) this.f247599t).invoke()).keySet());
    }

    @Override // gj5.f1
    public Set i(dk5.i kindFilter, di5.l lVar) {
        kotlin.jvm.internal.o.g(kindFilter, "kindFilter");
        ti5.g gVar = this.f247593n;
        Collection collectionA = gVar.g().a();
        kotlin.jvm.internal.o.f(collectionA, "getSupertypes(...)");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = collectionA.iterator();
        while (it.hasNext()) {
            ph5.h0.u(linkedHashSet, ((kk5.o0) it.next()).U().b());
        }
        jk5.o oVar = (jk5.o) this.f247608e;
        linkedHashSet.addAll(((d) oVar.invoke()).a());
        linkedHashSet.addAll(((d) oVar.invoke()).b());
        linkedHashSet.addAll(h(kindFilter, lVar));
        fj5.l lVar2 = this.f247605b;
        linkedHashSet.addAll(((bk5.a) lVar2.f229900a.f229889x).e(lVar2, gVar));
        return linkedHashSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x005e  */
    @Override // gj5.f1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(java.util.Collection r23, sj5.g r24) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            r22 = this;
            r0 = r22
            r1 = r23
            r2 = r24
            java.lang.String r3 = "result"
            kotlin.jvm.internal.o.g(r1, r3)
            java.lang.String r3 = "name"
            kotlin.jvm.internal.o.g(r2, r3)
            jj5.g r3 = r0.f247594o
            zi5.x r3 = (zi5.x) r3
            boolean r3 = r3.j()
            ti5.g r4 = r0.f247593n
            fj5.l r5 = r0.f247605b
            if (r3 == 0) goto Lc2
            jk5.x r3 = r0.f247608e
            jk5.o r3 = (jk5.o) r3
            java.lang.Object r6 = r3.invoke()
            gj5.d r6 = (gj5.d) r6
            jj5.t r6 = r6.c(r2)
            if (r6 == 0) goto Lc2
            r6 = r1
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            r7 = r6
            java.util.Collection r7 = (java.util.Collection) r7
            boolean r7 = r7.isEmpty()
            r8 = 0
            r9 = 1
            if (r7 == 0) goto L3d
            goto L5b
        L3d:
            java.util.Iterator r6 = r6.iterator()
        L41:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L5b
            java.lang.Object r7 = r6.next()
            ti5.v1 r7 = (ti5.v1) r7
            wi5.j0 r7 = (wi5.j0) r7
            java.util.List r7 = r7.V()
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L41
            r6 = r8
            goto L5c
        L5b:
            r6 = r9
        L5c:
            if (r6 == 0) goto Lc2
            java.lang.Object r3 = r3.invoke()
            gj5.d r3 = (gj5.d) r3
            jj5.t r3 = r3.c(r2)
            kotlin.jvm.internal.o.d(r3)
            ui5.k r6 = fj5.i.a(r5, r3)
            r7 = r3
            zi5.f0 r7 = (zi5.f0) r7
            sj5.g r7 = r7.d()
            fj5.d r10 = r5.f229900a
            ij5.b r11 = r10.f229875j
            yi5.m r11 = (yi5.m) r11
            ij5.a r11 = r11.a(r3)
            ej5.h r6 = ej5.h.I0(r4, r6, r7, r11, r9)
            kk5.x2 r11 = kk5.x2.f291227e
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 6
            r16 = 0
            hj5.a r7 = hj5.b.a(r11, r12, r13, r14, r15, r16)
            zi5.j0 r3 = (zi5.j0) r3
            jj5.u r3 = r3.g()
            hj5.e r11 = r5.f229904e
            kk5.o0 r18 = r11.e(r3, r7)
            r13 = 0
            ti5.r1 r14 = r22.p()
            ph5.p0 r17 = ph5.p0.f327427d
            ti5.s0 r3 = ti5.t0.f364908d
            ti5.t0 r19 = r3.a(r8, r8, r9)
            ti5.g0 r20 = ti5.f0.f364869e
            r21 = 0
            r12 = r6
            r15 = r17
            r16 = r17
            r12.H0(r13, r14, r15, r16, r17, r18, r19, r20, r21)
            r6.J0(r8, r8)
            dj5.n r3 = r10.f229872g
            dj5.m r3 = (dj5.m) r3
            r3.getClass()
            r1.add(r6)
        Lc2:
            fj5.d r3 = r5.f229900a
            bk5.g r3 = r3.f229889x
            bk5.a r3 = (bk5.a) r3
            r3.b(r5, r4, r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: gj5.e0.j(java.util.Collection, sj5.g):void");
    }

    @Override // gj5.f1
    public d k() {
        return new b(this.f247594o, s.f247692d);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0046  */
    @Override // gj5.f1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m(java.util.Collection r11, sj5.g r12) {
        /*
            r10 = this;
            java.lang.String r0 = "result"
            kotlin.jvm.internal.o.g(r11, r0)
            java.lang.String r0 = "name"
            kotlin.jvm.internal.o.g(r12, r0)
            java.util.Set r6 = r10.K(r12)
            cj5.c1 r0 = cj5.g1.f24281a
            java.util.List r0 = cj5.g1.f24291k
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.contains(r12)
            r7 = 1
            if (r0 != 0) goto L6a
            cj5.j r0 = cj5.j.f24303m
            boolean r0 = r0.b(r12)
            if (r0 != 0) goto L6a
            boolean r0 = r6.isEmpty()
            r1 = 0
            if (r0 == 0) goto L2b
            goto L43
        L2b:
            java.util.Iterator r0 = r6.iterator()
        L2f:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L43
            java.lang.Object r2 = r0.next()
            ti5.n0 r2 = (ti5.n0) r2
            boolean r2 = r2.isSuspend()
            if (r2 == 0) goto L2f
            r0 = r1
            goto L44
        L43:
            r0 = r7
        L44:
            if (r0 == 0) goto L6a
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r2 = r6.iterator()
        L4f:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L66
            java.lang.Object r3 = r2.next()
            r4 = r3
            ti5.v1 r4 = (ti5.v1) r4
            boolean r4 = r10.N(r4)
            if (r4 == 0) goto L4f
            r0.add(r3)
            goto L4f
        L66:
            r10.y(r11, r12, r0, r1)
            return
        L6a:
            tk5.s r0 = tk5.u.f365346f
            tk5.u r8 = r0.a()
            ph5.p0 r2 = ph5.p0.f327427d
            ti5.g r3 = r10.f247593n
            gk5.c0 r4 = gk5.c0.f247947a
            fj5.l r0 = r10.f247605b
            fj5.d r0 = r0.f229900a
            lk5.u r0 = r0.f229886u
            lk5.v r0 = (lk5.v) r0
            wj5.x r5 = r0.f298642e
            r0 = r12
            r1 = r6
            java.util.Collection r9 = dj5.c.d(r0, r1, r2, r3, r4, r5)
            gj5.t r5 = new gj5.t
            r5.<init>(r10)
            r0 = r10
            r1 = r12
            r2 = r11
            r3 = r9
            r4 = r11
            r0.z(r1, r2, r3, r4, r5)
            gj5.u r5 = new gj5.u
            r5.<init>(r10)
            r4 = r8
            r0.z(r1, r2, r3, r4, r5)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r1 = r6.iterator()
        La5:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lbc
            java.lang.Object r2 = r1.next()
            r3 = r2
            ti5.v1 r3 = (ti5.v1) r3
            boolean r3 = r10.N(r3)
            if (r3 == 0) goto La5
            r0.add(r2)
            goto La5
        Lbc:
            java.util.List r0 = ph5.n0.r0(r0, r8)
            r10.y(r11, r12, r0, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: gj5.e0.m(java.util.Collection, sj5.g):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gj5.f1
    public void n(sj5.g name, Collection result) {
        jj5.q qVar;
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(result, "result");
        boolean zH = ((zi5.x) this.f247594o).h();
        fj5.l lVar = this.f247605b;
        if (zH && (qVar = (jj5.q) ph5.n0.y0(((d) ((jk5.o) this.f247608e).invoke()).e(name))) != 0) {
            zi5.f0 f0Var = (zi5.f0) qVar;
            ej5.i iVarB0 = ej5.i.B0(this.f247593n, fj5.i.a(lVar, qVar), ti5.t0.f364909e, cj5.h1.a(f0Var.f()), false, f0Var.d(), ((yi5.m) lVar.f229900a.f229875j).a(qVar), false);
            wi5.g1 g1VarC = wj5.h.c(iVarB0, ui5.i.f373303a);
            iVarB0.y0(g1VarC, null, null, null);
            kotlin.jvm.internal.o.g(lVar, "<this>");
            kk5.o0 o0VarL = l(qVar, new fj5.l(lVar.f229900a, new fj5.n(lVar, iVarB0, qVar, 0), lVar.f229902c));
            ph5.p0 p0Var = ph5.p0.f327427d;
            iVarB0.A0(o0VarL, p0Var, p(), null, p0Var);
            g1VarC.w0(o0VarL);
            result.add(iVarB0);
        }
        Set setL = L(name);
        if (setL.isEmpty()) {
            return;
        }
        tk5.s sVar = tk5.u.f365346f;
        Set setA = sVar.a();
        Collection collectionA = sVar.a();
        A(setL, result, setA, new v(this));
        A(q1.e(setL, setA), collectionA, null, new w(this));
        Set setG = q1.g(setL, collectionA);
        ti5.g gVar = this.f247593n;
        fj5.d dVar = lVar.f229900a;
        result.addAll(dj5.c.d(name, setG, result, gVar, dVar.f229871f, ((lk5.v) dVar.f229886u).f298642e));
    }

    @Override // gj5.f1
    public Set o(dk5.i kindFilter, di5.l lVar) {
        kotlin.jvm.internal.o.g(kindFilter, "kindFilter");
        if (((zi5.x) this.f247594o).h()) {
            return b();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(((d) ((jk5.o) this.f247608e).invoke()).d());
        Collection collectionA = this.f247593n.g().a();
        kotlin.jvm.internal.o.f(collectionA, "getSupertypes(...)");
        Iterator it = collectionA.iterator();
        while (it.hasNext()) {
            ph5.h0.u(linkedHashSet, ((kk5.o0) it.next()).U().g());
        }
        return linkedHashSet;
    }

    @Override // gj5.f1
    public r1 p() {
        ti5.g gVar = this.f247593n;
        if (gVar != null) {
            int i16 = wj5.i.f392520a;
            return gVar.O();
        }
        wj5.i.a(0);
        throw null;
    }

    @Override // gj5.f1
    public ti5.m q() {
        return this.f247593n;
    }

    @Override // gj5.f1
    public boolean r(ej5.h hVar) {
        kotlin.jvm.internal.o.g(hVar, "<this>");
        if (((zi5.x) this.f247594o).h()) {
            return false;
        }
        return N(hVar);
    }

    @Override // gj5.f1
    public r0 s(jj5.q method, List methodTypeParameters, kk5.o0 returnType, List valueParameters) {
        kotlin.jvm.internal.o.g(method, "method");
        kotlin.jvm.internal.o.g(methodTypeParameters, "methodTypeParameters");
        kotlin.jvm.internal.o.g(returnType, "returnType");
        kotlin.jvm.internal.o.g(valueParameters, "valueParameters");
        ((dj5.s) this.f247605b.f229900a.f229870e).getClass();
        if (this.f247593n == null) {
            dj5.s.a(1);
            throw null;
        }
        List listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return new r0(returnType, null, valueParameters, methodTypeParameters, false, listEmptyList);
        }
        dj5.t.a(3);
        throw null;
    }

    @Override // gj5.f1
    public String toString() {
        return "Lazy Java member scope for " + ((zi5.x) this.f247594o).d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x(List list, ti5.l lVar, int i16, jj5.q qVar, kk5.o0 o0Var, kk5.o0 o0Var2) {
        int i17 = ui5.k.Z0;
        ui5.k kVar = ui5.i.f373303a;
        sj5.g gVarD = ((zi5.f0) qVar).d();
        kk5.o0 o0VarH = z2.h(o0Var);
        kotlin.jvm.internal.o.f(o0VarH, "makeNotNullable(...)");
        Object defaultValue = ((zi5.g0) qVar).f445121a.getDefaultValue();
        list.add(new s1(lVar, null, i16, kVar, gVarD, o0VarH, (defaultValue != null ? zi5.i.e(defaultValue.getClass()) ? new zi5.c0(null, (Enum) defaultValue) : defaultValue instanceof Annotation ? new zi5.l(null, (Annotation) defaultValue) : defaultValue instanceof Object[] ? new zi5.n(null, (Object[]) defaultValue) : defaultValue instanceof Class ? new zi5.y(null, (Class) defaultValue) : new zi5.e0(null, defaultValue) : null) != null, false, false, o0Var2 != null ? z2.h(o0Var2) : null, ((yi5.m) this.f247605b.f229900a.f229875j).a(qVar)));
    }

    public final void y(Collection collection, sj5.g gVar, Collection collection2, boolean z16) {
        ti5.g gVar2 = this.f247593n;
        fj5.d dVar = this.f247605b.f229900a;
        Collection<v1> collectionD = dj5.c.d(gVar, collection2, collection, gVar2, dVar.f229871f, ((lk5.v) dVar.f229886u).f298642e);
        if (!z16) {
            collection.addAll(collectionD);
            return;
        }
        List listR0 = ph5.n0.r0(collection, collectionD);
        ArrayList arrayList = new ArrayList(ph5.d0.q(collectionD, 10));
        for (v1 v1VarC : collectionD) {
            v1 v1Var = (v1) cj5.a1.c(v1VarC);
            if (v1Var == null) {
                kotlin.jvm.internal.o.d(v1VarC);
            } else {
                kotlin.jvm.internal.o.d(v1VarC);
                v1VarC = C(v1VarC, v1Var, listR0);
            }
            arrayList.add(v1VarC);
        }
        collection.addAll(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void z(sj5.g r11, java.util.Collection r12, java.util.Collection r13, java.util.Collection r14, di5.l r15) {
        /*
            Method dump skipped, instructions count: 321
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gj5.e0.z(sj5.g, java.util.Collection, java.util.Collection, java.util.Collection, di5.l):void");
    }
}
