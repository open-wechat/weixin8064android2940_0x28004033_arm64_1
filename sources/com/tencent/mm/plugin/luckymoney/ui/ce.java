package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import com.tencent.mm.chatting.component.ListScrollPAGView;
import wq4.em3;
import wq4.fm3;

/* loaded from: classes10.dex */
public final class ce implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyNewReceiveUI f138142d;

    /* renamed from: e */
    public final /* synthetic */ em3 f138143e;

    public ce(LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI, em3 em3Var) {
        this.f138142d = luckyMoneyNewReceiveUI;
        this.f138143e = em3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI = this.f138142d;
        luckyMoneyNewReceiveUI.f137609J = luckyMoneyNewReceiveUI.f137631w != null ? r1.getWidth() : 0;
        float height = (luckyMoneyNewReceiveUI.f137639z != null ? r1.getHeight() : 0) / 1200.0f;
        fm3 fm3Var = this.f138143e.f398299g;
        int i16 = (int) (height * (com.tencent.mm.sdk.platformtools.x8.K0(fm3Var != null ? fm3Var.f399184x : null) ^ true ? 50 : 48));
        i13.f fVar = (i13.f) bv4.n0.c(i13.f.class);
        em3 em3Var = this.f138143e;
        View view = luckyMoneyNewReceiveUI.K;
        ListScrollPAGView listScrollPAGView = luckyMoneyNewReceiveUI.L;
        kotlinx.coroutines.x0 x0Var = luckyMoneyNewReceiveUI.H;
        View view2 = luckyMoneyNewReceiveUI.f137631w;
        luckyMoneyNewReceiveUI.I = ((com.tencent.mm.plugin.luckymoney.model.r2) fVar).lb(10, em3Var, view, listScrollPAGView, x0Var, view2 != null ? view2.getWidth() : 0, 0, luckyMoneyNewReceiveUI.f137639z, i16);
    }
}
