package dg5;

import gg5.t0;
import gg5.w3;

/* loaded from: classes6.dex */
public abstract class e {
    public static void a(int i16, boolean z16, String str, int i17, String str2, String str3) {
        String str4 = "20250904," + i16 + "," + str + "," + (z16 ? 1 : 0) + "," + i17 + "," + str2 + "," + str3.replaceAll(",", " ");
        w3.f("KVReportForChildProcessException", "report:" + str4);
        t0.t(26120, str4);
    }
}
