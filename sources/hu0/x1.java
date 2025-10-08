package hu0;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public abstract class x1 {
    public static String a(String str) {
        if (!x8.K0(str)) {
            for (int i16 = 0; i16 < str.length(); i16++) {
                char cCharAt = str.charAt(i16);
                if (!x8.y0(cCharAt) && !x8.O0(cCharAt)) {
                    return null;
                }
            }
        }
        return str;
    }

    public static String b(String str, long j16, String str2, String str3) {
        boolean z16 = x8.f182599a;
        if (x8.K0(a(str)) || x8.K0(str2) || j16 <= 0) {
            return null;
        }
        String strA = a(str3);
        if (strA == null) {
            strA = "";
        }
        String str4 = "a" + str + "_" + rj.k.g(((rg0.j1.a() ? nt0.w1.s() : "unknowuser") + "-" + str2).getBytes()).substring(0, 16) + "_" + j16;
        if (x8.K0(strA)) {
            return str4;
        }
        return str4 + "_" + strA;
    }
}
