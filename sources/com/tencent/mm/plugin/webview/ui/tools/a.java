package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Intent;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public abstract class a {

    /* renamed from: a */
    public WeakReference f173824a;

    public a(WebViewUI webViewUI) {
        this.f173824a = new WeakReference(webViewUI);
    }

    public Intent b() {
        return c().getIntent();
    }

    public WebViewUI c() {
        return (WebViewUI) this.f173824a.get();
    }

    public boolean d() {
        return c() == null || c().isFinishing();
    }
}
