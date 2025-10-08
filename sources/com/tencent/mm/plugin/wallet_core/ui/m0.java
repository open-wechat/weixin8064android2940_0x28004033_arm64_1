package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Context;
import android.content.Intent;
import com.tencent.xweb.WebView;

/* loaded from: classes6.dex */
public class m0 extends com.tencent.xweb.h1 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f170449a;

    public m0(Context context) {
        this.f170449a = context;
    }

    @Override // com.tencent.xweb.h1
    public boolean C(WebView webView, String str) {
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.getStringExtra("rawUrl");
        oq4.l.j(this.f170449a, "webview", ".ui.tools.WebViewUI", intent, null);
        return true;
    }
}
