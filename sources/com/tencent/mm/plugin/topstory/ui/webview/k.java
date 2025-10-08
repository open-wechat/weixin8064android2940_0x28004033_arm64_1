package com.tencent.mm.plugin.topstory.ui.webview;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.WebView;
import wq4.x96;

/* loaded from: classes9.dex */
public class k extends ti4.r {

    /* renamed from: b */
    public final x96 f165237b;

    public k(x96 x96Var) {
        super(1);
        this.f165237b = x96Var;
    }

    @Override // com.tencent.xweb.h1
    public void o(WebView webView, String str) {
        m2.j("MicroMsg.TopStory.TopStoryWebViewClient", "onPageFinished %s  %d", str, Long.valueOf(Thread.currentThread().getId()));
        o94.u.b(this.f165237b, "pageFinish", System.currentTimeMillis());
    }

    @Override // com.tencent.xweb.h1
    public void p(WebView webView, String str, Bitmap bitmap) {
        o94.u.b(this.f165237b, "pageStart", System.currentTimeMillis());
        m2.j("MicroMsg.TopStory.TopStoryWebViewClient", "onPageStarted %s %d", str, Long.valueOf(Thread.currentThread().getId()));
    }
}
