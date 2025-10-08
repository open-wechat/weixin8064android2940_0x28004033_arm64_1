package com.tencent.mm.plugin.appbrand.page;

import android.webkit.ValueCallback;

/* loaded from: classes6.dex */
public class ma implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f81785d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ValueCallback f81786e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pa f81787f;

    public ma(pa paVar, String str, ValueCallback valueCallback) {
        this.f81787f = paVar;
        this.f81785d = str;
        this.f81786e = valueCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        super/*android.webkit.WebView*/.evaluateJavascript(this.f81785d, this.f81786e);
    }
}
