package com.tencent.mm.plugin.appbrand;

import android.webkit.ValueCallback;

/* loaded from: classes8.dex */
public final class b implements d {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fk.q0 f72338d;

    public b(fk.q0 q0Var) {
        this.f72338d = q0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.c0
    public void evaluateJavascript(String str, ValueCallback valueCallback) {
        this.f72338d.d(str, new a(valueCallback));
    }

    public String toString() {
        return "AppBrandAdWorkerHelper$convertToAdWorkerExecutable@" + this.f72338d.hashCode();
    }
}
