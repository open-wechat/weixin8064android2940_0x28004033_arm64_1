package com.tencent.luggage.webview.default_impl;

/* loaded from: classes6.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f29236d;

    /* renamed from: e */
    public final /* synthetic */ f f29237e;

    public b(f fVar, String str) {
        this.f29237e = fVar;
        this.f29236d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f29237e.f29246e.loadUrl(this.f29236d);
    }
}
