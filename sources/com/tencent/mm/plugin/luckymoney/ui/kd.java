package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;

/* loaded from: classes10.dex */
public final class kd extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyNewReceiveUI f138484d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd(LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI) {
        super(false);
        this.f138484d = luckyMoneyNewReceiveUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        hd hdVar = LuckyMoneyNewReceiveUI.F1;
        this.f138484d.W6(true);
    }
}
