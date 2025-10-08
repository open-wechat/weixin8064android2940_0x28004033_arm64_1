package jz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import pp2.m4;
import wq4.um2;

/* loaded from: classes4.dex */
public final class c0 implements m4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ um2 f284941a;

    public c0(um2 um2Var) {
        this.f284941a = um2Var;
    }

    @Override // pp2.m4
    public void a(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$loadCustomItemInfo$2$imageLoadCallback$1");
        Integer num = (Integer) obj;
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$loadCustomItemInfo$2$imageLoadCallback$1");
        String string = this.f284941a.getString(0);
        kotlin.jvm.internal.o.d(num);
        int iIntValue = num.intValue();
        SnsMethodCalculate.markStartTimeMs("loadFinish", "com.tencent.mm.plugin.sns.report.SnsFinderReportUtil");
        gx3.r0.j(string == null ? "" : string, iIntValue);
        gx3.r0.h(string == null ? "" : string, -1, -1);
        if (string == null) {
            string = "";
        }
        gx3.r0.o(string);
        SnsMethodCalculate.markEndTimeMs("loadFinish", "com.tencent.mm.plugin.sns.report.SnsFinderReportUtil");
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$loadCustomItemInfo$2$imageLoadCallback$1");
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$loadCustomItemInfo$2$imageLoadCallback$1");
    }
}
