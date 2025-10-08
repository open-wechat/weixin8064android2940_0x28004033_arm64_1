package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public class kf implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f138485d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearReceiveUIV2 f138486e;

    public kf(LuckyMoneyNewYearReceiveUIV2 luckyMoneyNewYearReceiveUIV2, String str) {
        this.f138486e = luckyMoneyNewYearReceiveUIV2;
        this.f138485d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        LuckyMoneyNewYearReceiveUIV2 luckyMoneyNewYearReceiveUIV2 = this.f138486e;
        String strD = com.tencent.mm.plugin.luckymoney.model.r4.d(luckyMoneyNewYearReceiveUIV2.W.f136621g, this.f138485d);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strD)) {
            luckyMoneyNewYearReceiveUIV2.R6(0);
        } else {
            com.tencent.mm.plugin.luckymoney.model.r4.m(this.f138485d, strD, luckyMoneyNewYearReceiveUIV2.T, null, luckyMoneyNewYearReceiveUIV2.U, luckyMoneyNewYearReceiveUIV2.V);
        }
    }
}
