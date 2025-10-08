package d81;

import android.webkit.ValueCallback;
import com.tencent.xweb.WebView;
import java.net.URL;

/* loaded from: classes6.dex */
public final class f implements com.tencent.mm.plugin.appbrand.jsruntime.t, db1.f {

    /* renamed from: d, reason: collision with root package name */
    public final WebView f208948d;

    /* renamed from: e, reason: collision with root package name */
    public Boolean f208949e;

    public f(WebView webview) {
        kotlin.jvm.internal.o.g(webview, "webview");
        this.f208948d = webview;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public void T(URL url, String str, String str2, int i16, String str3, ValueCallback valueCallback) {
        this.f208948d.evaluateJavascript(str3, valueCallback);
    }

    @Override // db1.f
    public void V() {
        Boolean bool = this.f208949e;
        Boolean bool2 = Boolean.TRUE;
        if (kotlin.jvm.internal.o.b(bool, bool2)) {
            return;
        }
        this.f208948d.onShow();
        this.f208949e = bool2;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public void W(URL url, String str, ValueCallback valueCallback) {
        this.f208948d.evaluateJavascript(str, valueCallback);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public void addJavascriptInterface(Object obj, String str) {
        if (obj == null) {
            return;
        }
        if (str == null || str.length() == 0) {
            return;
        }
        this.f208948d.addJavascriptInterface(obj, str);
    }

    @Override // db1.f
    public void b0() {
        Boolean bool = this.f208949e;
        Boolean bool2 = Boolean.FALSE;
        if (kotlin.jvm.internal.o.b(bool, bool2)) {
            return;
        }
        this.f208948d.onHide();
        this.f208949e = bool2;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public void destroy() {
        this.f208948d.destroy();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.c0
    public void evaluateJavascript(String str, ValueCallback valueCallback) {
        this.f208948d.evaluateJavascript(str, valueCallback);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public com.tencent.mm.plugin.appbrand.jsruntime.u r0(Class cls) {
        if (kotlin.jvm.internal.o.b(db1.f.class, cls) && this.f208948d.v(1040)) {
            return this;
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public void setJsExceptionHandler(com.tencent.mm.plugin.appbrand.jsruntime.s sVar) {
    }
}
