package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public class n6 implements tw4.f4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyMyRecordUI f138595a;

    public n6(LuckyMoneyMyRecordUI luckyMoneyMyRecordUI) {
        this.f138595a = luckyMoneyMyRecordUI;
    }

    @Override // tw4.f4
    public void onLoadMore() {
        LuckyMoneyMyRecordUI luckyMoneyMyRecordUI = this.f138595a;
        com.tencent.mm.plugin.luckymoney.model.e4 e4Var = luckyMoneyMyRecordUI.f137284e;
        if (!((e4Var.f136585g.isEmpty() && e4Var.f136584f.isEmpty()) ? false : true)) {
            luckyMoneyMyRecordUI.C = false;
        }
        if (!luckyMoneyMyRecordUI.B || luckyMoneyMyRecordUI.C) {
            return;
        }
        luckyMoneyMyRecordUI.N6();
    }
}
