package ty3;

import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class x implements eq4.h0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0 f368208a;

    public x(f0 f0Var) {
        this.f368208a = f0Var;
    }

    @Override // eq4.h0
    public long a() {
        SnsMethodCalculate.markStartTimeMs("getCurrentPlayTimeMs", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC$initSeekBar$2");
        FlexibleVideoView flexibleVideoViewB3 = f0.B3(this.f368208a);
        long currentPositionMs = flexibleVideoViewB3 != null ? flexibleVideoViewB3.getCurrentPositionMs() : 0L;
        SnsMethodCalculate.markEndTimeMs("getCurrentPlayTimeMs", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC$initSeekBar$2");
        return currentPositionMs;
    }
}
