package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class cq implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsTimeLineUI f158324d;

    public cq(SnsTimeLineUI snsTimeLineUI) {
        this.f158324d = snsTimeLineUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$1");
        SnsTimeLineUI snsTimeLineUI = this.f158324d;
        fy3.z zVarM6 = SnsTimeLineUI.M6(snsTimeLineUI);
        if (zVarM6 != null) {
            if (com.tencent.mm.plugin.sns.model.l4.Nc().f154309q == 1) {
                long jH = zVarM6.h(true);
                SnsMethodCalculate.markStartTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                snsTimeLineUI.f157695l1 = jH;
                SnsMethodCalculate.markEndTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            }
            zVarM6.k().p();
            zVarM6.k().notifyVendingDataChange();
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$1");
    }
}
