package com.tencent.mm.pluginsdk.ui.tools;

import android.webkit.ValueCallback;
import com.tencent.xweb.WebView;

/* loaded from: classes6.dex */
public class s8 implements u8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WebView f181427a;

    public s8(WebView webView) {
        this.f181427a = webView;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.u8
    public void evaluateJavascript(String str, ValueCallback valueCallback) {
        this.f181427a.evaluateJavascript(str, valueCallback);
    }
}
