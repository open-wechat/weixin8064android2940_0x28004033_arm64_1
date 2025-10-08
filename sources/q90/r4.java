package q90;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

@cv4.b
/* loaded from: classes4.dex */
public class r4 extends bv4.w implements r90.m4 {
    public cw3.d0 aa() {
        SnsMethodCalculate.markStartTimeMs("getISnsComment", "com.tencent.mm.feature.sns.SnsFactoryFeatureService");
        if (!rg0.j1.b().m()) {
            SnsMethodCalculate.markEndTimeMs("getISnsComment", "com.tencent.mm.feature.sns.SnsFactoryFeatureService");
            return null;
        }
        com.tencent.mm.plugin.sns.storage.r1 r1VarQb = com.tencent.mm.plugin.sns.model.l4.Qb();
        SnsMethodCalculate.markEndTimeMs("getISnsComment", "com.tencent.mm.feature.sns.SnsFactoryFeatureService");
        return r1VarQb;
    }
}
