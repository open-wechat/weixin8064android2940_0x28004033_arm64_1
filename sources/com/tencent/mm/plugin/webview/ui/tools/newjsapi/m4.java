package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;

/* loaded from: classes6.dex */
public final class m4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ boolean f176225d;

    /* renamed from: e */
    public final /* synthetic */ WebViewUI f176226e;

    /* renamed from: f */
    public final /* synthetic */ gj4.j f176227f;

    /* renamed from: g */
    public final /* synthetic */ gj4.y2 f176228g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m4(boolean z16, WebViewUI webViewUI, gj4.j jVar, gj4.y2 y2Var) {
        super(0);
        this.f176225d = z16;
        this.f176226e = webViewUI;
        this.f176227f = jVar;
        this.f176228g = y2Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("switch publishImageEntry Button to ");
        boolean z16 = this.f176225d;
        sb6.append(z16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", sb6.toString(), null);
        WebViewUI webViewUI = this.f176226e;
        if (z16) {
            com.tencent.mm.plugin.webview.modeltools.z0 z0Var = webViewUI.f173795t2;
            if (z0Var != null) {
                WebViewUI webViewUI2 = z0Var.f173322a;
                kotlin.jvm.internal.o.e(webViewUI2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                com.tencent.mm.ui.y9 controller = webViewUI2.getController();
                if ((controller != null ? controller.F(102) : null) == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewPublishImageEntryHelper", "addIconOptionMenu", null);
                    z0Var.f173322a.addIconOptionMenu(102, R.string.oba, R.raw.picture_pencil_regular, false, true, new com.tencent.mm.plugin.webview.modeltools.y0(z0Var));
                }
                com.tencent.mm.ui.y9 controller2 = webViewUI2.getController();
                if (controller2 != null) {
                    controller2.L0(false, 102, true);
                }
            }
        } else {
            com.tencent.mm.plugin.webview.modeltools.z0 z0Var2 = webViewUI.f173795t2;
            if (z0Var2 != null) {
                WebViewUI webViewUI3 = z0Var2.f173322a;
                kotlin.jvm.internal.o.e(webViewUI3, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                com.tencent.mm.ui.y9 controller3 = webViewUI3.getController();
                if ((controller3 != null ? controller3.F(102) : null) != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewPublishImageEntryHelper", "removeOptionMenu invoke", null);
                    webViewUI3.removeOptionMenu(102);
                }
            }
        }
        gj4.g gVar = this.f176227f.f247399d;
        gj4.y2 y2Var = this.f176228g;
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":ok", null);
        return oh5.f0.f319900a;
    }
}
