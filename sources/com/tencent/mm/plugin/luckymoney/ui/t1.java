package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;

/* loaded from: classes7.dex */
public class t1 implements com.tencent.mm.plugin.wallet_core.ui.c7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.k f138818a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyDetailUI f138819b;

    public t1(LuckyMoneyDetailUI luckyMoneyDetailUI, com.tencent.mm.plugin.luckymoney.model.k kVar) {
        this.f138819b = luckyMoneyDetailUI;
        this.f138818a = kVar;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.c7
    public void a(View view) {
        com.tencent.mm.wallet_core.ui.r1.Y(this.f138819b.getContext(), this.f138818a.f136727f, true);
    }
}
