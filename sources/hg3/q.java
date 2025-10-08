package hg3;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.storage.d3;

/* loaded from: classes7.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public static final q f261494a = new q();

    public final void a(d3 d3Var, int i16, int i17, long j16, String str) {
        int i18 = (!(d3Var != null && d3Var.u2()) || ((int) d3Var.f61774x2) <= 0) ? 0 : 1;
        String strH1 = d3Var != null ? d3Var.h1() : null;
        if (strH1 == null) {
            strH1 = "";
        }
        g0.INSTANCE.c(21647, strH1, 2, Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Long.valueOf(j16), str, Long.valueOf(System.currentTimeMillis()));
    }

    public final void b(d3 d3Var, int i16, int i17, long j16, String str) {
        int i18 = 0;
        if ((d3Var != null && d3Var.u2()) && ((int) d3Var.f61774x2) > 0) {
            i18 = 1;
        }
        String strH1 = d3Var != null ? d3Var.h1() : null;
        if (strH1 == null) {
            strH1 = "";
        }
        g0.INSTANCE.c(21647, strH1, 1, Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Long.valueOf(j16), str, Long.valueOf(System.currentTimeMillis()));
    }
}
