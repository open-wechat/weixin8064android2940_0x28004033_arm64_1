package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;

/* loaded from: classes7.dex */
public class o6 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyMyRecordUI f138626d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o6(LuckyMoneyMyRecordUI luckyMoneyMyRecordUI) {
        super(false);
        this.f138626d = luckyMoneyMyRecordUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        LuckyMoneyMyRecordUI luckyMoneyMyRecordUI = this.f138626d;
        if (com.tencent.mm.sdk.platformtools.x8.K0(luckyMoneyMyRecordUI.H)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyMyRecordUI", "hy: no avatar jump h5", null);
        } else {
            com.tencent.mm.wallet_core.ui.r1.Y(luckyMoneyMyRecordUI, luckyMoneyMyRecordUI.H, true);
        }
    }
}
