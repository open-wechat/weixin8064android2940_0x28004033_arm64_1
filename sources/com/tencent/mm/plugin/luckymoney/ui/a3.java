package com.tencent.mm.plugin.luckymoney.ui;

import wq4.kt3;

/* loaded from: classes10.dex */
public class a3 implements com.tencent.mm.plugin.wallet_core.utils.j0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyDetailUI f138034a;

    public a3(LuckyMoneyDetailUI luckyMoneyDetailUI) {
        this.f138034a = luckyMoneyDetailUI;
    }

    @Override // com.tencent.mm.plugin.wallet_core.utils.j0
    public void a(kt3 kt3Var) {
        if (kt3Var.f403434e == 1) {
            this.f138034a.finish();
        }
    }
}
