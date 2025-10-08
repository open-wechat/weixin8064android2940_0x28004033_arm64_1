package ty3;

import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class y implements eq4.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0 f368209a;

    public y(f0 f0Var) {
        this.f368209a = f0Var;
    }

    @Override // eq4.f0
    public void a(float f16) {
        SnsMethodCalculate.markStartTimeMs("onVideoSpeedChanged", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC$initSeekBar$3");
        FlexibleVideoView flexibleVideoViewB3 = f0.B3(this.f368209a);
        if (flexibleVideoViewB3 != null) {
            flexibleVideoViewB3.setVideoSpeedRatio(f16);
        }
        SnsMethodCalculate.markEndTimeMs("onVideoSpeedChanged", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC$initSeekBar$3");
    }
}
