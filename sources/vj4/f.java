package vj4;

import android.webkit.ValueCallback;
import rd5.t0;

/* loaded from: classes4.dex */
public final class f implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f383494a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f383495b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f383496c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f383497d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f383498e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f383499f;

    public f(m mVar, String str, int i16, int i17, String str2, int i18) {
        this.f383494a = mVar;
        this.f383495b = str;
        this.f383496c = i16;
        this.f383497d = i17;
        this.f383498e = str2;
        this.f383499f = i18;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        String str = (String) obj;
        ((t0) t0.f344539d).h(new e(this.f383494a, this.f383495b, this.f383496c, this.f383497d, this.f383498e, str, this.f383499f), "WebViewKeyWordAuditReport");
    }
}
