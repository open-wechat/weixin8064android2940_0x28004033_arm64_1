package com.tencent.mm.pluginsdk.ui.tools;

import android.webkit.ValueCallback;
import com.tencent.xweb.WebView;

/* loaded from: classes6.dex */
public class q8 implements u8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WebView f181402a;

    public q8(WebView webView) {
        this.f181402a = webView;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.u8
    public void evaluateJavascript(String str, ValueCallback valueCallback) {
        this.f181402a.evaluateJavascript(str, valueCallback);
    }
}
