package uu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public final class w0 implements n04.w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z0 f376061a;

    public w0(z0 z0Var) {
        this.f376061a = z0Var;
    }

    @Override // n04.w
    public final void l(String str) {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem$play$1");
        SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem$Companion");
        SnsMethodCalculate.markStartTimeMs("access$getTAG$cp", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        SnsMethodCalculate.markEndTimeMs("access$getTAG$cp", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem$Companion");
        StringBuilder sb6 = new StringBuilder("timelineVideoView setUICallback onDestroy, the tlId is ");
        sb6.append(str);
        sb6.append(", the timelineId is ");
        SnsMethodCalculate.markStartTimeMs("access$getMTimelineId$p", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        z0 z0Var = this.f376061a;
        String str2 = z0Var.f376100z;
        SnsMethodCalculate.markEndTimeMs("access$getMTimelineId$p", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        sb6.append(str2);
        com.tencent.mm.sdk.platformtools.m2.s("DynamicView.TimeLineItem", sb6.toString(), null);
        if (!x8.K0(str)) {
            SnsMethodCalculate.markStartTimeMs("access$getMTimelineId$p", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
            String str3 = z0Var.f376100z;
            SnsMethodCalculate.markEndTimeMs("access$getMTimelineId$p", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
            if (kotlin.jvm.internal.o.b(str, str3)) {
                SnsMethodCalculate.markStartTimeMs("access$setPlayingSight$p", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
                z0Var.f376097w = false;
                SnsMethodCalculate.markEndTimeMs("access$setPlayingSight$p", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
                z0Var.M(q0.f375986g);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem$play$1");
    }
}
