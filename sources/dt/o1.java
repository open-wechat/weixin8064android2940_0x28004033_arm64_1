package dt;

import com.tencent.mm.repairer.config.chatting.mvvmitem.RepairerConfigMvvmItem_AskShare;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public final class o1 {

    /* renamed from: a, reason: collision with root package name */
    public static final o1 f215895a;

    /* renamed from: b, reason: collision with root package name */
    public static final Map f215896b;

    /* renamed from: c, reason: collision with root package name */
    public static final Map f215897c;

    static {
        o1 o1Var = new o1();
        f215895a = o1Var;
        f215896b = new LinkedHashMap();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        f215897c = linkedHashMap;
        o1Var.d(1, 0, a1.class);
        o1Var.d(2, 0, d0.class);
        o1Var.d(3, 0, f0.class);
        o1Var.d(4, 0, l1.class);
        o1Var.d(5, 0, i1.class);
        o1Var.d(6, 0, e0.class);
        o1Var.d(7, 0, f0.class);
        o1Var.d(8, 0, s.class);
        o1Var.d(9, 0, f0.class);
        o1Var.d(10, 0, f0.class);
        o1Var.d(11, 0, f0.class);
        o1Var.d(12, 0, f0.class);
        o1Var.d(13, 0, f0.class);
        o1Var.d(14, 0, f0.class);
        o1Var.d(15, 0, f0.class);
        o1Var.d(16, 0, p.class);
        o1Var.d(17, 0, u0.class);
        o1Var.d(19, 0, d.class);
        o1Var.d(20, 0, f0.class);
        o1Var.d(21, 0, h0.class);
        o1Var.d(22, 0, u.class);
        o1Var.d(23, 0, v.class);
        o1Var.d(24, 0, f0.class);
        o1Var.d(25, 0, f0.class);
        o1Var.d(26, 0, x.class);
        o1Var.d(27, 0, f0.class);
        o1Var.d(28, 0, f0.class);
        o1Var.d(29, 0, e1.class);
        o1Var.d(30, 0, f0.class);
        o1Var.d(31, 0, f0.class);
        o1Var.d(32, 0, e1.class);
        o1Var.d(33, 0, c1.class);
        o1Var.d(38, 0, a0.class);
        o1Var.d(34, 0, s0.class);
        o1Var.d(35, 0, f0.class);
        o1Var.d(36, 0, i1.class);
        o1Var.d(37, 0, q.class);
        o1Var.d(39, 0, s0.class);
        o1Var.d(40, 0, s0.class);
        o1Var.d(41, 0, s0.class);
        o1Var.d(42, 0, s0.class);
        o1Var.d(10044, 0, b.class);
        linkedHashMap.put(19, m1.f215888d);
        linkedHashMap.put(36, n1.f215892d);
        o1Var.d(19, 1, f0.class);
        if (qy1.d.g().c(new RepairerConfigMvvmItem_AskShare()) == 1) {
            o1Var.d(36, 1, i.class);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0053 A[LOOP:0: B:7:0x0025->B:18:0x0053, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0057 A[EDGE_INSN: B:29:0x0057->B:20:0x0057 BREAK  A[LOOP:0: B:7:0x0025->B:18:0x0053], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final dt.m a(int r9, rs.f r10, com.tencent.mm.plugin.mvvmlist.MvvmList r11) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            r8 = this;
            java.lang.String r0 = "uiParams"
            kotlin.jvm.internal.o.g(r10, r0)
            java.lang.String r0 = "mvvmList"
            kotlin.jvm.internal.o.g(r11, r0)
            java.util.Map r0 = dt.o1.f215896b
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r9 = r0.get(r9)
            java.lang.Class r9 = (java.lang.Class) r9
            r0 = 0
            if (r9 == 0) goto L62
            java.lang.reflect.Constructor[] r9 = r9.getConstructors()
            if (r9 == 0) goto L62
            int r1 = r9.length
            r2 = 0
            r3 = r2
        L25:
            if (r3 >= r1) goto L56
            r4 = r9[r3]
            java.lang.Class[] r5 = r4.getParameterTypes()
            int r5 = r5.length
            r6 = 2
            if (r5 != r6) goto L4f
            java.lang.Class[] r5 = r4.getParameterTypes()
            r5 = r5[r2]
            java.lang.Class<rs.f> r6 = rs.f.class
            boolean r5 = kotlin.jvm.internal.o.b(r6, r5)
            if (r5 == 0) goto L4f
            java.lang.Class[] r5 = r4.getParameterTypes()
            r6 = 1
            r5 = r5[r6]
            java.lang.Class<com.tencent.mm.plugin.mvvmlist.MvvmList> r7 = com.tencent.mm.plugin.mvvmlist.MvvmList.class
            boolean r5 = kotlin.jvm.internal.o.b(r7, r5)
            if (r5 == 0) goto L4f
            goto L50
        L4f:
            r6 = r2
        L50:
            if (r6 == 0) goto L53
            goto L57
        L53:
            int r3 = r3 + 1
            goto L25
        L56:
            r4 = r0
        L57:
            if (r4 == 0) goto L62
            java.lang.Object[] r9 = new java.lang.Object[]{r10, r11}
            java.lang.Object r9 = r4.newInstance(r9)
            goto L63
        L62:
            r9 = r0
        L63:
            boolean r1 = r9 instanceof dt.m
            if (r1 == 0) goto L6a
            r0 = r9
            dt.m r0 = (dt.m) r0
        L6a:
            if (r0 != 0) goto L71
            dt.f0 r0 = new dt.f0
            r0.<init>(r10, r11)
        L71:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: dt.o1.a(int, rs.f, com.tencent.mm.plugin.mvvmlist.MvvmList):dt.m");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int b(xn4.h r6) {
        /*
            r5 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.o.g(r6, r0)
            int r0 = r6.f329097d
            int r1 = r0 + 2
            int r1 = r6.getInteger(r1)
            r2 = 0
            r3 = 10000(0x2710, float:1.4013E-41)
            r4 = 1
            if (r1 < r3) goto L15
            r1 = r4
            goto L16
        L15:
            r1 = r2
        L16:
            if (r1 == 0) goto L2b
            java.lang.String r1 = r6.U()
            if (r1 == 0) goto L27
            boolean r1 = wk5.n0.K(r1)
            if (r1 == 0) goto L25
            goto L27
        L25:
            r1 = r2
            goto L28
        L27:
            r1 = r4
        L28:
            if (r1 == 0) goto L2b
            r4 = r2
        L2b:
            if (r4 != 0) goto L2e
            return r2
        L2e:
            int r0 = r0 + 2
            int r0 = r6.getInteger(r0)
            java.util.Map r1 = dt.o1.f215897c
            r3 = r1
            java.util.LinkedHashMap r3 = (java.util.LinkedHashMap) r3
            java.util.Set r3 = r3.keySet()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            boolean r3 = r3.contains(r4)
            if (r3 == 0) goto L60
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r1 = r1.get(r3)
            di5.l r1 = (di5.l) r1
            if (r1 == 0) goto L60
            java.lang.Object r6 = r1.invoke(r6)
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            goto L61
        L60:
            r6 = r2
        L61:
            int r6 = r5.c(r0, r6)
            java.util.Map r1 = dt.o1.f215896b
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.util.Set r1 = r1.keySet()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)
            boolean r1 = r1.contains(r3)
            if (r1 == 0) goto L78
            return r6
        L78:
            dt.o1 r6 = dt.o1.f215895a
            int r6 = r6.c(r0, r2)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: dt.o1.b(xn4.h):int");
    }

    public final int c(int i16, int i17) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i16);
        sb6.append('_');
        sb6.append(i17);
        return sb6.toString().hashCode();
    }

    public final void d(int i16, int i17, Class cls) {
        f215896b.put(Integer.valueOf(c(i16, i17)), cls);
    }
}
