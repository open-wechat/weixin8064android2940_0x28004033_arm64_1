package sx0;

import bv4.n0;
import gl.n8;
import mx0.y;
import nx0.g0;
import ox0.t1;
import rd5.t0;

/* loaded from: classes7.dex */
public abstract class f {
    public static final void a(String str, int i16, int i17) {
        if (str == null || str.length() == 0) {
            return;
        }
        ((t0) t0.f344539d).a(new b(str, i16, i17, System.currentTimeMillis()));
    }

    public static final void b(g0 g0Var, int i16, int i17, long j16) {
        if (g0Var == null) {
            return;
        }
        if (j16 == 0) {
            j16 = System.currentTimeMillis();
        }
        long j17 = j16;
        ((t0) t0.f344539d).a(new c(g0Var, i16, i17, j17));
    }

    public static /* synthetic */ void c(g0 g0Var, int i16, int i17, long j16, int i18, Object obj) {
        if ((i18 & 4) != 0) {
            i17 = 0;
        }
        if ((i18 & 8) != 0) {
            j16 = 0;
        }
        b(g0Var, i16, i17, j16);
    }

    public static final void d(int i16) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23393, "", "", "", "", Integer.valueOf(i16), 0, 0, "", "", Long.valueOf(System.currentTimeMillis()), 0);
    }

    public static final void e(String str, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        n8 n8VarGa = ((t1) ((y) n0.c(y.class))).ga(str);
        if (n8VarGa == null) {
            return;
        }
        ((t0) t0.f344539d).a(new d(str2, (g0) n8VarGa, jCurrentTimeMillis));
    }
}
