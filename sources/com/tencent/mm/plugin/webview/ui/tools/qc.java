package com.tencent.mm.plugin.webview.ui.tools;

import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;

/* loaded from: classes6.dex */
public class qc implements com.tencent.mm.plugin.webview.ui.tools.widget.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f176637a;

    public qc(WebViewUI webViewUI, WebViewUI.AnonymousClass1 anonymousClass1) {
        this.f176637a = webViewUI;
    }

    public void a(int i16) {
        int i17;
        if (i16 != 0) {
            switch (i16) {
                case 2:
                    i17 = 3;
                    break;
                case 3:
                    i17 = 4;
                    break;
                case 4:
                    i17 = 5;
                    break;
                case 5:
                    i17 = 6;
                    break;
                case 6:
                    i17 = 7;
                    break;
                case 7:
                    i17 = 8;
                    break;
                default:
                    i17 = 2;
                    break;
            }
        } else {
            i17 = 1;
        }
        WebViewUI webViewUI = this.f176637a;
        webViewUI.C1.A1(i17);
        try {
            if (webViewUI.B1.da()) {
                com.tencent.mm.sdk.platformtools.r4 r4VarI = com.tencent.mm.sdk.platformtools.r4.I("WebViewFontUtil", 2, null);
                r4VarI.putBoolean("webview_key_font_has_set", true);
                r4VarI.putBoolean("webview_key_has_transfer_mp", true);
                com.tencent.mm.sdk.platformtools.r4.I("WebViewFontUtil", 2, null).putBoolean("webview_key_font_use_system", false);
                webViewUI.B1.jh(16384, i17);
                webViewUI.B1.jh(16388, i17);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewUI", "onCheckedChanged, ex = " + e16.getMessage(), null);
        }
    }
}
