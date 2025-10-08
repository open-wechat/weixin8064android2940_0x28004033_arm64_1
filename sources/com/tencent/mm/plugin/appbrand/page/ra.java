package com.tencent.mm.plugin.appbrand.page;

import android.content.MutableContextWrapper;
import android.webkit.JavascriptInterface;

/* loaded from: classes8.dex */
public abstract class ra extends MutableContextWrapper {
    @JavascriptInterface
    public float getPixelRatio() {
        return getResources().getDisplayMetrics().density;
    }

    @JavascriptInterface
    public float getWidth() {
        return (float) Math.ceil(getResources().getDisplayMetrics().widthPixels / getPixelRatio());
    }
}
