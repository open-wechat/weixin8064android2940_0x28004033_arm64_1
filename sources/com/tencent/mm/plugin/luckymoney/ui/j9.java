package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;

/* loaded from: classes7.dex */
public final class j9 implements com.tencent.mm.plugin.wallet_core.ui.c7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138431a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.k f138432b;

    public j9(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI, com.tencent.mm.plugin.luckymoney.model.k kVar) {
        this.f138431a = luckyMoneyNewDetailUI;
        this.f138432b = kVar;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.c7
    public final void a(View view) {
        com.tencent.mm.wallet_core.ui.r1.Y(this.f138431a.getContext(), this.f138432b.f136727f, true);
    }
}
