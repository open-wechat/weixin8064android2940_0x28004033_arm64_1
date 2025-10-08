package pq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class t3 implements eq4.h0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u3 f330065a;

    public t3(u3 u3Var) {
        this.f330065a = u3Var;
    }

    @Override // eq4.h0
    public long a() {
        SnsMethodCalculate.markStartTimeMs("getCurrentPlayTimeMs", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper$showSeekBarIfLessThanLimit$1");
        SnsMethodCalculate.markStartTimeMs("access$getVideoView$p", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = this.f330065a.f330085g;
        SnsMethodCalculate.markEndTimeMs("access$getVideoView$p", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
        kotlin.jvm.internal.o.d(w3Var);
        long currentPosition = w3Var.getCurrentPosition();
        SnsMethodCalculate.markEndTimeMs("getCurrentPlayTimeMs", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper$showSeekBarIfLessThanLimit$1");
        return currentPosition;
    }
}
