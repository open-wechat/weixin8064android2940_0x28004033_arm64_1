package com.tencent.mm.plugin.luckymoney.ui;

import android.content.res.Resources;
import android.view.View;

/* loaded from: classes10.dex */
public class d1 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyDetailUI f138164d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(LuckyMoneyDetailUI luckyMoneyDetailUI) {
        super(false);
        this.f138164d = luckyMoneyDetailUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) throws Resources.NotFoundException {
        int i16 = LuckyMoneyDetailUI.f137356j3;
        this.f138164d.S6();
    }
}
