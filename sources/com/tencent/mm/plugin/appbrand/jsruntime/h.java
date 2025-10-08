package com.tencent.mm.plugin.appbrand.jsruntime;

import android.webkit.ValueCallback;

/* loaded from: classes8.dex */
public class h implements fk.j1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ValueCallback f79076a;

    public h(n nVar, ValueCallback valueCallback) {
        this.f79076a = valueCallback;
    }

    @Override // fk.j1
    public void a(String str, fk.k1 k1Var) {
        this.f79076a.onReceiveValue(str);
    }
}
