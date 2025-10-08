package ty3;

import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import eq4.s0;

/* loaded from: classes4.dex */
public final class w implements s0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0 f368207a;

    public w(f0 f0Var) {
        this.f368207a = f0Var;
    }

    @Override // eq4.s0
    public void a(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onPlayStatusChanged", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC$initSeekBar$1");
        f0 f0Var = this.f368207a;
        if (z16) {
            FlexibleVideoView flexibleVideoViewB3 = f0.B3(f0Var);
            if (flexibleVideoViewB3 != null) {
                FlexibleVideoView.m(flexibleVideoViewB3, false, false, false, 7, null);
            }
        } else {
            FlexibleVideoView flexibleVideoViewB32 = f0.B3(f0Var);
            if (flexibleVideoViewB32 != null) {
                flexibleVideoViewB32.k(false);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onPlayStatusChanged", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC$initSeekBar$1");
    }
}
