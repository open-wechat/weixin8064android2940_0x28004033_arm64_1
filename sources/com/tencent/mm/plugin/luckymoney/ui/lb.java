package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;

/* loaded from: classes10.dex */
public final class lb extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f138517d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f138518e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lb(LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI, com.tencent.mm.modelbase.n1 n1Var) {
        super(false);
        this.f138517d = luckyMoneyNewPrepareUI;
        this.f138518e = n1Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        com.tencent.mm.wallet_core.ui.r1.Y(this.f138517d.getContext(), ((com.tencent.mm.plugin.luckymoney.model.k5) this.f138518e).f136746o, false);
    }
}
