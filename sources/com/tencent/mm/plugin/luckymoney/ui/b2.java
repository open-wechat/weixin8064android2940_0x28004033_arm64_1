package com.tencent.mm.plugin.luckymoney.ui;

import android.widget.ImageView;
import com.tencent.mm.autogen.events.GetFestivalLuckyMoneyResEvent;

/* loaded from: classes10.dex */
public class b2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GetFestivalLuckyMoneyResEvent f138094d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.z0 f138095e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyDetailUI f138096f;

    public b2(LuckyMoneyDetailUI luckyMoneyDetailUI, GetFestivalLuckyMoneyResEvent getFestivalLuckyMoneyResEvent, com.tencent.mm.plugin.luckymoney.model.z0 z0Var) {
        this.f138096f = luckyMoneyDetailUI;
        this.f138094d = getFestivalLuckyMoneyResEvent;
        this.f138095e = z0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f138094d.f51742h.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "Get res fail & load from url.", null);
        ImageView imageView = this.f138096f.f137386o;
        com.tencent.mm.plugin.luckymoney.model.z0 z0Var = this.f138095e;
        com.tencent.mm.plugin.luckymoney.model.z4.b(imageView, z0Var.f137027m, z0Var.Q);
    }
}
