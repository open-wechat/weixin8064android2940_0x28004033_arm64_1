package be;

import android.webkit.ValueCallback;

/* loaded from: classes6.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ValueCallback f14680d;

    public e(ValueCallback valueCallback) {
        this.f14680d = valueCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ValueCallback valueCallback = this.f14680d;
        if (valueCallback != null) {
            valueCallback.onReceiveValue("");
        }
    }
}
