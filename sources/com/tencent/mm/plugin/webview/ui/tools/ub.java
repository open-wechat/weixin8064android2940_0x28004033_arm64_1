package com.tencent.mm.plugin.webview.ui.tools;

/* loaded from: classes6.dex */
public class ub implements com.tencent.mm.ui.widget.snackbar.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f176760a;

    public ub(WebViewUI webViewUI) {
        this.f176760a = webViewUI;
    }

    @Override // com.tencent.mm.ui.widget.snackbar.g
    public void a() {
        try {
            this.f176760a.B1.favEditTag();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUI", "favorite edittag fail, ex = " + e16.getMessage(), null);
        }
    }
}
