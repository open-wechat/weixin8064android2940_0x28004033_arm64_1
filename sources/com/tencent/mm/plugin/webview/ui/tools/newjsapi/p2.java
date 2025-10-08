package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;

/* loaded from: classes6.dex */
public final class p2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f176308d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176309e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176310f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(WebViewUI webViewUI, gj4.j jVar, gj4.y2 y2Var) {
        super(0);
        this.f176308d = webViewUI;
        this.f176309e = jVar;
        this.f176310f = y2Var;
    }

    @Override // di5.a
    public Object invoke() {
        WebViewUI webViewUI = this.f176308d;
        if (webViewUI.f173805x != null) {
            webViewUI.hideVKB();
            webViewUI.f173805x.e(-2);
        }
        gj4.g gVar = this.f176309e.f247399d;
        gj4.y2 y2Var = this.f176310f;
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":ok", null);
        return oh5.f0.f319900a;
    }
}
