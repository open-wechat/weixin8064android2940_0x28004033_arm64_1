package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.content.Context;
import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;

/* loaded from: classes6.dex */
public class m4 extends BaseWebSearchWebView {
    public m4(PreLoadWebViewUI preLoadWebViewUI, Context context) {
        super(context);
    }

    @Override // com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView
    public String getUserAgentString() {
        return zc1.o0.a(getContext(), getSettings().g(), (zc1.n0) uc.f.a(zc1.n0.class));
    }
}
