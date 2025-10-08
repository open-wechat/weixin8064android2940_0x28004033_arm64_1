package com.tencent.mm.plugin.appbrand.page;

import android.webkit.ValueCallback;

/* loaded from: classes8.dex */
public class cd implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f81463d;

    /* renamed from: e */
    public final /* synthetic */ ValueCallback f81464e;

    /* renamed from: f */
    public final /* synthetic */ xc f81465f;

    public cd(xc xcVar, String str, ValueCallback valueCallback) {
        this.f81465f = xcVar;
        this.f81463d = str;
        this.f81464e = valueCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f81465f.f81585d.evaluateJavascript(this.f81463d, this.f81464e);
    }
}
