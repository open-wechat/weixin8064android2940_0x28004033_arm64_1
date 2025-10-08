package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;

/* loaded from: classes7.dex */
public class po extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ ro f138696d;

    /* renamed from: e */
    public final /* synthetic */ LuckyMoneyWishFooter f138697e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public po(LuckyMoneyWishFooter luckyMoneyWishFooter, ro roVar) {
        super(false);
        this.f138697e = luckyMoneyWishFooter;
        this.f138696d = roVar;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        LuckyMoneyWishFooter luckyMoneyWishFooter = this.f138697e;
        String string = luckyMoneyWishFooter.f138026p.getText().toString();
        a0 a0Var = (a0) this.f138696d;
        a0Var.getClass();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            LuckyMoneyBusiDetailUI luckyMoneyBusiDetailUI = a0Var.f138032a;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(luckyMoneyBusiDetailUI.E)) {
                luckyMoneyBusiDetailUI.doSceneProgress(new com.tencent.mm.plugin.luckymoney.model.r5(luckyMoneyBusiDetailUI.D, string, luckyMoneyBusiDetailUI.E, "v1.0"));
                luckyMoneyBusiDetailUI.M6();
            }
        }
        luckyMoneyWishFooter.f138026p.setText("");
    }
}
