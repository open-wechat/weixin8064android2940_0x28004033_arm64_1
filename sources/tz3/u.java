package tz3;

import com.tencent.mm.plugin.sns.model.d7;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.q84;

/* loaded from: classes4.dex */
public final class u {
    public u(kotlin.jvm.internal.i iVar) {
    }

    public final t64.k a(nz3.p pVar, q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("createResourceDownloader", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleResourceHelper$Companion");
        s sVarA = s.f368389k.a(q84Var);
        int i16 = pVar.m1().CreateTime;
        String strC1 = pVar.c1();
        SnsMethodCalculate.markStartTimeMs("getLegacyPlayerReporter", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter");
        SnsMethodCalculate.markEndTimeMs("getLegacyPlayerReporter", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter");
        n04.a0 a0Var = new n04.a0(q84Var, i16, strC1, sVarA.f368392b, sVarA);
        if (d7.a()) {
            a0Var.o(true);
            a0Var.n(30);
        } else {
            a0Var.o(false);
            a0Var.n(31);
        }
        t64.k kVar = new t64.k(a0Var);
        SnsMethodCalculate.markStartTimeMs("getTpReporter", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter");
        SnsMethodCalculate.markEndTimeMs("getTpReporter", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter");
        kVar.b(sVarA.f368391a);
        SnsMethodCalculate.markStartTimeMs("getLegacyPlayerReporter", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter");
        SnsMethodCalculate.markEndTimeMs("getLegacyPlayerReporter", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter");
        kVar.b(sVarA.f368392b);
        SnsMethodCalculate.markEndTimeMs("createResourceDownloader", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleResourceHelper$Companion");
        return kVar;
    }
}
