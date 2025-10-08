package wj5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ServiceLoader;
import java.util.Set;
import kk5.b2;
import kk5.c3;
import kk5.h0;
import kk5.o0;
import kk5.s0;
import ph5.n0;
import ti5.e2;
import ti5.g0;
import ti5.l2;
import ti5.n1;
import ti5.o1;
import ti5.q1;
import ti5.r1;
import ti5.t0;
import wi5.d1;
import wi5.f1;
import wi5.j0;
import wi5.t1;

/* loaded from: classes14.dex */
public class x {

    /* renamed from: c */
    public static final List f392540c = n0.Q0(ServiceLoader.load(l.class, l.class.getClassLoader()));

    /* renamed from: d */
    public static final x f392541d;

    /* renamed from: e */
    public static final lk5.f f392542e;

    /* renamed from: a */
    public final lk5.l f392543a;

    /* renamed from: b */
    public final lk5.f f392544b;

    static {
        q qVar = new q();
        f392542e = qVar;
        f392541d = new x(qVar, lk5.k.f298619a, lk5.h.f298618a, null);
    }

    public x(lk5.f fVar, lk5.l lVar, lk5.j jVar, di5.p pVar) {
        if (fVar == null) {
            a(5);
            throw null;
        }
        if (lVar == null) {
            a(6);
            throw null;
        }
        if (jVar == null) {
            a(7);
            throw null;
        }
        this.f392544b = fVar;
        this.f392543a = lVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:175:0x0035 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0058 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:261:0x01a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void a(int r24) {
        /*
            Method dump skipped, instructions count: 1322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wj5.x.a(int):void");
    }

    public static boolean b(o0 o0Var, o0 o0Var2, b2 b2Var) {
        if (o0Var == null) {
            a(46);
            throw null;
        }
        if (o0Var2 == null) {
            a(47);
            throw null;
        }
        if (b2Var == null) {
            a(48);
            throw null;
        }
        if (s0.a(o0Var) && s0.a(o0Var2)) {
            return true;
        }
        return kk5.g.f291153a.e(b2Var, o0Var.z0(), o0Var2.z0());
    }

    public static void c(ti5.d dVar, Set set) {
        if (dVar == null) {
            a(17);
            throw null;
        }
        if (set == null) {
            a(18);
            throw null;
        }
        ti5.c cVarJ = dVar.j();
        cVarJ.getClass();
        if (cVarJ != ti5.c.FAKE_OVERRIDE) {
            set.add(dVar);
            return;
        }
        if (dVar.i().isEmpty()) {
            throw new IllegalStateException("No overridden descriptors found for (fake override) " + dVar);
        }
        Iterator it = dVar.i().iterator();
        while (it.hasNext()) {
            c((ti5.d) it.next(), set);
        }
    }

    public static List d(ti5.b bVar) {
        r1 r1VarA0 = bVar.a0();
        ArrayList arrayList = new ArrayList();
        if (r1VarA0 != null) {
            arrayList.add(((wi5.g) r1VarA0).getType());
        }
        Iterator it = bVar.V().iterator();
        while (it.hasNext()) {
            arrayList.add(((t1) ((l2) it.next())).getType());
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:167:0x0066, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x015b, code lost:
    
        if (r4 == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x015d, code lost:
    
        r0 = ti5.f0.f364872h;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x0160, code lost:
    
        r0 = ti5.f0.f364871g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x0162, code lost:
    
        r0 = ((ti5.d) s(r7, new wj5.r())).l0(r16, r2, r0, ti5.c.FAKE_OVERRIDE, false);
        r17.b(r0, r7);
        r17.a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x017d, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void e(java.util.Collection r15, ti5.g r16, wj5.p r17) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wj5.x.e(java.util.Collection, ti5.g, wj5.p):void");
    }

    public static Collection g(Object obj, Collection collection, di5.l lVar, di5.l lVar2) {
        if (obj == null) {
            a(99);
            throw null;
        }
        if (collection == null) {
            a(100);
            throw null;
        }
        if (lVar == null) {
            a(101);
            throw null;
        }
        if (lVar2 == null) {
            a(102);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(obj);
        ti5.b bVar = (ti5.b) lVar.invoke(obj);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            ti5.b bVar2 = (ti5.b) lVar.invoke(next);
            if (obj == next) {
                it.remove();
            } else {
                v vVarJ = j(bVar, bVar2);
                if (vVarJ == v.OVERRIDABLE) {
                    arrayList.add(next);
                    it.remove();
                } else if (vVarJ == v.CONFLICT) {
                    lVar2.invoke(next);
                    it.remove();
                }
            }
        }
        return arrayList;
    }

    public static w i(ti5.b bVar, ti5.b bVar2) {
        boolean z16;
        if (bVar == null) {
            a(40);
            throw null;
        }
        if (bVar2 == null) {
            a(41);
            throw null;
        }
        boolean z17 = bVar instanceof ti5.n0;
        if ((z17 && !(bVar2 instanceof ti5.n0)) || (((z16 = bVar instanceof o1)) && !(bVar2 instanceof o1))) {
            return w.d("Member kind mismatch");
        }
        if (!z17 && !z16) {
            throw new IllegalArgumentException("This type of CallableDescriptor cannot be checked for overridability: " + bVar);
        }
        if (!bVar.getName().equals(bVar2.getName())) {
            return w.d("Name mismatch");
        }
        w wVarD = (bVar.a0() == null) != (bVar2.a0() == null) ? w.d("Receiver presence mismatch") : bVar.V().size() != bVar2.V().size() ? w.d("Value parameter number mismatch") : null;
        if (wVarD != null) {
            return wVarD;
        }
        return null;
    }

    public static v j(ti5.b bVar, ti5.b bVar2) {
        x xVar = f392541d;
        v vVarC = xVar.l(bVar2, bVar, null).c();
        v vVarC2 = xVar.l(bVar, bVar2, null).c();
        v vVar = v.OVERRIDABLE;
        if (vVarC == vVar && vVarC2 == vVar) {
            return vVar;
        }
        v vVar2 = v.CONFLICT;
        return (vVarC == vVar2 || vVarC2 == vVar2) ? vVar2 : v.INCOMPATIBLE;
    }

    public static boolean k(ti5.b bVar, ti5.b bVar2) {
        if (bVar == null) {
            a(67);
            throw null;
        }
        if (bVar2 == null) {
            a(68);
            throw null;
        }
        o0 returnType = bVar.getReturnType();
        o0 returnType2 = bVar2.getReturnType();
        if (!p(bVar, bVar2)) {
            return false;
        }
        b2 b2VarF = f392541d.f(bVar.getTypeParameters(), bVar2.getTypeParameters());
        if (bVar instanceof ti5.n0) {
            return o(bVar, returnType, bVar2, returnType2, b2VarF);
        }
        if (!(bVar instanceof o1)) {
            throw new IllegalArgumentException("Unexpected callable: " + bVar.getClass());
        }
        o1 o1Var = (o1) bVar;
        o1 o1Var2 = (o1) bVar2;
        q1 q1VarB = o1Var.b();
        q1 q1VarB2 = o1Var2.b();
        if ((q1VarB == null || q1VarB2 == null) ? true : p(q1VarB, q1VarB2)) {
            return (o1Var.x() && o1Var2.x()) ? kk5.g.f291153a.e(b2VarF, returnType.z0(), returnType2.z0()) : (o1Var.x() || !o1Var2.x()) && o(bVar, returnType, bVar2, returnType2, b2VarF);
        }
        return false;
    }

    public static boolean o(ti5.b bVar, o0 o0Var, ti5.b bVar2, o0 o0Var2, b2 b2Var) {
        if (bVar == null) {
            a(73);
            throw null;
        }
        if (o0Var == null) {
            a(74);
            throw null;
        }
        if (bVar2 == null) {
            a(75);
            throw null;
        }
        if (o0Var2 == null) {
            a(76);
            throw null;
        }
        if (b2Var == null) {
            a(77);
            throw null;
        }
        kk5.g gVar = kk5.g.f291153a;
        c3 subType = o0Var.z0();
        c3 superType = o0Var2.z0();
        kotlin.jvm.internal.o.g(subType, "subType");
        kotlin.jvm.internal.o.g(superType, "superType");
        return kk5.g.i(gVar, b2Var, subType, superType, false, 8, null);
    }

    public static boolean p(ti5.q qVar, ti5.q qVar2) {
        if (qVar == null) {
            a(69);
            throw null;
        }
        if (qVar2 != null) {
            Integer numB = ti5.f0.b(qVar.getVisibility(), qVar2.getVisibility());
            return numB == null || numB.intValue() >= 0;
        }
        a(70);
        throw null;
    }

    public static boolean q(ti5.b bVar, ti5.b bVar2, boolean z16, boolean z17) {
        if (bVar == null) {
            a(13);
            throw null;
        }
        if (bVar2 == null) {
            a(14);
            throw null;
        }
        boolean zEquals = bVar.equals(bVar2);
        f fVar = f.f392518a;
        if (!zEquals && fVar.a(bVar.a(), bVar2.a(), z16, z17)) {
            return true;
        }
        ti5.b bVarA = bVar2.a();
        int i16 = i.f392520a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        i.b(bVar.a(), linkedHashSet);
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            if (fVar.a(bVarA, (ti5.b) it.next(), z16, z17)) {
                return true;
            }
        }
        return false;
    }

    public static void r(ti5.d dVar, di5.l lVar) {
        g0 g0Var;
        g0 g0VarG;
        g0 g0Var2;
        if (dVar == null) {
            a(107);
            throw null;
        }
        for (ti5.d dVar2 : dVar.i()) {
            if (dVar2.getVisibility() == ti5.f0.f364871g) {
                r(dVar2, lVar);
            }
        }
        if (dVar.getVisibility() != ti5.f0.f364871g) {
            return;
        }
        Collection<ti5.d> collectionI = dVar.i();
        if (collectionI == null) {
            a(109);
            throw null;
        }
        if (collectionI.isEmpty()) {
            g0VarG = ti5.f0.f364874j;
        } else {
            Iterator it = collectionI.iterator();
            loop3: while (true) {
                g0Var = null;
                while (it.hasNext()) {
                    g0 visibility = ((ti5.d) it.next()).getVisibility();
                    if (g0Var != null) {
                        Integer numB = ti5.f0.b(visibility, g0Var);
                        if (numB == null) {
                            break;
                        } else if (numB.intValue() > 0) {
                        }
                    }
                    g0Var = visibility;
                }
            }
            if (g0Var == null) {
                g0VarG = null;
                break;
            }
            Iterator it5 = collectionI.iterator();
            while (it5.hasNext()) {
                Integer numB2 = ti5.f0.b(g0Var, ((ti5.d) it5.next()).getVisibility());
                if (numB2 == null || numB2.intValue() < 0) {
                    g0VarG = null;
                    break;
                }
            }
            g0VarG = g0Var;
        }
        if (g0VarG == null) {
            g0VarG = null;
            break;
        }
        if (dVar.j() == ti5.c.FAKE_OVERRIDE) {
            for (ti5.d dVar3 : collectionI) {
                if (dVar3.f() != t0.f364912h && !dVar3.getVisibility().equals(g0VarG)) {
                    g0VarG = null;
                    break;
                }
            }
        } else {
            g0VarG = ti5.f0.g(((ti5.r) g0VarG).f364905a.c());
        }
        if (g0VarG == null) {
            if (lVar != null) {
                lVar.invoke(dVar);
            }
            g0Var2 = ti5.f0.f364869e;
        } else {
            g0Var2 = g0VarG;
        }
        if (dVar instanceof f1) {
            f1 f1Var = (f1) dVar;
            if (g0Var2 == null) {
                f1.v(20);
                throw null;
            }
            f1Var.f392305p = g0Var2;
            Iterator it6 = ((o1) dVar).n().iterator();
            while (it6.hasNext()) {
                r((n1) it6.next(), g0VarG == null ? null : lVar);
            }
            return;
        }
        if (dVar instanceof j0) {
            j0 j0Var = (j0) dVar;
            if (g0Var2 != null) {
                j0Var.f392360r = g0Var2;
                return;
            } else {
                j0.v(10);
                throw null;
            }
        }
        d1 d1Var = (d1) dVar;
        d1Var.f392283q = g0Var2;
        if (g0Var2 != d1Var.s0().getVisibility()) {
            d1Var.f392277h = false;
        }
    }

    public static Object s(Collection collection, di5.l lVar) {
        Object next;
        boolean z16;
        if (collection == null) {
            a(78);
            throw null;
        }
        if (lVar == null) {
            a(79);
            throw null;
        }
        if (collection.size() == 1) {
            Object objU = n0.U(collection);
            if (objU != null) {
                return objU;
            }
            a(80);
            throw null;
        }
        ArrayList arrayList = new ArrayList(2);
        List listJ0 = n0.j0(collection, lVar);
        Object objU2 = n0.U(collection);
        ti5.b bVar = (ti5.b) lVar.invoke(objU2);
        for (Object obj : collection) {
            ti5.b bVar2 = (ti5.b) lVar.invoke(obj);
            if (bVar2 == null) {
                a(71);
                throw null;
            }
            Iterator it = ((ArrayList) listJ0).iterator();
            while (true) {
                if (!it.hasNext()) {
                    z16 = true;
                    break;
                }
                if (!k(bVar2, (ti5.b) it.next())) {
                    z16 = false;
                    break;
                }
            }
            if (z16) {
                arrayList.add(obj);
            }
            if (k(bVar2, bVar) && !k(bVar, bVar2)) {
                objU2 = obj;
            }
        }
        if (arrayList.isEmpty()) {
            if (objU2 != null) {
                return objU2;
            }
            a(81);
            throw null;
        }
        if (arrayList.size() == 1) {
            Object objU3 = n0.U(arrayList);
            if (objU3 != null) {
                return objU3;
            }
            a(82);
            throw null;
        }
        Iterator it5 = arrayList.iterator();
        while (true) {
            if (!it5.hasNext()) {
                next = null;
                break;
            }
            next = it5.next();
            if (!h0.b(((ti5.b) lVar.invoke(next)).getReturnType())) {
                break;
            }
        }
        if (next != null) {
            return next;
        }
        Object objU4 = n0.U(arrayList);
        if (objU4 != null) {
            return objU4;
        }
        a(84);
        throw null;
    }

    public final b2 f(List list, List list2) {
        if (list == null) {
            a(42);
            throw null;
        }
        if (list2 == null) {
            a(43);
            throw null;
        }
        boolean zIsEmpty = list.isEmpty();
        lk5.h hVar = lk5.h.f298618a;
        if (zIsEmpty) {
            z zVar = new z(null, this.f392544b, this.f392543a, hVar, null);
            if (zVar.f392550e != null) {
                return new y(true, true, zVar, zVar.f392549d, zVar.f392548c);
            }
            lk5.j kotlinTypePreparator = zVar.f392549d;
            kotlin.jvm.internal.o.g(kotlinTypePreparator, "kotlinTypePreparator");
            lk5.l kotlinTypeRefiner = zVar.f392548c;
            kotlin.jvm.internal.o.g(kotlinTypeRefiner, "kotlinTypeRefiner");
            return new b2(true, true, true, zVar, kotlinTypePreparator, kotlinTypeRefiner);
        }
        HashMap map = new HashMap();
        for (int i16 = 0; i16 < list.size(); i16++) {
            map.put(((e2) list.get(i16)).g(), ((e2) list2.get(i16)).g());
        }
        z zVar2 = new z(map, this.f392544b, this.f392543a, hVar, null);
        if (zVar2.f392550e != null) {
            return new y(true, true, zVar2, zVar2.f392549d, zVar2.f392548c);
        }
        lk5.j kotlinTypePreparator2 = zVar2.f392549d;
        kotlin.jvm.internal.o.g(kotlinTypePreparator2, "kotlinTypePreparator");
        lk5.l kotlinTypeRefiner2 = zVar2.f392548c;
        kotlin.jvm.internal.o.g(kotlinTypeRefiner2, "kotlinTypeRefiner");
        return new b2(true, true, true, zVar2, kotlinTypePreparator2, kotlinTypeRefiner2);
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(sj5.g r18, java.util.Collection r19, java.util.Collection r20, ti5.g r21, wj5.p r22) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wj5.x.h(sj5.g, java.util.Collection, java.util.Collection, ti5.g, wj5.p):void");
    }

    public w l(ti5.b bVar, ti5.b bVar2, ti5.g gVar) {
        if (bVar == null) {
            a(19);
            throw null;
        }
        if (bVar2 == null) {
            a(20);
            throw null;
        }
        w wVarM = m(bVar, bVar2, gVar, false);
        if (wVarM != null) {
            return wVarM;
        }
        a(21);
        throw null;
    }

    public w m(ti5.b bVar, ti5.b bVar2, ti5.g gVar, boolean z16) {
        if (bVar == null) {
            a(22);
            throw null;
        }
        if (bVar2 == null) {
            a(23);
            throw null;
        }
        w wVarN = n(bVar, bVar2, z16);
        boolean z17 = wVarN.c() == v.OVERRIDABLE;
        List<l> list = f392540c;
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            j jVar = j.CONFLICTS_ONLY;
            if (!zHasNext) {
                if (!z17) {
                    return wVarN;
                }
                for (l lVar : list) {
                    if (lVar.b() == jVar) {
                        int iOrdinal = lVar.a(bVar, bVar2, gVar).ordinal();
                        if (iOrdinal == 0) {
                            throw new IllegalStateException("Contract violation in " + lVar.getClass().getName() + " condition. It's not supposed to end with success");
                        }
                        if (iOrdinal == 1) {
                            return w.b("External condition failed");
                        }
                        if (iOrdinal == 2) {
                            return w.d("External condition");
                        }
                    }
                }
                w wVar = w.f392538b;
                if (wVar != null) {
                    return wVar;
                }
                w.a(0);
                throw null;
            }
            l lVar2 = (l) it.next();
            if (lVar2.b() != jVar && (!z17 || lVar2.b() != j.SUCCESS_ONLY)) {
                int iOrdinal2 = lVar2.a(bVar, bVar2, gVar).ordinal();
                if (iOrdinal2 == 0) {
                    z17 = true;
                } else {
                    if (iOrdinal2 == 1) {
                        return w.b("External condition failed");
                    }
                    if (iOrdinal2 == 2) {
                        return w.d("External condition");
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x00b9, code lost:
    
        r15.remove();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public wj5.w n(ti5.b r18, ti5.b r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wj5.x.n(ti5.b, ti5.b, boolean):wj5.w");
    }
}
