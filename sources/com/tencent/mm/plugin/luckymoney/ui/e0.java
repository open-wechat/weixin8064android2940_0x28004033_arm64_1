package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class e0 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyBusiDetailUI f138201d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(LuckyMoneyBusiDetailUI luckyMoneyBusiDetailUI) {
        super(false);
        this.f138201d = luckyMoneyBusiDetailUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        this.f138201d.finish();
    }
}
