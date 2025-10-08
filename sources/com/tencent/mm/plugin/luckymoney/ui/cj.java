package com.tencent.mm.plugin.luckymoney.ui;

import wq4.em3;

/* loaded from: classes10.dex */
public class cj implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ em3 f138148d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNotHookReceiveUI f138149e;

    public cj(LuckyMoneyNotHookReceiveUI luckyMoneyNotHookReceiveUI, em3 em3Var) {
        this.f138149e = luckyMoneyNotHookReceiveUI;
        this.f138148d = em3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        LuckyMoneyNotHookReceiveUI luckyMoneyNotHookReceiveUI = this.f138149e;
        luckyMoneyNotHookReceiveUI.f137802J = luckyMoneyNotHookReceiveUI.f137824w.getWidth();
        luckyMoneyNotHookReceiveUI.I = ((com.tencent.mm.plugin.luckymoney.model.r2) ((i13.f) bv4.n0.c(i13.f.class))).lb(10, this.f138148d, luckyMoneyNotHookReceiveUI.K, luckyMoneyNotHookReceiveUI.L, luckyMoneyNotHookReceiveUI.H, luckyMoneyNotHookReceiveUI.f137824w.getWidth(), 0, luckyMoneyNotHookReceiveUI.f137832z, (int) ((luckyMoneyNotHookReceiveUI.f137832z.getHeight() / 1200.0f) * (com.tencent.mm.sdk.platformtools.x8.K0(this.f138148d.f398299g.f399184x) ^ true ? 50.0f : 48.0f)));
    }
}
