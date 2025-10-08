package d81;

import android.webkit.ValueCallback;

/* loaded from: classes6.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f208944d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f208945e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ValueCallback f208946f;

    public d(e eVar, String str, ValueCallback valueCallback) {
        this.f208944d = eVar;
        this.f208945e = str;
        this.f208946f = valueCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e eVar = this.f208944d;
        if (eVar.f208947a.getWebView().f197979x) {
            return;
        }
        eVar.f208947a.getWebView().evaluateJavascript(this.f208945e, this.f208946f);
    }
}
