package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes6.dex */
public class MMWebViewWithJsApi extends MMWebView {
    public t3 F;
    public boolean G;

    public MMWebViewWithJsApi(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.tencent.mm.ui.widget.MMWebView
    public void P0() {
        t3 t3Var = this.F;
        if (t3Var != null) {
            t3Var.E();
        }
    }

    public gj4.m getJsapi() {
        t3 t3Var = this.F;
        if (t3Var != null) {
            return t3Var.f177374g;
        }
        return null;
    }

    @Override // com.tencent.xweb.WebView, zf5.f
    public void loadData(String str, String str2, String str3) {
        t3 t3Var = this.F;
        if (t3Var != null) {
            t3Var.f177388u = true;
            t3Var.a0("");
        }
        super.loadData(str, str2, str3);
    }

    @Override // com.tencent.xweb.WebView, zf5.f
    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        t3 t3Var = this.F;
        if (t3Var != null) {
            t3Var.f177388u = true;
            t3Var.a0("");
        }
        super.loadDataWithBaseURL(str, str2, str3, str4, str5);
    }

    @Override // com.tencent.mm.ui.widget.MMWebView, com.tencent.xweb.WebView, zf5.f
    public void loadUrl(String str) {
        t3 t3Var = this.F;
        if (t3Var == null) {
            super.loadUrl(str);
            return;
        }
        t3Var.f177388u = false;
        if (t3Var.a0(str)) {
            return;
        }
        super.loadUrl(str);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        t3 t3Var = this.F;
        if (t3Var == null || !this.G) {
            return;
        }
        t3Var.E();
    }

    @Override // com.tencent.mm.ui.widget.MMWebView
    public void setCleanOnDetached(boolean z16) {
        this.G = z16;
    }

    @Override // com.tencent.xweb.WebView, zf5.f
    public void setWebViewClient(com.tencent.xweb.h1 h1Var) {
        super.setWebViewClient(h1Var);
        if (h1Var instanceof t3) {
            this.F = (t3) h1Var;
        } else {
            this.F = null;
        }
    }

    public MMWebViewWithJsApi(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.G = true;
        try {
            removeJavascriptInterface("searchBoxJavaBridge_");
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMWebView", "removeConfigJsInterface, ex = %s", e16.getMessage());
        }
        getSettings().E(true);
        getSettings().J(0);
        setWebChromeClient(new o2(this));
        setWebViewClient(new t3(this, false, null));
        String strG = getSettings().g();
        com.tencent.mm.sdk.platformtools.m6 m6Var = z8.f181549a;
        if (strG != null ? strG.toLowerCase().contains("MicroMessenger/".toLowerCase()) : false) {
            return;
        }
        getSettings().Q(z8.b(getContext(), strG));
    }
}
