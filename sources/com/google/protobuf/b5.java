package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/* loaded from: classes14.dex */
public final class b5 {

    /* renamed from: d */
    public static final b5 f26536d;

    /* renamed from: a */
    public final ba f26537a;

    /* renamed from: b */
    public boolean f26538b;

    /* renamed from: c */
    public boolean f26539c;

    static {
        int i16 = ba.f26545m;
        b5 b5Var = new b5(new u9(0));
        b5Var.s();
        f26536d = b5Var;
    }

    public b5() {
        int i16 = ba.f26545m;
        this.f26537a = new u9(16);
    }

    public static ba c(ba baVar, boolean z16) {
        int i16 = ba.f26545m;
        u9 u9Var = new u9(16);
        for (int i17 = 0; i17 < baVar.d(); i17++) {
            d(u9Var, baVar.c(i17), z16);
        }
        Iterator it = baVar.e().iterator();
        while (it.hasNext()) {
            d(u9Var, (Map.Entry) it.next(), z16);
        }
        return u9Var;
    }

    public static void d(Map map, Map.Entry entry, boolean z16) {
        a5 a5Var = (a5) entry.getKey();
        Object value = entry.getValue();
        if (value instanceof d7) {
            map.put(a5Var, ((d7) value).a());
        } else if (z16 && (value instanceof List)) {
            map.put(a5Var, new ArrayList((List) value));
        } else {
            map.put(a5Var, value);
        }
    }

    public static Object e(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    public static int f(ub ubVar, int i16, Object obj) {
        int iP = k0.p(i16);
        if (ubVar == ub.f27208g) {
            iP *= 2;
        }
        return iP + g(ubVar, obj);
    }

    public static int g(ub ubVar, Object obj) {
        switch (ubVar.ordinal()) {
            case 0:
                ((Double) obj).doubleValue();
                Logger logger = k0.f26862b;
                return 8;
            case 1:
                ((Float) obj).floatValue();
                Logger logger2 = k0.f26862b;
                return 4;
            case 2:
                return k0.t(((Long) obj).longValue());
            case 3:
                return k0.t(((Long) obj).longValue());
            case 4:
                return k0.l(((Integer) obj).intValue());
            case 5:
                ((Long) obj).longValue();
                Logger logger3 = k0.f26862b;
                return 8;
            case 6:
                ((Integer) obj).intValue();
                Logger logger4 = k0.f26862b;
                return 4;
            case 7:
                ((Boolean) obj).booleanValue();
                Logger logger5 = k0.f26862b;
                return 1;
            case 8:
                return obj instanceof y ? k0.d((y) obj) : k0.o((String) obj);
            case 9:
                Logger logger6 = k0.f26862b;
                return ((o8) obj).getSerializedSize();
            case 10:
                Logger logger7 = k0.f26862b;
                int serializedSize = ((o8) obj).getSerializedSize();
                return k0.r(serializedSize) + serializedSize;
            case 11:
                if (obj instanceof y) {
                    return k0.d((y) obj);
                }
                Logger logger8 = k0.f26862b;
                int length = ((byte[]) obj).length;
                return k0.r(length) + length;
            case 12:
                return k0.r(((Integer) obj).intValue());
            case 13:
                return obj instanceof p6 ? k0.l(((p6) obj).getNumber()) : k0.l(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).intValue();
                Logger logger9 = k0.f26862b;
                return 4;
            case 15:
                ((Long) obj).longValue();
                Logger logger10 = k0.f26862b;
                return 8;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                return k0.r((iIntValue >> 31) ^ (iIntValue << 1));
            case 17:
                long jLongValue = ((Long) obj).longValue();
                return k0.t((jLongValue >> 63) ^ (jLongValue << 1));
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int h(a5 a5Var, Object obj) {
        ub ubVarK = a5Var.K();
        int number = a5Var.getNumber();
        if (!a5Var.l1()) {
            return f(ubVarK, number, obj);
        }
        int iF = 0;
        if (a5Var.J1()) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iF += g(ubVarK, it.next());
            }
            return k0.p(number) + iF + k0.r(iF);
        }
        Iterator it5 = ((List) obj).iterator();
        while (it5.hasNext()) {
            iF += f(ubVarK, number, it5.next());
        }
        return iF;
    }

    public static boolean p(Map.Entry entry) {
        a5 a5Var = (a5) entry.getKey();
        if (a5Var.s0() == vb.MESSAGE) {
            if (a5Var.l1()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (!((o8) it.next()).isInitialized()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (!(value instanceof o8)) {
                    if (value instanceof d7) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                if (!((o8) value).isInitialized()) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean q(ub ubVar, Object obj) {
        Charset charset = w6.f27264a;
        obj.getClass();
        switch (ubVar.f27213d) {
            case BYTE_STRING:
                if (!(obj instanceof y) && !(obj instanceof byte[])) {
                    break;
                }
                break;
            case ENUM:
                if (!(obj instanceof Integer) && !(obj instanceof p6)) {
                    break;
                }
                break;
            case MESSAGE:
                if (!(obj instanceof o8) && !(obj instanceof d7)) {
                    break;
                }
                break;
        }
        return false;
    }

    public static void w(k0 k0Var, ub ubVar, int i16, Object obj) {
        if (ubVar != ub.f27208g) {
            k0Var.Q(i16, ubVar.f27214e);
            x(k0Var, ubVar, obj);
        } else {
            k0Var.Q(i16, 3);
            ((o8) obj).writeTo(k0Var);
            k0Var.Q(i16, 4);
        }
    }

    public static void x(k0 k0Var, ub ubVar, Object obj) {
        switch (ubVar.ordinal()) {
            case 0:
                double dDoubleValue = ((Double) obj).doubleValue();
                k0Var.getClass();
                k0Var.F(Double.doubleToRawLongBits(dDoubleValue));
                break;
            case 1:
                float fFloatValue = ((Float) obj).floatValue();
                k0Var.getClass();
                k0Var.D(Float.floatToRawIntBits(fFloatValue));
                break;
            case 2:
                k0Var.U(((Long) obj).longValue());
                break;
            case 3:
                k0Var.U(((Long) obj).longValue());
                break;
            case 4:
                k0Var.I(((Integer) obj).intValue());
                break;
            case 5:
                k0Var.F(((Long) obj).longValue());
                break;
            case 6:
                k0Var.D(((Integer) obj).intValue());
                break;
            case 7:
                k0Var.w(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof y)) {
                    k0Var.P((String) obj);
                    break;
                } else {
                    k0Var.A((y) obj);
                    break;
                }
            case 9:
                k0Var.getClass();
                ((o8) obj).writeTo(k0Var);
                break;
            case 10:
                k0Var.L((o8) obj);
                break;
            case 11:
                if (!(obj instanceof y)) {
                    byte[] bArr = (byte[]) obj;
                    k0Var.getClass();
                    k0Var.y(bArr, 0, bArr.length);
                    break;
                } else {
                    k0Var.A((y) obj);
                    break;
                }
            case 12:
                k0Var.S(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof p6)) {
                    k0Var.I(((Integer) obj).intValue());
                    break;
                } else {
                    k0Var.I(((p6) obj).getNumber());
                    break;
                }
            case 14:
                k0Var.D(((Integer) obj).intValue());
                break;
            case 15:
                k0Var.F(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                k0Var.S((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                k0Var.U((jLongValue >> 63) ^ (jLongValue << 1));
                break;
        }
    }

    public static void y(a5 a5Var, Object obj, k0 k0Var) {
        ub ubVarK = a5Var.K();
        int number = a5Var.getNumber();
        if (!a5Var.l1()) {
            if (obj instanceof d7) {
                w(k0Var, ubVarK, number, ((d7) obj).a());
                return;
            } else {
                w(k0Var, ubVarK, number, obj);
                return;
            }
        }
        List list = (List) obj;
        if (!a5Var.J1()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                w(k0Var, ubVarK, number, it.next());
            }
            return;
        }
        k0Var.Q(number, 2);
        Iterator it5 = list.iterator();
        int iG = 0;
        while (it5.hasNext()) {
            iG += g(ubVarK, it5.next());
        }
        k0Var.S(iG);
        Iterator it6 = list.iterator();
        while (it6.hasNext()) {
            x(k0Var, ubVarK, it6.next());
        }
    }

    public void a(a5 a5Var, Object obj) {
        List arrayList;
        if (!a5Var.l1()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        if (!q(a5Var.K(), obj)) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
        Object objJ = j(a5Var);
        if (objJ == null) {
            arrayList = new ArrayList();
            this.f26537a.h(a5Var, arrayList);
        } else {
            arrayList = (List) objJ;
        }
        arrayList.add(obj);
    }

    /* renamed from: b */
    public b5 clone() {
        ba baVar;
        b5 b5Var = new b5();
        int i16 = 0;
        while (true) {
            baVar = this.f26537a;
            if (i16 >= baVar.d()) {
                break;
            }
            Map.Entry entryC = baVar.c(i16);
            b5Var.v((a5) entryC.getKey(), entryC.getValue());
            i16++;
        }
        for (Map.Entry entry : baVar.e()) {
            b5Var.v((a5) entry.getKey(), entry.getValue());
        }
        b5Var.f26539c = this.f26539c;
        return b5Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b5) {
            return this.f26537a.equals(((b5) obj).f26537a);
        }
        return false;
    }

    public int hashCode() {
        return this.f26537a.hashCode();
    }

    public Map i() {
        boolean z16 = this.f26539c;
        ba baVar = this.f26537a;
        if (!z16) {
            return baVar.f26549g ? baVar : Collections.unmodifiableMap(baVar);
        }
        ba baVarC = c(baVar, false);
        if (baVar.f26549g) {
            baVarC.g();
        }
        return baVarC;
    }

    public Object j(a5 a5Var) {
        Object obj = this.f26537a.get(a5Var);
        return obj instanceof d7 ? ((d7) obj).a() : obj;
    }

    public int k() {
        ba baVar;
        int i16 = 0;
        int iL = 0;
        while (true) {
            baVar = this.f26537a;
            if (i16 >= baVar.d()) {
                break;
            }
            iL += l(baVar.c(i16));
            i16++;
        }
        Iterator it = baVar.e().iterator();
        while (it.hasNext()) {
            iL += l((Map.Entry) it.next());
        }
        return iL;
    }

    public final int l(Map.Entry entry) {
        a5 a5Var = (a5) entry.getKey();
        Object value = entry.getValue();
        if (a5Var.s0() != vb.MESSAGE || a5Var.l1() || a5Var.J1()) {
            return h(a5Var, value);
        }
        return (k0.p(1) * 2) + k0.q(2, ((a5) entry.getKey()).getNumber()) + k0.n(3, (o8) value);
    }

    public int m() {
        ba baVar;
        int i16 = 0;
        int iH = 0;
        while (true) {
            baVar = this.f26537a;
            if (i16 >= baVar.d()) {
                break;
            }
            Map.Entry entryC = baVar.c(i16);
            iH += h((a5) entryC.getKey(), entryC.getValue());
            i16++;
        }
        for (Map.Entry entry : baVar.e()) {
            iH += h((a5) entry.getKey(), entry.getValue());
        }
        return iH;
    }

    public boolean n(a5 a5Var) {
        if (a5Var.l1()) {
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }
        return this.f26537a.get(a5Var) != null;
    }

    public boolean o() {
        int i16 = 0;
        while (true) {
            ba baVar = this.f26537a;
            if (i16 >= baVar.d()) {
                Iterator it = baVar.e().iterator();
                while (it.hasNext()) {
                    if (!p((Map.Entry) it.next())) {
                        return false;
                    }
                }
                return true;
            }
            if (!p(baVar.c(i16))) {
                return false;
            }
            i16++;
        }
    }

    public Iterator r() {
        boolean z16 = this.f26539c;
        ba baVar = this.f26537a;
        return z16 ? new c7(baVar.entrySet().iterator()) : baVar.entrySet().iterator();
    }

    public void s() {
        if (this.f26538b) {
            return;
        }
        this.f26537a.g();
        this.f26538b = true;
    }

    public void t(b5 b5Var) {
        ba baVar;
        int i16 = 0;
        while (true) {
            int iD = b5Var.f26537a.d();
            baVar = b5Var.f26537a;
            if (i16 >= iD) {
                break;
            }
            u(baVar.c(i16));
            i16++;
        }
        Iterator it = baVar.e().iterator();
        while (it.hasNext()) {
            u((Map.Entry) it.next());
        }
    }

    public final void u(Map.Entry entry) {
        a5 a5Var = (a5) entry.getKey();
        Object value = entry.getValue();
        if (value instanceof d7) {
            value = ((d7) value).a();
        }
        boolean zL1 = a5Var.l1();
        ba baVar = this.f26537a;
        if (zL1) {
            Object objJ = j(a5Var);
            if (objJ == null) {
                objJ = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objJ).add(e(it.next()));
            }
            baVar.h(a5Var, objJ);
            return;
        }
        if (a5Var.s0() != vb.MESSAGE) {
            baVar.h(a5Var, e(value));
            return;
        }
        Object objJ2 = j(a5Var);
        if (objJ2 == null) {
            baVar.h(a5Var, e(value));
        } else {
            baVar.h(a5Var, a5Var.f(((o8) objJ2).toBuilder(), (o8) value).build());
        }
    }

    public void v(a5 a5Var, Object obj) {
        if (a5Var.l1()) {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (!q(a5Var.K(), it.next())) {
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
            }
            obj = arrayList;
        } else if (!q(a5Var.K(), obj)) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
        this.f26537a.h(a5Var, obj);
    }

    public final void z(Map.Entry entry, k0 k0Var) {
        a5 a5Var = (a5) entry.getKey();
        if (a5Var.s0() != vb.MESSAGE || a5Var.l1() || a5Var.J1()) {
            y(a5Var, entry.getValue(), k0Var);
            return;
        }
        Object value = entry.getValue();
        if (value instanceof d7) {
            value = ((d7) value).a();
        }
        k0Var.M(((a5) entry.getKey()).getNumber(), (o8) value);
    }

    public b5(ba baVar) {
        this.f26537a = baVar;
        s();
    }
}
