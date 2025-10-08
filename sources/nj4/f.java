package nj4;

import android.webkit.ValueCallback;

/* loaded from: classes6.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f311882d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ValueCallback f311883e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n f311884f;

    public f(n nVar, String str, ValueCallback valueCallback) {
        this.f311884f = nVar;
        this.f311882d = str;
        this.f311883e = valueCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        super/*com.tencent.mm.ui.widget.MMWebView*/.evaluateJavascript(this.f311882d, this.f311883e);
    }
}
