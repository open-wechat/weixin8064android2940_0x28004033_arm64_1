package com.tencent.mm.plugin.appbrand;

import android.webkit.ValueCallback;

/* loaded from: classes8.dex */
public final class a implements fk.j1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ValueCallback f70556a;

    public a(ValueCallback valueCallback) {
        this.f70556a = valueCallback;
    }

    @Override // fk.j1
    public final void a(String str, fk.k1 k1Var) {
        ValueCallback valueCallback = this.f70556a;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(str);
        }
    }
}
