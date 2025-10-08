package com.tencent.xweb.compatible;

import com.tencent.xweb.i2;
import com.tencent.xweb.pinus.sdk.WebView;
import gg5.w3;

/* loaded from: classes8.dex */
public abstract class a {
    private static final String TAG = "PinusAdaptClient";
    public static final int XWEB_PINUS = 1;
    protected WebView psWebview;
    public int xwebType = -1;

    public void init(i2 i2Var) {
        if (i2Var instanceof WebView) {
            initPSWebView((WebView) i2Var);
        } else {
            w3.c(TAG, "PinusAdaptClient constructor error");
        }
        if (this.xwebType != -1) {
            return;
        }
        w3.c(TAG, "xwebType = -1, super init not call view:" + i2Var);
        throw new RuntimeException("PinusAdaptClient init error royle");
    }

    public void initPSWebView(WebView webView) {
        this.xwebType = 1;
        this.psWebview = webView;
    }
}
