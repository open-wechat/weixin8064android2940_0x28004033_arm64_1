package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Intent;

/* loaded from: classes.dex */
public class h7 implements com.tencent.mm.ui.widget.dialog.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f175051a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175052b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y0 f175053c;

    public h7(y0 y0Var, boolean z16, gj4.y2 y2Var) {
        this.f175053c = y0Var;
        this.f175051a = z16;
        this.f175052b = y2Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.f
    public void a() {
        if (this.f175051a) {
            return;
        }
        gj4.y2 y2Var = this.f175052b;
        if (y2Var.f247333a.get("url") == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "webview recent share: onContentClick: url is null", null);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("rawUrl", y2Var.f247333a.get("url").toString());
        intent.putExtra("hide_option_menu", true);
        oq4.l.j(this.f175053c.f175432d, "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
