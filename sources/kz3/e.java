package kz3;

import android.widget.PopupWindow;
import com.tencent.mm.autogen.mmdata.rpt.WCMomentsMenuActionReportStruct;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class e implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public static final e f294693d = new e();

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        SnsMethodCalculate.markStartTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick$register$4");
        SnsMethodCalculate.markStartTimeMs("dismissPopup", "com.tencent.mm.plugin.sns.report.SnsMenuActionReporter");
        if (gx3.v0.f256928d) {
            WCMomentsMenuActionReportStruct wCMomentsMenuActionReportStruct = new WCMomentsMenuActionReportStruct();
            wCMomentsMenuActionReportStruct.f59143d = gx3.v0.f256926b;
            wCMomentsMenuActionReportStruct.f59145f = 1;
            wCMomentsMenuActionReportStruct.k();
        }
        gx3.v0.f256928d = false;
        SnsMethodCalculate.markEndTimeMs("dismissPopup", "com.tencent.mm.plugin.sns.report.SnsMenuActionReporter");
        SnsMethodCalculate.markEndTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick$register$4");
    }
}
