package com.tencent.mm.plugin.game.luggage.jsapi;

/* loaded from: classes6.dex */
public class f1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.luggage.jsapi.q5 f131222d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g1 f131223e;

    public f1(g1 g1Var, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        this.f131223e = g1Var;
        this.f131222d = q5Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.wepkg.event.h.b(this.f131223e.f131234e);
        this.f131222d.a("expired", null);
    }
}
