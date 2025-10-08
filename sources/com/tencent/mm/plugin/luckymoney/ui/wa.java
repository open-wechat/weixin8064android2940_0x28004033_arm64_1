package com.tencent.mm.plugin.luckymoney.ui;

import android.content.res.Resources;
import android.view.View;

/* loaded from: classes10.dex */
public final class wa extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f138984d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa(LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI) {
        super(false);
        this.f138984d = luckyMoneyNewPrepareUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View v16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(v16, "v");
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = this.f138984d;
        h23.j.a(luckyMoneyNewPrepareUI, luckyMoneyNewPrepareUI.A1);
        b bVar = luckyMoneyNewPrepareUI.B1;
        if (bVar != null) {
            bVar.dismiss();
        }
    }
}
