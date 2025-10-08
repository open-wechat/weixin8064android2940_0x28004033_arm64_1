package com.tencent.mm.plugin.luckymoney.ui;

import wq4.kt3;

/* loaded from: classes10.dex */
public class l0 implements com.tencent.mm.plugin.wallet_core.utils.j0 {

    /* renamed from: a */
    public final /* synthetic */ LuckyMoneyBusiReceiveUI f138497a;

    public l0(LuckyMoneyBusiReceiveUI luckyMoneyBusiReceiveUI) {
        this.f138497a = luckyMoneyBusiReceiveUI;
    }

    @Override // com.tencent.mm.plugin.wallet_core.utils.j0
    public void a(kt3 kt3Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiReceiveUI", "click intercept button", null);
        int i16 = LuckyMoneyBusiReceiveUI.K;
        LuckyMoneyBusiReceiveUI luckyMoneyBusiReceiveUI = this.f138497a;
        luckyMoneyBusiReceiveUI.N6(-1, "");
        luckyMoneyBusiReceiveUI.finish();
    }
}
