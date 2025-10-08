package qo4;

import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import q90.r4;
import r90.m4;

/* loaded from: classes4.dex */
public abstract class u1 {
    public static cw3.e0 a() {
        ((r4) ((m4) bv4.n0.c(m4.class))).getClass();
        SnsMethodCalculate.markStartTimeMs("getSnsCoverStg", "com.tencent.mm.feature.sns.SnsFactoryFeatureService");
        if (!rg0.j1.b().m()) {
            SnsMethodCalculate.markEndTimeMs("getSnsCoverStg", "com.tencent.mm.feature.sns.SnsFactoryFeatureService");
            return null;
        }
        com.tencent.mm.plugin.sns.storage.v1 v1VarRb = l4.Rb();
        SnsMethodCalculate.markEndTimeMs("getSnsCoverStg", "com.tencent.mm.feature.sns.SnsFactoryFeatureService");
        return v1VarRb;
    }

    public static cw3.l0 b() {
        ((r4) ((m4) bv4.n0.c(m4.class))).getClass();
        SnsMethodCalculate.markStartTimeMs("getSnsSyncListener", "com.tencent.mm.feature.sns.SnsFactoryFeatureService");
        if (!rg0.j1.b().m()) {
            SnsMethodCalculate.markEndTimeMs("getSnsSyncListener", "com.tencent.mm.feature.sns.SnsFactoryFeatureService");
            return null;
        }
        cw3.l0 l0Var = (cw3.l0) bv4.n0.c(l4.class);
        SnsMethodCalculate.markEndTimeMs("getSnsSyncListener", "com.tencent.mm.feature.sns.SnsFactoryFeatureService");
        return l0Var;
    }
}
