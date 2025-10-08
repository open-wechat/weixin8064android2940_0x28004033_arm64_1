package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class w5 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyIndexUI f138975d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w5(LuckyMoneyIndexUI luckyMoneyIndexUI) {
        super(false);
        this.f138975d = luckyMoneyIndexUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 3, 0, 0, 0, 2);
        LuckyMoneyIndexUI.M6(this.f138975d, 1);
    }
}
