package fk;

import com.eclipsesource.mmv8.V8;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public abstract class r3 {

    /* renamed from: a */
    public static int f230100a = -1;

    /* renamed from: b */
    public static int f230101b = -1;

    /* renamed from: c */
    public static q3 f230102c;

    public static int a(String str, String str2, int i16) {
        String str3 = str2 + "=";
        if (str.indexOf(str3) >= 0) {
            return x8.O(str.replaceFirst(str3, ""), i16);
        }
        return Integer.MIN_VALUE;
    }

    public static void b() {
        String flags = V8.getFlags();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.V8GCReporter", "initV8GCSpaceSizeFromFlags : %s", flags);
        if (x8.K0(flags)) {
            f230100a = 1;
            f230101b = 8;
            return;
        }
        String[] strArrSplit = flags.split(" ", -1);
        for (int i16 = 0; i16 < strArrSplit.length; i16++) {
            int iA = a(strArrSplit[i16], "--min_semi_space_size", 1);
            if (iA != Integer.MIN_VALUE) {
                f230100a = iA;
            } else {
                int iA2 = a(strArrSplit[i16], "--max_semi_space_size", 8);
                if (iA2 != Integer.MIN_VALUE) {
                    f230101b = iA2;
                }
            }
        }
    }

    public static void c(int i16, long j16, int i17, String str, int i18, int i19, int i26) {
        if (f230102c != null) {
            Object[] objArr = new Object[9];
            objArr[0] = Integer.valueOf(i16);
            objArr[1] = Long.valueOf(j16);
            int i27 = f230100a;
            if (i27 <= 0) {
                b();
                i27 = f230100a;
            }
            objArr[2] = Integer.valueOf(i27);
            int i28 = f230101b;
            if (i28 <= 0) {
                b();
                i28 = f230101b;
            }
            objArr[3] = Integer.valueOf(i28);
            objArr[4] = Integer.valueOf(i17);
            objArr[5] = str;
            objArr[6] = Integer.valueOf(i18);
            objArr[7] = Integer.valueOf(i19);
            objArr[8] = Integer.valueOf(i26);
            String str2 = String.format("%d,%d,%d,%d,%d,%s,%d,%d,%d", objArr);
            ((com.tencent.mm.plugin.appbrand.jsruntime.m0) f230102c).getClass();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(17693, str2);
        }
    }
}
