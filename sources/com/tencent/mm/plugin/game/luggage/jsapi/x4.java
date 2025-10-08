package com.tencent.mm.plugin.game.luggage.jsapi;

/* loaded from: classes.dex */
public class x4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f131356d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.game.luggage.page.x0 f131357e;

    public x4(y4 y4Var, boolean z16, com.tencent.mm.plugin.game.luggage.page.x0 x0Var) {
        this.f131356d = z16;
        this.f131357e = x0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f131356d;
        com.tencent.mm.plugin.game.luggage.page.x0 x0Var = this.f131357e;
        if (z16) {
            x0Var.f172155t.setVisibility(8);
        } else {
            x0Var.f172155t.setVisibility(0);
        }
    }
}
