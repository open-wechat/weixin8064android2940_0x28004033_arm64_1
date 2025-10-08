package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public class eh implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearSendUIV2 f138225d;

    public eh(LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2) {
        this.f138225d = luckyMoneyNewYearSendUIV2;
    }

    @Override // java.lang.Runnable
    public void run() {
        LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2 = this.f138225d;
        com.tencent.mm.plugin.luckymoney.model.r4.j(luckyMoneyNewYearSendUIV2.A, 0);
        luckyMoneyNewYearSendUIV2.E.setVisibility(4);
        if (!luckyMoneyNewYearSendUIV2.f137730d2) {
            luckyMoneyNewYearSendUIV2.I.setVisibility(4);
        }
        LuckyMoneyAutoScrollView luckyMoneyAutoScrollView = luckyMoneyNewYearSendUIV2.G;
        luckyMoneyAutoScrollView.f137283y = new hh(luckyMoneyNewYearSendUIV2);
        com.tencent.mm.sdk.platformtools.x3.h(new j(luckyMoneyAutoScrollView));
    }
}
