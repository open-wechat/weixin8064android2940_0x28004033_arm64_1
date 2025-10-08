package wd2;

import android.webkit.ValueCallback;

/* loaded from: classes.dex */
public final class h0 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ValueCallback f390890a;

    public h0(ValueCallback valueCallback) {
        this.f390890a = valueCallback;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        String str = (String) obj;
        ValueCallback valueCallback = this.f390890a;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(str);
        }
    }
}
