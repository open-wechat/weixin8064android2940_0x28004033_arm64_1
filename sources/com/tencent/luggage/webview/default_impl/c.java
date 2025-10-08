package com.tencent.luggage.webview.default_impl;

/* loaded from: classes6.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Object f29238d;

    /* renamed from: e */
    public final /* synthetic */ String f29239e;

    /* renamed from: f */
    public final /* synthetic */ f f29240f;

    public c(f fVar, Object obj, String str) {
        this.f29240f = fVar;
        this.f29238d = obj;
        this.f29239e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f29240f.f29246e.addJavascriptInterface(this.f29238d, this.f29239e);
    }
}
