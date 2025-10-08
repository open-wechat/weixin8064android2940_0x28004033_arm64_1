package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import nt0.kc;

/* loaded from: classes4.dex */
public final /* synthetic */ class r2$$a implements di5.l {
    @Override // di5.l
    public final Object invoke(Object obj) {
        jx3.o oVar = (jx3.o) obj;
        SnsMethodCalculate.markStartTimeMs("lambda$new$0", "com.tencent.mm.plugin.sns.model.NetSceneSnsPost");
        if (oVar.f284549e == 0) {
            oVar.f284551g = kc.c();
        }
        com.tencent.mm.plugin.sns.statistics.c0.f155083a.o(oVar);
        SnsMethodCalculate.markEndTimeMs("lambda$new$0", "com.tencent.mm.plugin.sns.model.NetSceneSnsPost");
        return null;
    }
}
