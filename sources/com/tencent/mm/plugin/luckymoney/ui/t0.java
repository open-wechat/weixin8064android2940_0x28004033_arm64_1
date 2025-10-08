package com.tencent.mm.plugin.luckymoney.ui;

import wq4.kt3;

/* loaded from: classes10.dex */
public class t0 implements com.tencent.mm.plugin.wallet_core.utils.j0 {

    /* renamed from: a */
    public final /* synthetic */ LuckyMoneyBusiReceiveUIV2 f138817a;

    public t0(LuckyMoneyBusiReceiveUIV2 luckyMoneyBusiReceiveUIV2) {
        this.f138817a = luckyMoneyBusiReceiveUIV2;
    }

    @Override // com.tencent.mm.plugin.wallet_core.utils.j0
    public void a(kt3 kt3Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiReceiveUIV2", "click intercept button", null);
        String str = LuckyMoneyBusiReceiveUIV2.I;
        this.f138817a.N6(-1, "");
    }
}
