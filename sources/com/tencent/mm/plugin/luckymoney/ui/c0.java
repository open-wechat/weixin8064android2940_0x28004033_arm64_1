package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes7.dex */
public class c0 implements com.tencent.mm.ui.u7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyBusiDetailUI f138120a;

    public c0(LuckyMoneyBusiDetailUI luckyMoneyBusiDetailUI) {
        this.f138120a = luckyMoneyBusiDetailUI;
    }

    @Override // com.tencent.mm.ui.u7
    public void a(int i16) {
        if (i16 == -2) {
            LuckyMoneyWishFooter luckyMoneyWishFooter = this.f138120a.f137306q;
            if (luckyMoneyWishFooter.f138030t) {
                luckyMoneyWishFooter.setModeClick(false);
            }
        }
    }
}
