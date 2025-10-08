package com.tencent.mm.plugin.luckymoney.ui;

import android.os.ResultReceiver;
import android.os.SystemClock;
import android.view.View;

/* loaded from: classes10.dex */
public final class jd extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyNewReceiveUI f138436d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jd(LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI) {
        super(false);
        this.f138436d = luckyMoneyNewReceiveUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI = this.f138436d;
        ResultReceiver resultReceiver = luckyMoneyNewReceiveUI.f137624s1;
        if (resultReceiver != null) {
            resultReceiver.send(0, null);
        }
        luckyMoneyNewReceiveUI.finish();
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        long j16 = luckyMoneyNewReceiveUI.f137630v1;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        g0Var.c(22105, 4, Long.valueOf((SystemClock.elapsedRealtime() - j16) / 1000));
    }
}
