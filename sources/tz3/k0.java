package tz3;

import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FlexibleVideoView f368361d;

    public k0(FlexibleVideoView flexibleVideoView) {
        this.f368361d = flexibleVideoView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$onInfo$4");
        int i16 = FlexibleVideoView.f159310J;
        SnsMethodCalculate.markStartTimeMs("access$setDelayBufferingAction$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        FlexibleVideoView flexibleVideoView = this.f368361d;
        flexibleVideoView.A = null;
        SnsMethodCalculate.markEndTimeMs("access$setDelayBufferingAction$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        SnsMethodCalculate.markStartTimeMs("access$showLoading", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        SnsMethodCalculate.markStartTimeMs("showLoading", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        flexibleVideoView.f159316i.setVisibility(0);
        SnsMethodCalculate.markEndTimeMs("showLoading", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        SnsMethodCalculate.markEndTimeMs("access$showLoading", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$onInfo$4");
    }
}
