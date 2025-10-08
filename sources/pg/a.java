package pg;

import com.tencent.mm.sdk.platformtools.x8;
import iw1.c0;
import iw1.d0;

/* loaded from: classes11.dex */
public abstract class a {
    public static int a(d0 d0Var, int i16) {
        return x8.O(qy1.d.g().j(d0Var.name(), String.valueOf(i16), false, true), i16);
    }

    public static int b(String str, int i16) {
        return x8.O(qy1.d.g().j(str, String.valueOf(i16), false, true), i16);
    }

    public static long c(c0 c0Var, long j16) {
        return x8.U(qy1.d.g().j(c0Var.name(), String.valueOf(j16), false, true), j16);
    }

    public static long d(d0 d0Var, long j16) {
        return x8.U(qy1.d.g().j(d0Var.name(), String.valueOf(j16), false, true), j16);
    }

    public static long e(String str, long j16) {
        return x8.U(qy1.d.g().j(str, String.valueOf(j16), false, true), j16);
    }

    public static boolean f(c0 c0Var, boolean z16) {
        return x8.O(qy1.d.g().j(c0Var.name(), String.valueOf(z16 ? 1 : 0), false, true), z16 ? 1 : 0) != 0;
    }

    public static boolean g(d0 d0Var, boolean z16) {
        return x8.O(qy1.d.g().j(d0Var.name(), String.valueOf(z16 ? 1 : 0), false, true), z16 ? 1 : 0) != 0;
    }

    public static boolean h(d0 d0Var, boolean z16, boolean z17) {
        return x8.O(qy1.d.g().j(d0Var.name(), String.valueOf(z16 ? 1 : 0), false, z17), z16 ? 1 : 0) != 0;
    }

    public static boolean i(String str, boolean z16) {
        return x8.O(qy1.d.g().j(str, String.valueOf(z16 ? 1 : 0), false, true), z16 ? 1 : 0) != 0;
    }
}
