package com.tencent.mm.plugin.game.luggage.jsapi;

/* loaded from: classes9.dex */
public class p4 implements dw2.w {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.webview.luggage.jsapi.q5 f131318a;

    public p4(q4 q4Var, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        this.f131318a = q5Var;
    }

    @Override // dw2.w
    public void a(boolean z16) {
        com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var = this.f131318a;
        if (z16) {
            q5Var.a(null, null);
        } else {
            q5Var.a("setBlackList error", null);
        }
    }
}
