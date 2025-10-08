package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public final class xd implements com.tencent.mm.wallet_core.model.p {

    /* renamed from: a */
    public final /* synthetic */ LuckyMoneyNewReceiveUI f139027a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f139028b;

    public xd(LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI, com.tencent.mm.modelbase.n1 n1Var) {
        this.f139027a = luckyMoneyNewReceiveUI;
        this.f139028b = n1Var;
    }

    @Override // com.tencent.mm.wallet_core.model.p
    public final void a() {
        com.tencent.mm.plugin.luckymoney.model.s5 s5Var = (com.tencent.mm.plugin.luckymoney.model.s5) this.f139028b;
        hd hdVar = LuckyMoneyNewReceiveUI.F1;
        this.f139027a.Q6(s5Var);
    }
}
