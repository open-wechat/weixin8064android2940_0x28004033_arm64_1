package com.tencent.mm.plugin.luckymoney.ui;

import android.os.ResultReceiver;
import android.os.SystemClock;
import android.view.View;

/* loaded from: classes10.dex */
public class fj extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNotHookReceiveUI f138278d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fj(LuckyMoneyNotHookReceiveUI luckyMoneyNotHookReceiveUI) {
        super(false);
        this.f138278d = luckyMoneyNotHookReceiveUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        LuckyMoneyNotHookReceiveUI luckyMoneyNotHookReceiveUI = this.f138278d;
        ResultReceiver resultReceiver = luckyMoneyNotHookReceiveUI.f137817s1;
        if (resultReceiver != null) {
            resultReceiver.send(0, null);
        }
        luckyMoneyNotHookReceiveUI.finish();
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        long j16 = luckyMoneyNotHookReceiveUI.f137823v1;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        g0Var.c(22105, 4, Long.valueOf((SystemClock.elapsedRealtime() - j16) / 1000));
    }
}
