package bv0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;

/* loaded from: classes6.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final String f18227a = vj0.b.D() + ".tmp";

    /* renamed from: b, reason: collision with root package name */
    public static long f18228b = 0;

    public static boolean a() {
        r6 r6Var = new r6(f18227a);
        try {
            if (r6Var.m() && !r6Var.x()) {
                b(r6Var, true);
            }
            return true;
        } catch (Exception unused) {
            m2.e("MicroMsg.imageloader.ImageTmpFilehUtils", "[cpan] clean tmp file path exception.", null);
            return false;
        }
    }

    public static void b(r6 r6Var, boolean z16) {
        if (r6Var != null && r6Var.m() && r6Var.w()) {
            r6[] r6VarArrE = r6Var.E();
            if (r6VarArrE != null && r6VarArrE.length > 0) {
                for (r6 r6Var2 : r6VarArrE) {
                    if (r6Var2 != null && r6Var2.m()) {
                        if (!r6Var2.x()) {
                            if ((System.currentTimeMillis() - r6Var2.y() >= 259200000) && z16) {
                                b(r6Var2, false);
                            }
                        } else if (r6Var2.x() && r6Var2.m()) {
                            r6Var2.l();
                        }
                    }
                }
            }
            r6Var.l();
        }
    }
}
