package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes7.dex */
public class z implements y45.e1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyBusiDetailUI f139076a;

    public z(LuckyMoneyBusiDetailUI luckyMoneyBusiDetailUI) {
        this.f139076a = luckyMoneyBusiDetailUI;
    }

    @Override // y45.e1
    public void a() {
        LuckyMoneyBusiDetailUI luckyMoneyBusiDetailUI = this.f139076a;
        if (luckyMoneyBusiDetailUI.f137306q.getVisibility() == 0) {
            luckyMoneyBusiDetailUI.f137306q.setVisibility(8);
        } else {
            luckyMoneyBusiDetailUI.getContext().finish();
        }
    }
}
