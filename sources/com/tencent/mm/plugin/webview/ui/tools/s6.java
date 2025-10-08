package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Intent;

/* loaded from: classes6.dex */
public class s6 implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f176688a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a6 f176689b;

    public s6(a6 a6Var, Intent intent) {
        this.f176689b = a6Var;
        this.f176688a = intent;
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewMenuHelper", "OpenLiteApp fail", null);
        oq4.l.j(this.f176689b.c(), "webview", ".ui.tools.WebViewUI", this.f176688a, null);
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewMenuHelper", "OpenLiteApp success", null);
    }
}
