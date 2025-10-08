package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class f3 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyDetailUI f138256d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3(LuckyMoneyDetailUI luckyMoneyDetailUI) {
        super(false);
        this.f138256d = luckyMoneyDetailUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        int i16 = LuckyMoneyDetailUI.f137356j3;
        this.f138256d.b7(true);
    }
}
