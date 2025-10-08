package com.tencent.mm.plugin.sns.ui.improve.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveInputUIC f159157d;

    public y(ImproveInputUIC improveInputUIC) {
        this.f159157d = improveInputUIC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$replayComment$1");
        ImproveInputUIC improveInputUIC = this.f159157d;
        ImproveInputUIC.B3(improveInputUIC).clearFocus();
        ImproveInputUIC.B3(improveInputUIC).requestFocus();
        ImproveInputUIC.B3(improveInputUIC).setToSendTextColor(true);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$replayComment$1");
    }
}
