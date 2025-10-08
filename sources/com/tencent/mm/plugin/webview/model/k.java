package com.tencent.mm.plugin.webview.model;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMWebView;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static String f172928a = "";

    /* renamed from: b, reason: collision with root package name */
    public static Pattern f172929b;

    public static void a(MMWebView mMWebView, boolean z16) {
        mMWebView.getSettings().I(false);
        boolean z17 = !z16;
        mMWebView.getSettings().S(z17);
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_webview_audio_autoplay, 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoPlayLogic", "enableAutoPlay audioAutoPlayControl:%d, enable:%b", Integer.valueOf(iSa), Boolean.valueOf(z16));
        if (iSa == 1) {
            mMWebView.getSettings().n(z17);
        }
    }

    public static void b(MMWebView mMWebView) {
        if (mMWebView == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AutoPlayLogic", "webView null", null);
            return;
        }
        String url = mMWebView.getUrl();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoPlayLogic", "currentUrl:%s", url);
        if (x8.K0(url)) {
            return;
        }
        c(mMWebView, url, false);
    }

    public static void c(MMWebView mMWebView, String str, boolean z16) {
        if (mMWebView == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AutoPlayLogic", "webView null", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoPlayLogic", "currentUrl:%s", str);
        if (x8.K0(str) || str.startsWith("webcompt://")) {
            return;
        }
        com.tencent.mm.ipcinvoker.w0.b(new j(z16, str, mMWebView));
    }
}
