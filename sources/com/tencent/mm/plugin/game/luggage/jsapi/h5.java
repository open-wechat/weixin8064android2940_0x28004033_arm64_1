package com.tencent.mm.plugin.game.luggage.jsapi;

/* loaded from: classes.dex */
public final class h5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f131253d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.luggage.jsapi.q5 f131254e;

    public h5(com.tencent.mm.ui.widget.dialog.r3 r3Var, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        this.f131253d = r3Var;
        this.f131254e = q5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f131253d.dismiss();
        this.f131254e.a(null, null);
    }
}
