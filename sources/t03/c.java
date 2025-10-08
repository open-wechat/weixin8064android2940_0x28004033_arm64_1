package t03;

import android.view.View;
import com.tencent.mm.plugin.webview.core.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import com.tencent.xweb.WebView;
import com.tencent.xweb.g1;
import java.util.Map;
import kotlin.jvm.internal.o;
import oh5.l;
import ph5.b1;
import ph5.c1;
import ph5.q0;

/* loaded from: classes4.dex */
public final class c extends n1 implements g1 {

    /* renamed from: a, reason: collision with root package name */
    public final d f360091a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f360092b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f360093c;

    /* renamed from: d, reason: collision with root package name */
    public int f360094d;

    public c(d webViewData) {
        o.g(webViewData, "webViewData");
        this.f360091a = webViewData;
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void c(WebView webView, String str) {
        m2.j("LiteApp.WebViewClientListener", "onPageFinished, url is " + str, null);
        if (str == null) {
            str = "";
        }
        this.f360091a.a("finished", b1.d(new l("url", str)));
    }

    @Override // com.tencent.xweb.g1
    public void d(int i16, int i17, int i18, int i19, View view) {
        char c16 = (i19 != 0 || i17 <= 0) ? (i19 <= 0 || i17 != 0) ? (char) 0 : (char) 2 : (char) 1;
        if (c16 > 0) {
            this.f360091a.a("scrolled", b1.d(new l("scrolled", Boolean.valueOf(c16 == 1))));
        }
    }

    @Override // com.tencent.xweb.g1
    public void e(int i16, int i17, boolean z16, boolean z17, View view) {
        q0 q0Var = q0.f327432d;
        d dVar = this.f360091a;
        if (z17 && i17 <= 0 && !this.f360092b) {
            dVar.a("scrollToUpper", q0Var);
            this.f360092b = true;
        } else if (i17 > 0 && this.f360092b) {
            this.f360092b = false;
        }
        int i18 = this.f360094d - i17;
        if (z17 && i18 <= 0 && !this.f360093c) {
            dVar.a("scrollToLower", q0Var);
            this.f360093c = true;
        } else {
            if (i18 <= 0 || !this.f360093c) {
                return;
            }
            this.f360093c = false;
        }
    }

    @Override // com.tencent.xweb.g1
    public boolean f(int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, boolean z16, View view) {
        this.f360094d = i27;
        return false;
    }

    @Override // com.tencent.xweb.g1
    public void g(int i16) {
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void h(WebView webView, String str) {
        m2.j("LiteApp.WebViewClientListener", "onPageStarted, url is " + str, null);
        if (str == null) {
            str = "";
        }
        this.f360091a.a("started", b1.d(new l("url", str)));
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void i(WebView webView, int i16, String str, String str2) {
        m2.e("LiteApp.WebViewClientListener", "onPageLoadError, url is " + str2, null);
        l[] lVarArr = new l[2];
        lVarArr[0] = new l(OpenSDKTool4Assistant.EXTRA_ERROR_CODE, Integer.valueOf(i16));
        if (str == null) {
            str = "";
        }
        lVarArr[1] = new l("description", str);
        Map mapJ = c1.j(lVarArr);
        l[] lVarArr2 = new l[2];
        if (str2 == null) {
            str2 = "";
        }
        lVarArr2[0] = new l("url", str2);
        lVarArr2[1] = new l("error", mapJ);
        this.f360091a.a("error", c1.j(lVarArr2));
    }
}
