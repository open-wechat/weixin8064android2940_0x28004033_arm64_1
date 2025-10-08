package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;

/* loaded from: classes10.dex */
public final class g8 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138308d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g8(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI) {
        super(false);
        this.f138308d = luckyMoneyNewDetailUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        int i16 = LuckyMoneyNewDetailUI.f137478l3;
        this.f138308d.g7(true);
    }
}
