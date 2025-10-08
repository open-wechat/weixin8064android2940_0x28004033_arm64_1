package be;

import android.webkit.ValueCallback;

/* loaded from: classes6.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ValueCallback f14678d;

    public c(ValueCallback valueCallback) {
        this.f14678d = valueCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ValueCallback valueCallback = this.f14678d;
        if (valueCallback != null) {
            valueCallback.onReceiveValue("");
        }
    }
}
