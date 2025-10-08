package kz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class f implements o55.o {

    /* renamed from: a, reason: collision with root package name */
    public static final f f294703a = new f();

    @Override // o55.o
    public final void onShow() {
        SnsMethodCalculate.markStartTimeMs("onShow", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick$register$5");
        SnsMethodCalculate.markStartTimeMs("showPopup", "com.tencent.mm.plugin.sns.report.SnsMenuActionReporter");
        gx3.v0.f256928d = true;
        SnsMethodCalculate.markEndTimeMs("showPopup", "com.tencent.mm.plugin.sns.report.SnsMenuActionReporter");
        SnsMethodCalculate.markEndTimeMs("onShow", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick$register$5");
    }
}
