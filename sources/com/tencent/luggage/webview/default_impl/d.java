package com.tencent.luggage.webview.default_impl;

import android.webkit.ValueCallback;

/* loaded from: classes6.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f29241d;

    /* renamed from: e */
    public final /* synthetic */ ValueCallback f29242e;

    /* renamed from: f */
    public final /* synthetic */ f f29243f;

    public d(f fVar, String str, ValueCallback valueCallback) {
        this.f29243f = fVar;
        this.f29241d = str;
        this.f29242e = valueCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f29243f.f29246e.evaluateJavascript(this.f29241d, this.f29242e);
    }
}
