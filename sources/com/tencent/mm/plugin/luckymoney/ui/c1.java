package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public class c1 implements tw4.f4 {

    /* renamed from: a */
    public final /* synthetic */ LuckyMoneyCanShareListUI f138121a;

    public c1(LuckyMoneyCanShareListUI luckyMoneyCanShareListUI) {
        this.f138121a = luckyMoneyCanShareListUI;
    }

    @Override // tw4.f4
    public void onLoadMore() {
        LuckyMoneyCanShareListUI luckyMoneyCanShareListUI = this.f138121a;
        if (!luckyMoneyCanShareListUI.f137353o || luckyMoneyCanShareListUI.f137354p) {
            return;
        }
        luckyMoneyCanShareListUI.M6();
    }
}
