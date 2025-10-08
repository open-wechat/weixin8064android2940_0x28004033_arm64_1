package com.tencent.luggage.bridge.impl;

/* loaded from: classes6.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f28730d;

    /* renamed from: e */
    public final /* synthetic */ BridgedAndroidWebViewBase f28731e;

    public b(BridgedAndroidWebViewBase bridgedAndroidWebViewBase, String str) {
        this.f28731e = bridgedAndroidWebViewBase;
        this.f28730d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f28731e.a(this.f28730d);
    }
}
