package com.tencent.mm.plugin.sns.ui;

import android.widget.PopupWindow;
import com.tencent.mm.autogen.mmdata.rpt.WCMomentsMenuActionReportStruct;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final /* synthetic */ class pp$$a implements PopupWindow.OnDismissListener {
    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        SnsMethodCalculate.markStartTimeMs("lambda$getPopupMenu$0", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        SnsMethodCalculate.markStartTimeMs("dismissPopup", "com.tencent.mm.plugin.sns.report.SnsMenuActionReporter");
        if (gx3.v0.f256928d) {
            WCMomentsMenuActionReportStruct wCMomentsMenuActionReportStruct = new WCMomentsMenuActionReportStruct();
            wCMomentsMenuActionReportStruct.f59143d = gx3.v0.f256926b;
            wCMomentsMenuActionReportStruct.f59145f = 1;
            wCMomentsMenuActionReportStruct.k();
        }
        gx3.v0.f256928d = false;
        SnsMethodCalculate.markEndTimeMs("dismissPopup", "com.tencent.mm.plugin.sns.report.SnsMenuActionReporter");
        SnsMethodCalculate.markEndTimeMs("lambda$getPopupMenu$0", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
    }
}
