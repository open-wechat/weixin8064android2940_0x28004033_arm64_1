package es2;

import com.tencent.mars.smc.IDKey;
import java.util.ArrayList;
import rg0.j1;
import tq4.lf;

/* loaded from: classes9.dex */
public abstract class p {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f223685a = {8, 9, 10, 11, 12, 14, 19, 20, 21, 22, 24, 25, 26, 15, 28, 29};

    /* renamed from: b, reason: collision with root package name */
    public static final o f223686b = new o();

    /* renamed from: c, reason: collision with root package name */
    public static long f223687c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static long f223688d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static String f223689e = "";

    public static final void a(ArrayList arrayList, int i16, int i17, int i18) {
        IDKey iDKey = new IDKey();
        iDKey.SetID(i16);
        iDKey.SetKey(i17);
        iDKey.SetValue(i18);
        arrayList.add(iDKey);
    }

    public static String b() {
        String str = f223689e;
        if (str == null || "".equals(str)) {
            f223689e = "" + System.currentTimeMillis();
        }
        return f223689e;
    }

    public static String c(long j16) {
        if (j16 == 0) {
            return "0";
        }
        if (j16 > 0) {
            return Long.toString(j16, 10);
        }
        char[] cArr = new char[64];
        long j17 = (j16 >>> 1) / 5;
        long j18 = 10;
        int i16 = 63;
        cArr[63] = Character.forDigit((int) (j16 - (j17 * j18)), 10);
        while (j17 > 0) {
            i16--;
            cArr[i16] = Character.forDigit((int) (j17 % j18), 10);
            j17 /= j18;
        }
        return new String(cArr, i16, 64 - i16);
    }

    public static void d(int i16) {
        IDKey iDKey = new IDKey();
        iDKey.SetID(146);
        iDKey.SetKey(0);
        iDKey.SetValue(1L);
        ArrayList arrayList = new ArrayList();
        arrayList.add(iDKey);
        if (i16 != 1) {
            IDKey iDKey2 = new IDKey();
            iDKey2.SetID(146);
            iDKey2.SetKey(2);
            iDKey2.SetValue(1L);
            arrayList.add(iDKey2);
            IDKey iDKey3 = new IDKey();
            iDKey3.SetID(146);
            iDKey3.SetKey(i16);
            iDKey3.SetValue(1L);
            arrayList.add(iDKey3);
        } else {
            IDKey iDKey4 = new IDKey();
            iDKey4.SetID(146);
            iDKey4.SetKey(1);
            iDKey4.SetValue(1L);
            arrayList.add(iDKey4);
        }
        ql3.f.INSTANCE.b(arrayList, false);
    }

    public static void e(int i16, long j16) {
        if (i16 > 0) {
            int i17 = ((i16 - 1) * 2) + 1;
            ArrayList arrayList = new ArrayList();
            IDKey iDKey = new IDKey();
            iDKey.SetID(601);
            iDKey.SetKey(i17);
            iDKey.SetValue((int) j16);
            arrayList.add(iDKey);
            IDKey iDKey2 = new IDKey();
            iDKey2.SetID(601);
            iDKey2.SetKey(i17 + 1);
            iDKey2.SetValue(1L);
            arrayList.add(iDKey2);
            ql3.f.INSTANCE.b(arrayList, false);
        }
    }

    public static void f(int i16, long j16) {
        if (i16 > 0) {
            int i17 = ((i16 - 1) * 4) + 1;
            ArrayList arrayList = new ArrayList();
            IDKey iDKey = new IDKey();
            iDKey.SetID(602);
            iDKey.SetKey(i17);
            iDKey.SetValue(1L);
            arrayList.add(iDKey);
            if (j16 <= 100) {
                IDKey iDKey2 = new IDKey();
                iDKey2.SetID(602);
                iDKey2.SetKey(i17 + 1);
                iDKey2.SetValue(1L);
                arrayList.add(iDKey2);
            } else if (j16 <= 500) {
                IDKey iDKey3 = new IDKey();
                iDKey3.SetID(602);
                iDKey3.SetKey(i17 + 2);
                iDKey3.SetValue(1L);
                arrayList.add(iDKey3);
            } else {
                IDKey iDKey4 = new IDKey();
                iDKey4.SetID(602);
                iDKey4.SetKey(i17 + 3);
                iDKey4.SetValue(1L);
                arrayList.add(iDKey4);
            }
            ql3.f.INSTANCE.b(arrayList, false);
        }
    }

    public static final void g(int i16, long j16, long j17) {
        boolean z16;
        int[] iArr = f223685a;
        int i17 = 0;
        while (true) {
            if (i17 >= 16) {
                z16 = false;
                break;
            } else {
                if (i16 == iArr[i17]) {
                    z16 = true;
                    break;
                }
                i17++;
            }
        }
        if (z16) {
            long jLongValue = new rj.v(j1.b().h()).longValue();
            if (lf.f366627h) {
                if (jLongValue % 100 != 1) {
                    return;
                }
            } else if (lf.f366629j && jLongValue % 10 != 1) {
                return;
            }
            Object[] objArr = new Object[11];
            objArr[0] = 0;
            objArr[1] = Integer.valueOf(i16);
            objArr[2] = Long.valueOf(j16);
            objArr[3] = 0;
            o oVar = f223686b;
            objArr[4] = Integer.valueOf(oVar.f223680a >= 1536 ? 1 : 0);
            objArr[5] = Long.valueOf(oVar.f223680a);
            objArr[6] = Long.valueOf(oVar.f223681b);
            objArr[7] = Long.valueOf(oVar.f223682c);
            objArr[8] = Long.valueOf(oVar.f223683d);
            objArr[9] = Long.valueOf(oVar.f223684e);
            objArr[10] = Long.valueOf(j17);
            ql3.f.INSTANCE.kvStat(14175, String.format("%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", objArr));
        }
    }
}
