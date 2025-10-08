package com.tencent.mm.plugin.game.luggage;

import android.content.Context;
import android.graphics.Bitmap;
import com.tencent.xweb.WebView;

/* loaded from: classes6.dex */
public class s1 extends com.tencent.mm.plugin.game.luggage.page.b0 {
    public s1(Context context) {
        super(context);
        cm4.x xVar = this.N;
        if (xVar != null) {
            xVar.f25364t = true;
        }
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.b0, nj4.n
    public void X0() {
        getWebCore().f443428h = new r1(this);
        if (getWebCore().f443432o != null) {
            getWebCore().f443432o.a(new com.tencent.mm.plugin.webview.luggage.c0());
            getWebCore().f443432o.a(new com.tencent.mm.plugin.webview.luggage.y(zc1.h.e("preload_game_adapter.js")));
        }
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.b0
    public void Y0(WebView webView, String str) {
        super.Y0(webView, str);
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.b0
    public void Z0(WebView webView, String str, Bitmap bitmap) {
        super.Z0(webView, str, bitmap);
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.b0, nj4.n, com.tencent.mm.ui.widget.MMWebView, com.tencent.xweb.WebView, zf5.f
    public void loadUrl(String str) {
        super.loadUrl(str);
        v0.b(getWebCore(), str, true);
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.b0, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getWebCore().c(new q1(this));
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.b0, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }
}
