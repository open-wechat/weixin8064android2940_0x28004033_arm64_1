package vz0;

import com.tencent.mm.sdk.platformtools.e4;

/* loaded from: classes11.dex */
public abstract class m0 {

    /* renamed from: a */
    public static int f387256a = 0;

    /* renamed from: b */
    public static e4 f387257b = null;

    public static void a(l0 l0Var) {
        int iOrdinal = l0Var.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                f387256a = 0;
                if (f387257b == null) {
                    f387257b = new e4(new k0(), true);
                }
                f387257b.c(900000L, 900000L);
                return;
            }
            if (iOrdinal != 2) {
                return;
            }
        }
        e4 e4Var = f387257b;
        if (e4Var != null) {
            e4Var.d();
        }
        ((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d).f(36);
        f387256a = 0;
        f387257b = null;
    }
}
