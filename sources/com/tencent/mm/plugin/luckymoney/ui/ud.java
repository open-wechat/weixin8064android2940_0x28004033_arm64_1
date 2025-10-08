package com.tencent.mm.plugin.luckymoney.ui;

import wq4.kt3;

/* loaded from: classes10.dex */
public final class ud implements com.tencent.mm.plugin.wallet_core.utils.j0 {

    /* renamed from: a */
    public final /* synthetic */ LuckyMoneyNewReceiveUI f138882a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f138883b;

    public ud(LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI, com.tencent.mm.modelbase.n1 n1Var) {
        this.f138882a = luckyMoneyNewReceiveUI;
        this.f138883b = n1Var;
    }

    @Override // com.tencent.mm.plugin.wallet_core.utils.j0
    public final void a(kt3 kt3Var) {
        int i16 = kt3Var.f403434e;
        LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI = this.f138882a;
        if (i16 != 2) {
            luckyMoneyNewReceiveUI.finish();
            return;
        }
        hd hdVar = LuckyMoneyNewReceiveUI.F1;
        luckyMoneyNewReceiveUI.showLoading();
        luckyMoneyNewReceiveUI.M6(((com.tencent.mm.plugin.luckymoney.model.s5) this.f138883b).f136895w);
    }
}
