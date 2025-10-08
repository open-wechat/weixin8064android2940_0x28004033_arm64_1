package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public class qf implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rf f138723d;

    public qf(rf rfVar) {
        this.f138723d = rfVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        rf rfVar = this.f138723d;
        LuckyMoneyNewYearReceiveUIV2 luckyMoneyNewYearReceiveUIV2 = rfVar.f138757a;
        luckyMoneyNewYearReceiveUIV2.f137677u1 = false;
        com.tencent.mm.plugin.luckymoney.model.r4.n(luckyMoneyNewYearReceiveUIV2.f137661l1);
        long j16 = rfVar.f138757a.C1;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis() - j16;
        LuckyMoneyNewYearReceiveUIV2 luckyMoneyNewYearReceiveUIV22 = rfVar.f138757a;
        luckyMoneyNewYearReceiveUIV22.C1 = 0L;
        luckyMoneyNewYearReceiveUIV22.V6(16, jCurrentTimeMillis);
    }
}
