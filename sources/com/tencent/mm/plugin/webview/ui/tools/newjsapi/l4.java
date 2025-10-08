package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;

/* loaded from: classes6.dex */
public final class l4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ boolean f176198d;

    /* renamed from: e */
    public final /* synthetic */ WebViewUI f176199e;

    /* renamed from: f */
    public final /* synthetic */ gj4.j f176200f;

    /* renamed from: g */
    public final /* synthetic */ gj4.y2 f176201g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l4(boolean z16, WebViewUI webViewUI, gj4.j jVar, gj4.y2 y2Var) {
        super(0);
        this.f176198d = z16;
        this.f176199e = webViewUI;
        this.f176200f = jVar;
        this.f176201g = y2Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("show ting entry ");
        boolean z16 = this.f176198d;
        sb6.append(z16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", sb6.toString(), null);
        WebViewUI webViewUI = this.f176199e;
        if (z16) {
            com.tencent.mm.plugin.webview.modeltools.l1 l1Var = webViewUI.f173792s2;
            WebViewUI webViewUI2 = l1Var.f173263a;
            kotlin.jvm.internal.o.e(webViewUI2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            if (webViewUI2.getController().F(101) == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewTingEntryHelper", "menuInfo == null, can add!", null);
                l1Var.f173263a.addIconOptionMenu(101, R.string.n3h, R.raw.webview_ting_entry, false, true, new com.tencent.mm.plugin.webview.modeltools.k1(l1Var));
            }
            webViewUI2.getController().L0(false, 101, true);
        } else {
            WebViewUI webViewUI3 = webViewUI.f173792s2.f173263a;
            kotlin.jvm.internal.o.e(webViewUI3, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            if (webViewUI3.getController().F(101) != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewTingEntryHelper", "menuInfo == null, can remove!", null);
                webViewUI3.removeOptionMenu(101);
            }
        }
        gj4.g gVar = this.f176200f.f247399d;
        gj4.y2 y2Var = this.f176201g;
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":ok", null);
        return oh5.f0.f319900a;
    }
}
