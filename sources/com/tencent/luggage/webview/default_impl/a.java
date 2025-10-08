package com.tencent.luggage.webview.default_impl;

import android.webkit.JsPromptResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import vc.n;
import zc.n0;

/* loaded from: classes6.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ we.a f29234d;

    /* renamed from: e */
    public final /* synthetic */ f f29235e;

    public a(f fVar, we.a aVar) {
        this.f29235e = fVar;
        this.f29234d = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        final f fVar = this.f29235e;
        fVar.getClass();
        final we.a aVar = this.f29234d;
        e eVar = new e(fVar, aVar);
        DefaultWebView defaultWebView = fVar.f29246e;
        defaultWebView.setWebViewClient(eVar);
        defaultWebView.setWebChromeClient(new WebChromeClient(fVar, aVar) { // from class: com.tencent.luggage.webview.default_impl.DefaultWebCore$6

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ we.a f29233a;

            {
                this.f29233a = aVar;
            }

            @Override // android.webkit.WebChromeClient
            public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
                String strA = ((n) ((n0) this.f29233a).f443423a.f443430m.f380921d).a(str2);
                if (strA == null) {
                    return false;
                }
                jsPromptResult.confirm(strA);
                return true;
            }
        });
    }
}
