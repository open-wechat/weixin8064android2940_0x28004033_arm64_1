package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.autogen.events.GetFestivalLuckyMoneyResEvent;

/* loaded from: classes10.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GetFestivalLuckyMoneyResEvent f138779d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.z0 f138780e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyBusiDetailUI f138781f;

    public s(LuckyMoneyBusiDetailUI luckyMoneyBusiDetailUI, GetFestivalLuckyMoneyResEvent getFestivalLuckyMoneyResEvent, com.tencent.mm.plugin.luckymoney.model.z0 z0Var) {
        this.f138781f = luckyMoneyBusiDetailUI;
        this.f138779d = getFestivalLuckyMoneyResEvent;
        this.f138780e = z0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f138779d.f51742h.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiDetailUI", "Get res fail & load from url.", null);
        com.tencent.mm.plugin.luckymoney.model.z0 z0Var = this.f138780e;
        if (com.tencent.mm.sdk.platformtools.x8.K0(z0Var.f137027m)) {
            return;
        }
        com.tencent.mm.plugin.luckymoney.model.z4.b(this.f138781f.f137301i, z0Var.f137027m, z0Var.Q);
    }
}
