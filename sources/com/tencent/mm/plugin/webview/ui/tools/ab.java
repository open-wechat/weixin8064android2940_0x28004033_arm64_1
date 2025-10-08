package com.tencent.mm.plugin.webview.ui.tools;

/* loaded from: classes6.dex */
public class ab implements tw4.c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f173873a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f173874b;

    public ab(WebViewUI webViewUI, String str) {
        this.f173874b = webViewUI;
        this.f173873a = str;
    }

    @Override // tw4.c1
    public void l(int i16) {
        String str = this.f173873a;
        WebViewUI webViewUI = this.f173874b;
        if (i16 != 0) {
            if (i16 != 1) {
                return;
            }
            com.tencent.mm.sdk.platformtools.b0.d(webViewUI.getApplicationContext(), str, str, null);
        } else {
            if (webViewUI.C1.H(str)) {
                webViewUI.b8(str, null, false);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.f("MicroMsg.WebViewUI", "showLoadUrlMenu, canLoadUrl fail, url = " + str, null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "forceQuit", null);
            ah0.v.W(new fa(webViewUI));
        }
    }
}
