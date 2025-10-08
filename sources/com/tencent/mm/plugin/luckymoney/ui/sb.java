package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.R;

/* loaded from: classes10.dex */
public final class sb implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f138799d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f138800e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f138801f;

    public sb(boolean z16, com.tencent.mm.modelbase.n1 n1Var, LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI) {
        this.f138799d = z16;
        this.f138800e = n1Var;
        this.f138801f = luckyMoneyNewPrepareUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 menu) {
        kotlin.jvm.internal.o.g(menu, "menu");
        if (this.f138799d) {
            int i16 = LuckyMoneyNewPrepareUI.B2;
            LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = this.f138801f;
            menu.d(i16, luckyMoneyNewPrepareUI.getResources().getColor(R.color.f36193xj), luckyMoneyNewPrepareUI.getContext().getString(R.string.gjr));
        } else {
            int i17 = ((com.tencent.mm.plugin.luckymoney.model.k5) this.f138800e).B;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (i17 == 1) {
                menu.a(LuckyMoneyNewPrepareUI.f137556z2, R.string.gm6);
            }
            menu.a(LuckyMoneyNewPrepareUI.A2, R.string.gnk);
        }
    }
}
