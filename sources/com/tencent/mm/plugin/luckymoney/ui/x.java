package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;

/* loaded from: classes7.dex */
public class x extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyBusiDetailUI f138999d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(LuckyMoneyBusiDetailUI luckyMoneyBusiDetailUI) {
        super(false);
        this.f138999d = luckyMoneyBusiDetailUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        int i16 = LuckyMoneyBusiDetailUI.Q;
        this.f138999d.M6();
    }
}
