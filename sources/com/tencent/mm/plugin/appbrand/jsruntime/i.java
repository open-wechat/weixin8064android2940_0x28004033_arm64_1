package com.tencent.mm.plugin.appbrand.jsruntime;

import android.webkit.ValueCallback;

/* loaded from: classes8.dex */
public class i implements fk.j1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ValueCallback f79077a;

    public i(n nVar, ValueCallback valueCallback) {
        this.f79077a = valueCallback;
    }

    @Override // fk.j1
    public void a(String str, fk.k1 k1Var) {
        this.f79077a.onReceiveValue(str);
    }
}
