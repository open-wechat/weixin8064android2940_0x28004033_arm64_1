package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class s0 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyBusiReceiveUIV2 f138782d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(LuckyMoneyBusiReceiveUIV2 luckyMoneyBusiReceiveUIV2) {
        super(false);
        this.f138782d = luckyMoneyBusiReceiveUIV2;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiReceiveUIV2", "click close btn", null);
        String str = LuckyMoneyBusiReceiveUIV2.I;
        this.f138782d.N6(0, "click close btn");
    }
}
