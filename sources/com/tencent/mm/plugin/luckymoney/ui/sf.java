package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public class sf implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tf f138807d;

    public sf(tf tfVar) {
        this.f138807d = tfVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        tf tfVar = this.f138807d;
        LuckyMoneyNewYearReceiveUIV2 luckyMoneyNewYearReceiveUIV2 = tfVar.f138839a;
        luckyMoneyNewYearReceiveUIV2.f137677u1 = false;
        com.tencent.mm.plugin.luckymoney.model.r4.n(luckyMoneyNewYearReceiveUIV2.f137661l1);
        long j16 = tfVar.f138839a.C1;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis() - j16;
        LuckyMoneyNewYearReceiveUIV2 luckyMoneyNewYearReceiveUIV22 = tfVar.f138839a;
        luckyMoneyNewYearReceiveUIV22.C1 = 0L;
        luckyMoneyNewYearReceiveUIV22.V6(16, jCurrentTimeMillis);
    }
}
