package com.google.protobuf;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.logging.Logger;

/* loaded from: classes14.dex */
public abstract class s9 {

    /* renamed from: a */
    public static final Class f27114a = l6.class;

    /* renamed from: b */
    public static final qa f27115b = x(false);

    /* renamed from: c */
    public static final qa f27116c = x(true);

    /* renamed from: d */
    public static final qa f27117d = new ya();

    public static Object A(int i16, int i17, Object obj, qa qaVar) {
        if (obj == null) {
            ((ya) qaVar).getClass();
            obj = new xa();
        }
        ((ya) qaVar).getClass();
        ((xa) obj).d((i16 << 3) | 0, Long.valueOf(i17));
        return obj;
    }

    public static void B(int i16, List list, bc bcVar, boolean z16) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k0 k0Var = ((l0) bcVar).f26889a;
        int i17 = 0;
        if (!z16) {
            while (i17 < list.size()) {
                k0Var.x(i16, ((Boolean) list.get(i17)).booleanValue());
                i17++;
            }
            return;
        }
        k0Var.Q(i16, 2);
        int i18 = 0;
        for (int i19 = 0; i19 < list.size(); i19++) {
            ((Boolean) list.get(i19)).booleanValue();
            Logger logger = k0.f26862b;
            i18++;
        }
        k0Var.S(i18);
        while (i17 < list.size()) {
            k0Var.w(((Boolean) list.get(i17)).booleanValue() ? (byte) 1 : (byte) 0);
            i17++;
        }
    }

    public static void C(int i16, List list, bc bcVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l0 l0Var = (l0) bcVar;
        l0Var.getClass();
        for (int i17 = 0; i17 < list.size(); i17++) {
            l0Var.f26889a.z(i16, (y) list.get(i17));
        }
    }

    public static void D(int i16, List list, bc bcVar, boolean z16) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k0 k0Var = ((l0) bcVar).f26889a;
        int i17 = 0;
        if (!z16) {
            while (i17 < list.size()) {
                k0Var.B(i16, ((Double) list.get(i17)).doubleValue());
                i17++;
            }
            return;
        }
        k0Var.Q(i16, 2);
        int i18 = 0;
        for (int i19 = 0; i19 < list.size(); i19++) {
            ((Double) list.get(i19)).doubleValue();
            Logger logger = k0.f26862b;
            i18 += 8;
        }
        k0Var.S(i18);
        while (i17 < list.size()) {
            k0Var.F(Double.doubleToRawLongBits(((Double) list.get(i17)).doubleValue()));
            i17++;
        }
    }

    public static void E(int i16, List list, bc bcVar, boolean z16) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k0 k0Var = ((l0) bcVar).f26889a;
        int i17 = 0;
        if (!z16) {
            while (i17 < list.size()) {
                k0Var.H(i16, ((Integer) list.get(i17)).intValue());
                i17++;
            }
            return;
        }
        k0Var.Q(i16, 2);
        int iL = 0;
        for (int i18 = 0; i18 < list.size(); i18++) {
            iL += k0.l(((Integer) list.get(i18)).intValue());
        }
        k0Var.S(iL);
        while (i17 < list.size()) {
            k0Var.I(((Integer) list.get(i17)).intValue());
            i17++;
        }
    }

    public static void F(int i16, List list, bc bcVar, boolean z16) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k0 k0Var = ((l0) bcVar).f26889a;
        int i17 = 0;
        if (!z16) {
            while (i17 < list.size()) {
                k0Var.C(i16, ((Integer) list.get(i17)).intValue());
                i17++;
            }
            return;
        }
        k0Var.Q(i16, 2);
        int i18 = 0;
        for (int i19 = 0; i19 < list.size(); i19++) {
            ((Integer) list.get(i19)).intValue();
            Logger logger = k0.f26862b;
            i18 += 4;
        }
        k0Var.S(i18);
        while (i17 < list.size()) {
            k0Var.D(((Integer) list.get(i17)).intValue());
            i17++;
        }
    }

    public static void G(int i16, List list, bc bcVar, boolean z16) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k0 k0Var = ((l0) bcVar).f26889a;
        int i17 = 0;
        if (!z16) {
            while (i17 < list.size()) {
                k0Var.E(i16, ((Long) list.get(i17)).longValue());
                i17++;
            }
            return;
        }
        k0Var.Q(i16, 2);
        int i18 = 0;
        for (int i19 = 0; i19 < list.size(); i19++) {
            ((Long) list.get(i19)).longValue();
            Logger logger = k0.f26862b;
            i18 += 8;
        }
        k0Var.S(i18);
        while (i17 < list.size()) {
            k0Var.F(((Long) list.get(i17)).longValue());
            i17++;
        }
    }

    public static void H(int i16, List list, bc bcVar, boolean z16) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k0 k0Var = ((l0) bcVar).f26889a;
        int i17 = 0;
        if (!z16) {
            while (i17 < list.size()) {
                k0Var.G(i16, ((Float) list.get(i17)).floatValue());
                i17++;
            }
            return;
        }
        k0Var.Q(i16, 2);
        int i18 = 0;
        for (int i19 = 0; i19 < list.size(); i19++) {
            ((Float) list.get(i19)).floatValue();
            Logger logger = k0.f26862b;
            i18 += 4;
        }
        k0Var.S(i18);
        while (i17 < list.size()) {
            k0Var.D(Float.floatToRawIntBits(((Float) list.get(i17)).floatValue()));
            i17++;
        }
    }

    public static void I(int i16, List list, bc bcVar, q9 q9Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l0 l0Var = (l0) bcVar;
        l0Var.getClass();
        for (int i17 = 0; i17 < list.size(); i17++) {
            l0Var.h(i16, list.get(i17), q9Var);
        }
    }

    public static void J(int i16, List list, bc bcVar, boolean z16) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k0 k0Var = ((l0) bcVar).f26889a;
        int i17 = 0;
        if (!z16) {
            while (i17 < list.size()) {
                k0Var.H(i16, ((Integer) list.get(i17)).intValue());
                i17++;
            }
            return;
        }
        k0Var.Q(i16, 2);
        int iL = 0;
        for (int i18 = 0; i18 < list.size(); i18++) {
            iL += k0.l(((Integer) list.get(i18)).intValue());
        }
        k0Var.S(iL);
        while (i17 < list.size()) {
            k0Var.I(((Integer) list.get(i17)).intValue());
            i17++;
        }
    }

    public static void K(int i16, List list, bc bcVar, boolean z16) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k0 k0Var = ((l0) bcVar).f26889a;
        int i17 = 0;
        if (!z16) {
            while (i17 < list.size()) {
                k0Var.T(i16, ((Long) list.get(i17)).longValue());
                i17++;
            }
            return;
        }
        k0Var.Q(i16, 2);
        int iT = 0;
        for (int i18 = 0; i18 < list.size(); i18++) {
            iT += k0.t(((Long) list.get(i18)).longValue());
        }
        k0Var.S(iT);
        while (i17 < list.size()) {
            k0Var.U(((Long) list.get(i17)).longValue());
            i17++;
        }
    }

    public static void L(int i16, List list, bc bcVar, q9 q9Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l0 l0Var = (l0) bcVar;
        l0Var.getClass();
        for (int i17 = 0; i17 < list.size(); i17++) {
            l0Var.k(i16, list.get(i17), q9Var);
        }
    }

    public static void M(int i16, List list, bc bcVar, boolean z16) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k0 k0Var = ((l0) bcVar).f26889a;
        int i17 = 0;
        if (!z16) {
            while (i17 < list.size()) {
                k0Var.C(i16, ((Integer) list.get(i17)).intValue());
                i17++;
            }
            return;
        }
        k0Var.Q(i16, 2);
        int i18 = 0;
        for (int i19 = 0; i19 < list.size(); i19++) {
            ((Integer) list.get(i19)).intValue();
            Logger logger = k0.f26862b;
            i18 += 4;
        }
        k0Var.S(i18);
        while (i17 < list.size()) {
            k0Var.D(((Integer) list.get(i17)).intValue());
            i17++;
        }
    }

    public static void N(int i16, List list, bc bcVar, boolean z16) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k0 k0Var = ((l0) bcVar).f26889a;
        int i17 = 0;
        if (!z16) {
            while (i17 < list.size()) {
                k0Var.E(i16, ((Long) list.get(i17)).longValue());
                i17++;
            }
            return;
        }
        k0Var.Q(i16, 2);
        int i18 = 0;
        for (int i19 = 0; i19 < list.size(); i19++) {
            ((Long) list.get(i19)).longValue();
            Logger logger = k0.f26862b;
            i18 += 8;
        }
        k0Var.S(i18);
        while (i17 < list.size()) {
            k0Var.F(((Long) list.get(i17)).longValue());
            i17++;
        }
    }

    public static void O(int i16, List list, bc bcVar, boolean z16) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k0 k0Var = ((l0) bcVar).f26889a;
        int i17 = 0;
        if (!z16) {
            while (i17 < list.size()) {
                int iIntValue = ((Integer) list.get(i17)).intValue();
                k0Var.R(i16, (iIntValue >> 31) ^ (iIntValue << 1));
                i17++;
            }
            return;
        }
        k0Var.Q(i16, 2);
        int iR = 0;
        for (int i18 = 0; i18 < list.size(); i18++) {
            int iIntValue2 = ((Integer) list.get(i18)).intValue();
            iR += k0.r((iIntValue2 >> 31) ^ (iIntValue2 << 1));
        }
        k0Var.S(iR);
        while (i17 < list.size()) {
            int iIntValue3 = ((Integer) list.get(i17)).intValue();
            k0Var.S((iIntValue3 >> 31) ^ (iIntValue3 << 1));
            i17++;
        }
    }

    public static void P(int i16, List list, bc bcVar, boolean z16) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k0 k0Var = ((l0) bcVar).f26889a;
        int i17 = 0;
        if (!z16) {
            while (i17 < list.size()) {
                long jLongValue = ((Long) list.get(i17)).longValue();
                k0Var.T(i16, (jLongValue >> 63) ^ (jLongValue << 1));
                i17++;
            }
            return;
        }
        k0Var.Q(i16, 2);
        int iT = 0;
        for (int i18 = 0; i18 < list.size(); i18++) {
            long jLongValue2 = ((Long) list.get(i18)).longValue();
            iT += k0.t((jLongValue2 >> 63) ^ (jLongValue2 << 1));
        }
        k0Var.S(iT);
        while (i17 < list.size()) {
            long jLongValue3 = ((Long) list.get(i17)).longValue();
            k0Var.U((jLongValue3 >> 63) ^ (jLongValue3 << 1));
            i17++;
        }
    }

    public static void Q(int i16, List list, bc bcVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l0 l0Var = (l0) bcVar;
        l0Var.getClass();
        boolean z16 = list instanceof g7;
        k0 k0Var = l0Var.f26889a;
        int i17 = 0;
        if (!z16) {
            while (i17 < list.size()) {
                k0Var.O(i16, (String) list.get(i17));
                i17++;
            }
            return;
        }
        g7 g7Var = (g7) list;
        while (i17 < list.size()) {
            Object raw = g7Var.getRaw(i17);
            if (raw instanceof String) {
                k0Var.O(i16, (String) raw);
            } else {
                k0Var.z(i16, (y) raw);
            }
            i17++;
        }
    }

    public static void R(int i16, List list, bc bcVar, boolean z16) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k0 k0Var = ((l0) bcVar).f26889a;
        int i17 = 0;
        if (!z16) {
            while (i17 < list.size()) {
                k0Var.R(i16, ((Integer) list.get(i17)).intValue());
                i17++;
            }
            return;
        }
        k0Var.Q(i16, 2);
        int iR = 0;
        for (int i18 = 0; i18 < list.size(); i18++) {
            iR += k0.r(((Integer) list.get(i18)).intValue());
        }
        k0Var.S(iR);
        while (i17 < list.size()) {
            k0Var.S(((Integer) list.get(i17)).intValue());
            i17++;
        }
    }

    public static void S(int i16, List list, bc bcVar, boolean z16) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k0 k0Var = ((l0) bcVar).f26889a;
        int i17 = 0;
        if (!z16) {
            while (i17 < list.size()) {
                k0Var.T(i16, ((Long) list.get(i17)).longValue());
                i17++;
            }
            return;
        }
        k0Var.Q(i16, 2);
        int iT = 0;
        for (int i18 = 0; i18 < list.size(); i18++) {
            iT += k0.t(((Long) list.get(i18)).longValue());
        }
        k0Var.S(iT);
        while (i17 < list.size()) {
            k0Var.U(((Long) list.get(i17)).longValue());
            i17++;
        }
    }

    public static int a(int i16, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iP = size * k0.p(i16);
        for (int i17 = 0; i17 < list.size(); i17++) {
            iP += k0.d((y) list.get(i17));
        }
        return iP;
    }

    public static int b(int i16, List list, boolean z16) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iC = c(list);
        return z16 ? k0.p(i16) + k0.r(iC) + iC : iC + (size * k0.p(i16));
    }

    public static int c(List list) {
        int iL;
        int size = list.size();
        int i16 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof m6) {
            m6 m6Var = (m6) list;
            iL = 0;
            while (i16 < size) {
                iL += k0.l(m6Var.h(i16));
                i16++;
            }
        } else {
            iL = 0;
            while (i16 < size) {
                iL += k0.l(((Integer) list.get(i16)).intValue());
                i16++;
            }
        }
        return iL;
    }

    public static int d(int i16, List list, boolean z16) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (!z16) {
            return size * k0.g(i16, 0);
        }
        int i17 = size * 4;
        return k0.p(i16) + k0.r(i17) + i17;
    }

    public static int e(List list) {
        return list.size() * 4;
    }

    public static int f(int i16, List list, boolean z16) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (!z16) {
            return size * k0.h(i16, 0L);
        }
        int i17 = size * 8;
        return k0.p(i16) + k0.r(i17) + i17;
    }

    public static int g(List list) {
        return list.size() * 8;
    }

    public static int h(int i16, List list, boolean z16) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i17 = i(list);
        return z16 ? k0.p(i16) + k0.r(i17) + i17 : i17 + (size * k0.p(i16));
    }

    public static int i(List list) {
        int iL;
        int size = list.size();
        int i16 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof m6) {
            m6 m6Var = (m6) list;
            iL = 0;
            while (i16 < size) {
                iL += k0.l(m6Var.h(i16));
                i16++;
            }
        } else {
            iL = 0;
            while (i16 < size) {
                iL += k0.l(((Integer) list.get(i16)).intValue());
                i16++;
            }
        }
        return iL;
    }

    public static int j(int i16, List list, boolean z16) {
        if (list.size() == 0) {
            return 0;
        }
        int iK = k(list);
        return z16 ? k0.p(i16) + k0.r(iK) + iK : iK + (list.size() * k0.p(i16));
    }

    public static int k(List list) {
        int iT;
        int size = list.size();
        int i16 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof l7) {
            l7 l7Var = (l7) list;
            iT = 0;
            while (i16 < size) {
                l7Var.g(i16);
                iT += k0.t(l7Var.f26916e[i16]);
                i16++;
            }
        } else {
            iT = 0;
            while (i16 < size) {
                iT += k0.t(((Long) list.get(i16)).longValue());
                i16++;
            }
        }
        return iT;
    }

    public static int l(int i16, Object obj, q9 q9Var) {
        int iP = k0.p(i16);
        int serializedSize = ((f) ((o8) obj)).getSerializedSize(q9Var);
        return iP + k0.r(serializedSize) + serializedSize;
    }

    public static int m(int i16, List list, q9 q9Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iP = k0.p(i16) * size;
        for (int i17 = 0; i17 < size; i17++) {
            int serializedSize = ((f) ((o8) list.get(i17))).getSerializedSize(q9Var);
            iP += k0.r(serializedSize) + serializedSize;
        }
        return iP;
    }

    public static int n(int i16, List list, boolean z16) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iO = o(list);
        return z16 ? k0.p(i16) + k0.r(iO) + iO : iO + (size * k0.p(i16));
    }

    public static int o(List list) {
        int iR;
        int size = list.size();
        int i16 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof m6) {
            m6 m6Var = (m6) list;
            iR = 0;
            while (i16 < size) {
                int iH = m6Var.h(i16);
                iR += k0.r((iH >> 31) ^ (iH << 1));
                i16++;
            }
        } else {
            iR = 0;
            while (i16 < size) {
                int iIntValue = ((Integer) list.get(i16)).intValue();
                iR += k0.r((iIntValue >> 31) ^ (iIntValue << 1));
                i16++;
            }
        }
        return iR;
    }

    public static int p(int i16, List list, boolean z16) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iQ = q(list);
        return z16 ? k0.p(i16) + k0.r(iQ) + iQ : iQ + (size * k0.p(i16));
    }

    public static int q(List list) {
        int iT;
        int size = list.size();
        int i16 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof l7) {
            l7 l7Var = (l7) list;
            iT = 0;
            while (i16 < size) {
                l7Var.g(i16);
                long j16 = l7Var.f26916e[i16];
                iT += k0.t((j16 >> 63) ^ (j16 << 1));
                i16++;
            }
        } else {
            iT = 0;
            while (i16 < size) {
                long jLongValue = ((Long) list.get(i16)).longValue();
                iT += k0.t((jLongValue >> 63) ^ (jLongValue << 1));
                i16++;
            }
        }
        return iT;
    }

    public static int r(int i16, List list) {
        int size = list.size();
        int i17 = 0;
        if (size == 0) {
            return 0;
        }
        int iP = k0.p(i16) * size;
        if (list instanceof g7) {
            g7 g7Var = (g7) list;
            while (i17 < size) {
                Object raw = g7Var.getRaw(i17);
                iP += raw instanceof y ? k0.d((y) raw) : k0.o((String) raw);
                i17++;
            }
        } else {
            while (i17 < size) {
                Object obj = list.get(i17);
                iP += obj instanceof y ? k0.d((y) obj) : k0.o((String) obj);
                i17++;
            }
        }
        return iP;
    }

    public static int s(int i16, List list, boolean z16) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iT = t(list);
        return z16 ? k0.p(i16) + k0.r(iT) + iT : iT + (size * k0.p(i16));
    }

    public static int t(List list) {
        int iR;
        int size = list.size();
        int i16 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof m6) {
            m6 m6Var = (m6) list;
            iR = 0;
            while (i16 < size) {
                iR += k0.r(m6Var.h(i16));
                i16++;
            }
        } else {
            iR = 0;
            while (i16 < size) {
                iR += k0.r(((Integer) list.get(i16)).intValue());
                i16++;
            }
        }
        return iR;
    }

    public static int u(int i16, List list, boolean z16) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iV = v(list);
        return z16 ? k0.p(i16) + k0.r(iV) + iV : iV + (size * k0.p(i16));
    }

    public static int v(List list) {
        int iT;
        int size = list.size();
        int i16 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof l7) {
            l7 l7Var = (l7) list;
            iT = 0;
            while (i16 < size) {
                l7Var.g(i16);
                iT += k0.t(l7Var.f26916e[i16]);
                i16++;
            }
        } else {
            iT = 0;
            while (i16 < size) {
                iT += k0.t(((Long) list.get(i16)).longValue());
                i16++;
            }
        }
        return iT;
    }

    public static Object w(int i16, List list, r6 r6Var, Object obj, qa qaVar) {
        if (r6Var == null) {
            return obj;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i17 = 0;
            for (int i18 = 0; i18 < size; i18++) {
                int iIntValue = ((Integer) list.get(i18)).intValue();
                if (r6Var.isInRange(iIntValue)) {
                    if (i18 != i17) {
                        list.set(i17, Integer.valueOf(iIntValue));
                    }
                    i17++;
                } else {
                    obj = A(i16, iIntValue, obj, qaVar);
                }
            }
            if (i17 != size) {
                list.subList(i17, size).clear();
            }
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = ((Integer) it.next()).intValue();
                if (!r6Var.isInRange(iIntValue2)) {
                    obj = A(i16, iIntValue2, obj, qaVar);
                    it.remove();
                }
            }
        }
        return obj;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static qa x(boolean z16) {
        if (za.class == 0) {
            return null;
        }
        try {
            return (qa) za.class.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z16));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void y(qa qaVar, Object obj, Object obj2) {
        ((ya) qaVar).getClass();
        n5 n5Var = (n5) obj;
        xa xaVarC = n5Var.unknownFields;
        xa xaVar = ((n5) obj2).unknownFields;
        if (!xaVar.equals(xa.f27322f)) {
            xaVarC = xa.c(xaVarC, xaVar);
        }
        n5Var.unknownFields = xaVarC;
    }

    public static boolean z(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }
}
