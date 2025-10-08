package tz3;

import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class n0 implements ho4.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FlexibleVideoView f368373d;

    public n0(FlexibleVideoView flexibleVideoView) {
        this.f368373d = flexibleVideoView;
    }

    @Override // ho4.f
    public void k(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$requestAudioFocus$2");
        FlexibleVideoView flexibleVideoView = this.f368373d;
        FlexibleVideoView.f(flexibleVideoView, "onPause: audio focus");
        w64.p pVarD = FlexibleVideoView.d(flexibleVideoView);
        Boolean bool = Boolean.TRUE;
        SnsMethodCalculate.markStartTimeMs("access$isLoopBackPlay$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        Boolean bool2 = flexibleVideoView.F;
        SnsMethodCalculate.markEndTimeMs("access$isLoopBackPlay$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        pVarD.j(bool, bool2, null);
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$requestAudioFocus$2");
    }

    @Override // ho4.f
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$requestAudioFocus$2");
        FlexibleVideoView flexibleVideoView = this.f368373d;
        FlexibleVideoView.f(flexibleVideoView, "onResume: audio focus");
        w64.p pVarD = FlexibleVideoView.d(flexibleVideoView);
        Boolean bool = Boolean.FALSE;
        SnsMethodCalculate.markStartTimeMs("access$isLoopBackPlay$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        Boolean bool2 = flexibleVideoView.F;
        SnsMethodCalculate.markEndTimeMs("access$isLoopBackPlay$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        pVarD.j(bool, bool2, null);
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$requestAudioFocus$2");
    }

    @Override // ho4.f
    public void onStop() {
        SnsMethodCalculate.markStartTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$requestAudioFocus$2");
        FlexibleVideoView.f(this.f368373d, "onStop: audio focus");
        SnsMethodCalculate.markEndTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$requestAudioFocus$2");
    }
}
