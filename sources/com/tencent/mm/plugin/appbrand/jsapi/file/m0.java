package com.tencent.mm.plugin.appbrand.jsapi.file;

import android.webkit.ValueCallback;

/* loaded from: classes8.dex */
public final class m0 implements com.tencent.mm.plugin.appbrand.utils.b3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean[] f76320a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f76321b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ValueCallback f76322c;

    public m0(boolean[] zArr, int i16, ValueCallback valueCallback) {
        this.f76320a = zArr;
        this.f76321b = i16;
        this.f76322c = valueCallback;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.b3
    public void b(String str) {
        this.f76320a[this.f76321b] = false;
        ValueCallback valueCallback = this.f76322c;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(str);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.b3
    public void onSuccess(String str) {
        this.f76320a[this.f76321b] = true;
        ValueCallback valueCallback = this.f76322c;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(str);
        }
    }
}
