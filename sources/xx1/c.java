package xx1;

import com.tencent.mm.plugin.expt.pageflow.l;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.m0;

/* loaded from: classes14.dex */
public abstract class c {
    public static void a(String str, int i16, long j16, m0 m0Var) {
        m0 m0Var2 = m0.MMActivity_Back2Front;
        m0 m0Var3 = m0.MMActivity_Front2Back;
        int i17 = m0Var == m0Var2 ? 7 : m0Var == m0Var3 ? 8 : -1;
        if (fx1.b.o() && !l.f94270m) {
            if (m0Var == m0Var2) {
                g0.INSTANCE.idkeyStat(932L, 91L, 1L, false);
            } else if (m0Var == m0Var3) {
                g0.INSTANCE.idkeyStat(932L, 92L, 1L, false);
            }
            m2.j("HABBYGE-MALI.HellFrontBackReport", "report \u5207\u6362-\u524d\u540e\u53f0(3): %d, %s \u672a\u767b\u5f55", Integer.valueOf(i17), str);
        }
        m2.j("HABBYGE-MALI.HellFrontBackReport", "report \u5207\u6362-\u524d\u540e\u53f0(3): %d, %s", Integer.valueOf(i17), str);
        l.da().sa(str, m0Var, i16, j16);
    }
}
