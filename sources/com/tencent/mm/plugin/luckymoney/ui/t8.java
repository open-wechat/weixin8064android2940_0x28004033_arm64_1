package com.tencent.mm.plugin.luckymoney.ui;

import android.widget.ImageView;
import com.tencent.mm.autogen.events.GetFestivalLuckyMoneyResEvent;

/* loaded from: classes10.dex */
public final class t8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GetFestivalLuckyMoneyResEvent f138829d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138830e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.z0 f138831f;

    public t8(GetFestivalLuckyMoneyResEvent getFestivalLuckyMoneyResEvent, LuckyMoneyNewDetailUI luckyMoneyNewDetailUI, com.tencent.mm.plugin.luckymoney.model.z0 z0Var) {
        this.f138829d = getFestivalLuckyMoneyResEvent;
        this.f138830e = luckyMoneyNewDetailUI;
        this.f138831f = z0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dl.xf xfVar = this.f138829d.f51742h;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "[renderHeaderView] Get res fail & load from url.", null);
        ImageView imageView = this.f138830e.f137510o;
        com.tencent.mm.plugin.luckymoney.model.z0 z0Var = this.f138831f;
        com.tencent.mm.plugin.luckymoney.model.z4.b(imageView, z0Var.f137027m, z0Var.Q);
    }
}
