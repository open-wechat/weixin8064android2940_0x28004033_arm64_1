package be;

import android.webkit.ValueCallback;

/* loaded from: classes6.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ValueCallback f14679d;

    public d(ValueCallback valueCallback) {
        this.f14679d = valueCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ValueCallback valueCallback = this.f14679d;
        if (valueCallback != null) {
            valueCallback.onReceiveValue("");
        }
    }
}
