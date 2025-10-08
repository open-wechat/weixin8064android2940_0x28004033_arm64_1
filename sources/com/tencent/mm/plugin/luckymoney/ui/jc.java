package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class jc implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f138435d;

    public jc(LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI) {
        this.f138435d = luckyMoneyNewPrepareUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 menu) {
        kotlin.jvm.internal.o.g(menu, "menu");
        String str = LuckyMoneyNewPrepareUI.f137548r2;
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = this.f138435d;
        menu.add(0, 0, 0, luckyMoneyNewPrepareUI.getString(R.string.gjn));
        menu.add(0, LuckyMoneyNewPrepareUI.O2, 0, luckyMoneyNewPrepareUI.getString(R.string.kmx));
    }
}
