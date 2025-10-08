package ti5;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.ServiceLoader;

/* loaded from: classes14.dex */
public abstract class f0 {

    /* renamed from: a */
    public static final g0 f364865a;

    /* renamed from: b */
    public static final g0 f364866b;

    /* renamed from: c */
    public static final g0 f364867c;

    /* renamed from: d */
    public static final g0 f364868d;

    /* renamed from: e */
    public static final g0 f364869e;

    /* renamed from: f */
    public static final g0 f364870f;

    /* renamed from: g */
    public static final g0 f364871g;

    /* renamed from: h */
    public static final g0 f364872h;

    /* renamed from: i */
    public static final g0 f364873i;

    /* renamed from: j */
    public static final g0 f364874j;

    /* renamed from: k */
    public static final ek5.g f364875k;

    /* renamed from: l */
    public static final ek5.g f364876l;

    /* renamed from: m */
    public static final ek5.g f364877m;

    /* renamed from: n */
    public static final qk5.y f364878n;

    /* renamed from: o */
    public static final Map f364879o;

    static {
        w wVar = new w(s2.f364907c);
        f364865a = wVar;
        x xVar = new x(t2.f364915c);
        f364866b = xVar;
        y yVar = new y(u2.f364923c);
        f364867c = yVar;
        z zVar = new z(p2.f364902c);
        f364868d = zVar;
        a0 a0Var = new a0(v2.f364924c);
        f364869e = a0Var;
        b0 b0Var = new b0(r2.f364906c);
        f364870f = b0Var;
        c0 c0Var = new c0(o2.f364901c);
        f364871g = c0Var;
        d0 d0Var = new d0(q2.f364904c);
        f364872h = d0Var;
        e0 e0Var = new e0(w2.f364927c);
        f364873i = e0Var;
        Collections.unmodifiableSet(ph5.z.y0(new g0[]{wVar, xVar, zVar, b0Var}));
        HashMap map = new HashMap(6);
        map.put(xVar, 0);
        map.put(wVar, 0);
        map.put(zVar, 1);
        map.put(yVar, 1);
        map.put(a0Var, 2);
        Collections.unmodifiableMap(map);
        f364874j = a0Var;
        f364875k = new t();
        f364876l = new u();
        f364877m = new v();
        Iterator it = ServiceLoader.load(qk5.y.class, qk5.y.class.getClassLoader()).iterator();
        f364878n = it.hasNext() ? (qk5.y) it.next() : qk5.x.f337849a;
        f364879o = new HashMap();
        f(wVar);
        f(xVar);
        f(yVar);
        f(zVar);
        f(a0Var);
        f(b0Var);
        f(c0Var);
        f(d0Var);
        f(e0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void a(int r8) {
        /*
            r0 = 16
            if (r8 == r0) goto L7
            java.lang.String r1 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto L9
        L7:
            java.lang.String r1 = "@NotNull method %s.%s must not return null"
        L9:
            r2 = 3
            r3 = 2
            if (r8 == r0) goto Lf
            r4 = r2
            goto L10
        Lf:
            r4 = r3
        L10:
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.lang.String r5 = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities"
            r6 = 1
            r7 = 0
            if (r8 == r6) goto L3a
            if (r8 == r2) goto L3a
            r2 = 5
            if (r8 == r2) goto L3a
            r2 = 7
            if (r8 == r2) goto L3a
            switch(r8) {
                case 9: goto L3a;
                case 10: goto L35;
                case 11: goto L30;
                case 12: goto L35;
                case 13: goto L30;
                case 14: goto L2b;
                case 15: goto L2b;
                case 16: goto L28;
                default: goto L23;
            }
        L23:
            java.lang.String r2 = "what"
            r4[r7] = r2
            goto L3e
        L28:
            r4[r7] = r5
            goto L3e
        L2b:
            java.lang.String r2 = "visibility"
            r4[r7] = r2
            goto L3e
        L30:
            java.lang.String r2 = "second"
            r4[r7] = r2
            goto L3e
        L35:
            java.lang.String r2 = "first"
            r4[r7] = r2
            goto L3e
        L3a:
            java.lang.String r2 = "from"
            r4[r7] = r2
        L3e:
            java.lang.String r2 = "toDescriptorVisibility"
            if (r8 == r0) goto L45
            r4[r6] = r5
            goto L47
        L45:
            r4[r6] = r2
        L47:
            switch(r8) {
                case 2: goto L70;
                case 3: goto L70;
                case 4: goto L6b;
                case 5: goto L6b;
                case 6: goto L66;
                case 7: goto L66;
                case 8: goto L61;
                case 9: goto L61;
                case 10: goto L5c;
                case 11: goto L5c;
                case 12: goto L57;
                case 13: goto L57;
                case 14: goto L52;
                case 15: goto L4f;
                case 16: goto L74;
                default: goto L4a;
            }
        L4a:
            java.lang.String r2 = "isVisible"
            r4[r3] = r2
            goto L74
        L4f:
            r4[r3] = r2
            goto L74
        L52:
            java.lang.String r2 = "isPrivate"
            r4[r3] = r2
            goto L74
        L57:
            java.lang.String r2 = "compare"
            r4[r3] = r2
            goto L74
        L5c:
            java.lang.String r2 = "compareLocal"
            r4[r3] = r2
            goto L74
        L61:
            java.lang.String r2 = "findInvisibleMember"
            r4[r3] = r2
            goto L74
        L66:
            java.lang.String r2 = "inSameFile"
            r4[r3] = r2
            goto L74
        L6b:
            java.lang.String r2 = "isVisibleWithAnyReceiver"
            r4[r3] = r2
            goto L74
        L70:
            java.lang.String r2 = "isVisibleIgnoringReceiver"
            r4[r3] = r2
        L74:
            java.lang.String r1 = java.lang.String.format(r1, r4)
            if (r8 == r0) goto L80
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            r8.<init>(r1)
            goto L85
        L80:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>(r1)
        L85:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ti5.f0.a(int):void");
    }

    public static Integer b(g0 g0Var, g0 g0Var2) {
        if (g0Var == null) {
            a(12);
            throw null;
        }
        if (g0Var2 == null) {
            a(13);
            throw null;
        }
        y2 y2Var = ((r) g0Var).f364905a;
        y2 y2Var2 = ((r) g0Var2).f364905a;
        Integer numA = y2Var.a(y2Var2);
        if (numA != null) {
            return numA;
        }
        Integer numA2 = y2Var2.a(y2Var);
        if (numA2 != null) {
            return Integer.valueOf(-numA2.intValue());
        }
        return null;
    }

    public static q c(ek5.g gVar, q qVar, m mVar, boolean z16) {
        q qVarC;
        if (qVar == null) {
            a(8);
            throw null;
        }
        if (mVar == null) {
            a(9);
            throw null;
        }
        for (q qVar2 = (q) qVar.a(); qVar2 != null && qVar2.getVisibility() != f364870f; qVar2 = (q) wj5.i.i(qVar2, q.class)) {
            if (!qVar2.getVisibility().a(gVar, qVar2, mVar, z16)) {
                return qVar2;
            }
        }
        if (!(qVar instanceof wi5.l1) || (qVarC = c(gVar, ((wi5.o1) ((wi5.l1) qVar)).M, mVar, z16)) == null) {
            return null;
        }
        return qVarC;
    }

    public static boolean d(m mVar, m mVar2) {
        if (mVar == null) {
            a(6);
            throw null;
        }
        if (mVar2 == null) {
            a(7);
            throw null;
        }
        z1 z1VarF = wj5.i.f(mVar2);
        if (z1VarF != z1.f364937a) {
            return z1VarF.equals(wj5.i.f(mVar));
        }
        return false;
    }

    public static boolean e(g0 g0Var) {
        if (g0Var != null) {
            return g0Var == f364865a || g0Var == f364866b;
        }
        a(14);
        throw null;
    }

    public static void f(g0 g0Var) {
        f364879o.put(((r) g0Var).f364905a, g0Var);
    }

    public static g0 g(y2 y2Var) {
        if (y2Var == null) {
            a(15);
            throw null;
        }
        g0 g0Var = (g0) ((HashMap) f364879o).get(y2Var);
        if (g0Var != null) {
            return g0Var;
        }
        throw new IllegalArgumentException("Inapplicable visibility: " + y2Var);
    }
}
