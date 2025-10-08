package com.tencent.mm.plugin.webview.ui.tools;

import java.util.concurrent.Callable;

/* loaded from: classes6.dex */
public class pb implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Callable f176591a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f176592b;

    public pb(WebViewUI webViewUI, Callable callable, com.tencent.mm.ui.widget.dialog.o3 o3Var) {
        this.f176591a = callable;
        this.f176592b = o3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() throws Exception {
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "notice button clicked!", null);
            this.f176591a.call();
            this.f176592b.z();
        } catch (Exception unused) {
        }
    }
}
