package com.tencent.luggage.bridge.impl;

import android.content.Context;
import android.util.AttributeSet;
import android.webkit.JsPromptResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import vc.l;
import vc.n;

/* loaded from: classes6.dex */
public class BridgedAndroidWebView extends BridgedAndroidWebViewBase {

    /* renamed from: d, reason: collision with root package name */
    public final l f28727d;

    public BridgedAndroidWebView(Context context) {
        this(context, null);
    }

    public l getBridge() {
        return this.f28727d;
    }

    public BridgedAndroidWebView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BridgedAndroidWebView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        a aVar = new a(this);
        WebChromeClient webChromeClient = new WebChromeClient() { // from class: com.tencent.luggage.bridge.impl.BridgedAndroidWebView.2
            @Override // android.webkit.WebChromeClient
            public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
                String strA = ((n) BridgedAndroidWebView.this.f28727d.f380921d).a(str2);
                if (strA == null) {
                    return false;
                }
                jsPromptResult.confirm(strA);
                return true;
            }
        };
        this.f28727d = new l(this);
        setWebViewClient(aVar);
        setWebChromeClient(webChromeClient);
    }
}
