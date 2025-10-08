package com.tencent.mm.plugin.sns.ui.improve.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveInputUIC f158968d;

    public c0(ImproveInputUIC improveInputUIC) {
        this.f158968d = improveInputUIC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$showInputView$1");
        ImproveInputUIC.B3(this.f158968d).setToSendTextColor(true);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$showInputView$1");
    }
}
