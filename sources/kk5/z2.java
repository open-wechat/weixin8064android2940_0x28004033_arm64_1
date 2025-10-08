package kk5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public abstract class z2 {

    /* renamed from: a */
    public static final z0 f291233a = mk5.m.c(mk5.l.f305733r, new String[0]);

    /* renamed from: b */
    public static final z0 f291234b = mk5.m.c(mk5.l.f305730o, new String[0]);

    /* renamed from: c */
    public static final z0 f291235c = new y2("NO_EXPECTED_TYPE");

    /* renamed from: d */
    public static final z0 f291236d = new y2("UNIT_EXPECTED_TYPE");

    /* JADX WARN: Removed duplicated region for block: B:150:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void a(int r24) {
        /*
            Method dump skipped, instructions count: 780
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kk5.z2.a(int):void");
    }

    public static boolean b(o0 o0Var) {
        if (o0Var == null) {
            a(28);
            throw null;
        }
        if (o0Var.x0()) {
            return true;
        }
        return h0.b(o0Var) && b(h0.a(o0Var).f291145f);
    }

    public static boolean c(o0 o0Var, di5.l lVar) {
        if (lVar != null) {
            return d(o0Var, lVar, null);
        }
        a(43);
        throw null;
    }

    public static boolean d(o0 o0Var, di5.l lVar, tk5.u uVar) {
        if (lVar == null) {
            a(44);
            throw null;
        }
        if (o0Var == null) {
            return false;
        }
        c3 c3VarZ0 = o0Var.z0();
        if (o(o0Var)) {
            return ((Boolean) lVar.invoke(c3VarZ0)).booleanValue();
        }
        if (uVar != null && uVar.contains(o0Var)) {
            return false;
        }
        if (((Boolean) lVar.invoke(c3VarZ0)).booleanValue()) {
            return true;
        }
        if (uVar == null) {
            uVar = tk5.u.f365346f.a();
        }
        uVar.add(o0Var);
        e0 e0Var = c3VarZ0 instanceof e0 ? (e0) c3VarZ0 : null;
        if (e0Var != null && (d(e0Var.f291144e, lVar, uVar) || d(e0Var.f291145f, lVar, uVar))) {
            return true;
        }
        if ((c3VarZ0 instanceof v) && d(((v) c3VarZ0).f291219e, lVar, uVar)) {
            return true;
        }
        c2 c2VarW0 = o0Var.w0();
        if (c2VarW0 instanceof n0) {
            Iterator it = ((n0) c2VarW0).f291189b.iterator();
            while (it.hasNext()) {
                if (d((o0) it.next(), lVar, uVar)) {
                    return true;
                }
            }
            return false;
        }
        for (l2 l2Var : o0Var.u0()) {
            if (!l2Var.a() && d(l2Var.getType(), lVar, uVar)) {
                return true;
            }
        }
        return false;
    }

    public static List e(List list) {
        if (list == null) {
            a(16);
            throw null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new n2(((ti5.e2) it.next()).k()));
        }
        return ph5.n0.Q0(arrayList);
    }

    public static boolean f(o0 o0Var) throws t2 {
        if (o0Var == null) {
            a(27);
            throw null;
        }
        if (o0Var.x0()) {
            return true;
        }
        if (h0.b(o0Var) && f(h0.a(o0Var).f291145f)) {
            return true;
        }
        if (o0Var.z0() instanceof v) {
            return false;
        }
        if (!g(o0Var)) {
            c2 c2VarW0 = o0Var.w0();
            if (c2VarW0 instanceof n0) {
                Iterator it = c2VarW0.a().iterator();
                while (it.hasNext()) {
                    if (f((o0) it.next())) {
                        return true;
                    }
                }
            }
            return false;
        }
        if (!(o0Var.w0().i() instanceof ti5.g)) {
            v2 v2VarD = v2.d(o0Var);
            Collection<o0> collectionA = o0Var.w0().a();
            ArrayList arrayList = new ArrayList(collectionA.size());
            for (o0 o0Var2 : collectionA) {
                if (o0Var2 == null) {
                    a(21);
                    throw null;
                }
                o0 o0VarK = v2VarD.k(o0Var2, d3.f291134f);
                o0 o0VarJ = o0VarK != null ? j(o0VarK, o0Var.x0()) : null;
                if (o0VarJ != null) {
                    arrayList.add(o0VarJ);
                }
            }
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                if (f((o0) it5.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean g(o0 o0Var) {
        if (o0Var == null) {
            a(60);
            throw null;
        }
        if (o0Var == null) {
            a(63);
            throw null;
        }
        if ((o0Var.w0().i() instanceof ti5.e2 ? (ti5.e2) o0Var.w0().i() : null) != null) {
            return true;
        }
        o0Var.w0();
        return false;
    }

    public static o0 h(o0 o0Var) {
        if (o0Var != null) {
            return i(o0Var, false);
        }
        a(2);
        throw null;
    }

    public static o0 i(o0 o0Var, boolean z16) {
        if (o0Var == null) {
            a(3);
            throw null;
        }
        c3 c3VarA0 = o0Var.z0().A0(z16);
        if (c3VarA0 != null) {
            return c3VarA0;
        }
        a(4);
        throw null;
    }

    public static o0 j(o0 o0Var, boolean z16) {
        if (o0Var != null) {
            return z16 ? i(o0Var, true) : o0Var;
        }
        a(8);
        throw null;
    }

    public static z0 k(z0 z0Var, boolean z16) {
        if (z0Var == null) {
            a(5);
            throw null;
        }
        if (!z16) {
            if (z0Var != null) {
                return z0Var;
            }
            a(7);
            throw null;
        }
        z0 z0VarA0 = z0Var.A0(true);
        if (z0VarA0 != null) {
            return z0VarA0;
        }
        a(6);
        throw null;
    }

    public static l2 l(ti5.e2 e2Var) {
        if (e2Var != null) {
            return new g1(e2Var);
        }
        a(45);
        throw null;
    }

    public static l2 m(ti5.e2 e2Var, c0 c0Var) {
        if (e2Var != null) {
            return ((hj5.a) c0Var).f262271a == x2.f291226d ? new n2(i1.b(e2Var)) : new g1(e2Var);
        }
        a(46);
        throw null;
    }

    public static z0 n(ti5.j jVar, dk5.s sVar, di5.l lVar) {
        if (mk5.m.f(jVar)) {
            return mk5.m.c(mk5.l.f305732q, jVar.toString());
        }
        c2 c2VarG = jVar.g();
        if (c2VarG == null) {
            a(12);
            throw null;
        }
        if (sVar == null) {
            a(13);
            throw null;
        }
        if (lVar == null) {
            a(14);
            throw null;
        }
        List listE = e(c2VarG.getParameters());
        r1.f291205e.getClass();
        return r0.g(r1.f291206f, c2VarG, listE, false, sVar, lVar);
    }

    public static boolean o(o0 o0Var) {
        if (o0Var != null) {
            return o0Var == f291235c || o0Var == f291236d;
        }
        a(0);
        throw null;
    }
}
