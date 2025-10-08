package com.tencent.mm.plugin.sns.ui.improve.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class f2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsWsFoldInputUIC f159013d;

    public f2(SnsWsFoldInputUIC snsWsFoldInputUIC) {
        this.f159013d = snsWsFoldInputUIC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$replayComment$1");
        SnsWsFoldInputUIC snsWsFoldInputUIC = this.f159013d;
        SnsWsFoldInputUIC.C3(snsWsFoldInputUIC).clearFocus();
        SnsWsFoldInputUIC.C3(snsWsFoldInputUIC).requestFocus();
        SnsWsFoldInputUIC.C3(snsWsFoldInputUIC).setToSendTextColor(true);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$replayComment$1");
    }
}
