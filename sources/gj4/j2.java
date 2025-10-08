package gj4;

import android.webkit.ValueCallback;

/* loaded from: classes6.dex */
public class j2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247405d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ValueCallback f247406e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m f247407f;

    public j2(m mVar, String str, ValueCallback valueCallback) {
        this.f247407f = mVar;
        this.f247405d = str;
        this.f247406e = valueCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f247407f.f247423a.evaluateJavascript(this.f247405d, this.f247406e);
    }
}
