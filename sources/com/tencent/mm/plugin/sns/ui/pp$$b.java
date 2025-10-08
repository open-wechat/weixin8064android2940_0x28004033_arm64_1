package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final /* synthetic */ class pp$$b implements o55.o {
    @Override // o55.o
    public final void onShow() {
        SnsMethodCalculate.markStartTimeMs("lambda$getPopupMenu$1", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        SnsMethodCalculate.markStartTimeMs("showPopup", "com.tencent.mm.plugin.sns.report.SnsMenuActionReporter");
        gx3.v0.f256928d = true;
        SnsMethodCalculate.markEndTimeMs("showPopup", "com.tencent.mm.plugin.sns.report.SnsMenuActionReporter");
        SnsMethodCalculate.markEndTimeMs("lambda$getPopupMenu$1", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
    }
}
