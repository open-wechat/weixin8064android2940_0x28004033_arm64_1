package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;

/* loaded from: classes7.dex */
public class d0 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyBusiDetailUI f138163d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(LuckyMoneyBusiDetailUI luckyMoneyBusiDetailUI) {
        super(false);
        this.f138163d = luckyMoneyBusiDetailUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        this.f138163d.f137306q.setVisibility(0);
    }
}
