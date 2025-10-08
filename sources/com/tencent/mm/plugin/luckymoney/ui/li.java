package com.tencent.mm.plugin.luckymoney.ui;

import wq4.kt3;

/* loaded from: classes10.dex */
public class li implements com.tencent.mm.plugin.wallet_core.utils.j0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.s5 f138529a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNotHookReceiveUI f138530b;

    public li(LuckyMoneyNotHookReceiveUI luckyMoneyNotHookReceiveUI, com.tencent.mm.plugin.luckymoney.model.s5 s5Var) {
        this.f138530b = luckyMoneyNotHookReceiveUI;
        this.f138529a = s5Var;
    }

    @Override // com.tencent.mm.plugin.wallet_core.utils.j0
    public void a(kt3 kt3Var) {
        int i16 = kt3Var.f403434e;
        LuckyMoneyNotHookReceiveUI luckyMoneyNotHookReceiveUI = this.f138530b;
        if (i16 != 2) {
            luckyMoneyNotHookReceiveUI.finish();
        } else {
            luckyMoneyNotHookReceiveUI.showLoading();
            luckyMoneyNotHookReceiveUI.M6(this.f138529a.f136895w);
        }
    }
}
