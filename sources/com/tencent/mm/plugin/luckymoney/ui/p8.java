package com.tencent.mm.plugin.luckymoney.ui;

import wq4.kt3;

/* loaded from: classes10.dex */
public final class p8 implements com.tencent.mm.plugin.wallet_core.utils.j0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138673a;

    public p8(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI) {
        this.f138673a = luckyMoneyNewDetailUI;
    }

    @Override // com.tencent.mm.plugin.wallet_core.utils.j0
    public final void a(kt3 kt3Var) {
        if (kt3Var.f403434e == 1) {
            this.f138673a.finish();
        }
    }
}
