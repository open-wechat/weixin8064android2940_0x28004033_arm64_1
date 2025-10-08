package com.tencent.mm.plugin.websearch.webview;

import android.content.Context;
import android.util.AttributeSet;
import uc.f;
import zc1.n0;
import zc1.o0;

/* loaded from: classes6.dex */
public class WebSearchWebView extends BaseWebSearchWebView {
    public WebSearchWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView
    public String getUserAgentString() {
        return o0.a(getContext(), getSettings().g(), (n0) f.a(n0.class));
    }

    public WebSearchWebView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
