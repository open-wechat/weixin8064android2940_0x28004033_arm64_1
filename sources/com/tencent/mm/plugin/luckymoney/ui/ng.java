package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public class ng implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sg f138608d;

    public ng(sg sgVar) {
        this.f138608d = sgVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        sg sgVar = this.f138608d;
        LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2 = sgVar.f138808a;
        luckyMoneyNewYearSendUIV2.f137760s2 = 2;
        luckyMoneyNewYearSendUIV2.f137739k2 = 1;
        luckyMoneyNewYearSendUIV2.h7();
        LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV22 = sgVar.f138808a;
        luckyMoneyNewYearSendUIV22.f137762t1.k(luckyMoneyNewYearSendUIV22.getResources().getAssets(), "voice_recording.pag");
        luckyMoneyNewYearSendUIV22.f137762t1.n();
        luckyMoneyNewYearSendUIV22.f137762t1.d();
        luckyMoneyNewYearSendUIV22.f137762t1.g();
        luckyMoneyNewYearSendUIV22.f137762t1.setVisibility(0);
        sgVar.f138808a.Y6(12);
    }
}
