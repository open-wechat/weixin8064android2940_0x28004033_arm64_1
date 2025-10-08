package by1;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.a2;
import wq4.ks4;

/* loaded from: classes14.dex */
public abstract class b {
    public static h65.b a() {
        if (com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.c()) {
            m2.s("HABBYGE-MALI.BaseBizCollector", "BaseBizCollector, getCurPageFlowItem, doNotNeedSessionMonitor: TRUE", null);
            return null;
        }
        ks4 ks4VarE = cy1.c.e();
        if (ks4VarE == null) {
            m2.e("HABBYGE-MALI.BaseBizCollector", "BaseBizCollector, curSession is NULL", null);
            return null;
        }
        m2.j("HABBYGE-MALI.BaseBizCollector", "BaseBizCollector, curSession: %s", ks4VarE.f403407d);
        a2 a2VarG = jx1.c.d().g();
        if (a2VarG == null) {
            m2.e("HABBYGE-MALI.BaseBizCollector", "BaseBizCollector, curAR is NULL", null);
            return null;
        }
        h65.b bVarE = dy1.b.e(ks4VarE.f403407d, a2VarG.f394362d.f408147d);
        if (bVarE == null) {
            m2.e("HABBYGE-MALI.BaseBizCollector", "BaseBizCollector, getPageFlowItemOfCurSession is NULL", null);
            return null;
        }
        ((Integer) bVarE.a(1)).intValue();
        return bVarE;
    }
}
