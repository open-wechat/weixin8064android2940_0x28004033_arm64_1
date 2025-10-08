package kk4;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import com.tencent.mm.game.report.api.GameWebPerformanceInfo;
import com.tencent.mm.plugin.webview.model.n3;
import com.tencent.mm.plugin.webview.stub.v0;
import com.tencent.mm.plugin.webview.ui.tools.widget.p3;
import com.tencent.mm.plugin.webview.ui.tools.widget.w3;
import com.tencent.mm.plugin.wepkg.model.WepkgVersion;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.xweb.WebView;
import com.tencent.xweb.x0;
import com.tencent.xweb.y0;
import gj4.v2;
import java.io.IOException;

/* loaded from: classes6.dex */
public class p extends t {
    public final /* synthetic */ q C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q qVar, MMWebView mMWebView) {
        super(mMWebView);
        this.C = qVar;
    }

    @Override // com.tencent.xweb.h1
    public y0 A(WebView webView, String str) {
        y0 y0VarI = ((cm4.x) this.C.f291086h).i(webView, str, null);
        if (y0VarI != null) {
            return y0VarI;
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.t3
    public String G() {
        s0 s0Var = this.C.f291083e;
        return s0.f291099a;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.t3
    public w3 H() {
        return this.C.f291094p;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.t3
    public boolean L(String str) {
        return ((cm4.x) this.C.f291086h).d(str);
    }

    @Override // kk4.t, com.tencent.mm.plugin.webview.ui.tools.widget.t3
    public void M() {
        this.C.f291089k.D = System.currentTimeMillis();
        try {
            this.f177371d.N9(this.f177382o, true, null);
        } catch (Exception e16) {
            m2.s("MicroMsg.GameFloatWebViewClient", "postBinded, jumpToActivity, ex = " + e16.getMessage(), null);
        }
        if (J(this.f177382o)) {
            return;
        }
        Uri uri = Uri.parse(this.f177382o);
        if (uri.getScheme() == null) {
            String str = this.f177382o + "http://";
            this.f177382o = str;
            uri = Uri.parse(str);
        }
        boolean zStartsWith = uri.getScheme().startsWith("http");
        MMWebView mMWebView = this.f177369b;
        if (!zStartsWith) {
            if (n3.a(this.f177382o)) {
                mMWebView.loadUrl(this.f177382o);
                return;
            } else {
                U(this.f177382o);
                return;
            }
        }
        m2.j("MicroMsg.GameFloatWebViewClient", "uri scheme not startwith http, scheme = " + uri.getScheme(), null);
        this.f177380m = new p3(this.f177388u ? "" : this.f177382o);
        this.f177388u = false;
        if (!this.f177376i && !this.f177372e.e(this.f177382o)) {
            if (L(this.f177382o)) {
                N(this.f177382o);
                this.f177383p = this.f177382o;
            }
            Y(this.f177382o, false);
            return;
        }
        if (n3.a(this.f177382o)) {
            if (L(this.f177382o)) {
                N(this.f177382o);
                return;
            } else {
                mMWebView.loadUrl(this.f177382o);
                return;
            }
        }
        m2.f("MicroMsg.GameFloatWebViewClient", "loadInitialUrl, canLoadUrl fail, url = " + this.f177382o, null);
        U(this.f177382o);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.t3
    public void N(String str) {
        WepkgVersion wepkgVersion = ((cm4.x) this.C.f291086h).f25350f;
        if (wepkgVersion == null || !wepkgVersion.f178162h) {
            this.f177369b.loadUrl(str);
        } else {
            super.N(str);
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.t3
    public void O() {
        MMWebView mMWebView = this.f177369b;
        mMWebView.removeJavascriptInterface("MicroMsg");
        mMWebView.removeJavascriptInterface("JsApi");
        try {
            mMWebView.setWebChromeClient(null);
            mMWebView.setWebViewClient(null);
            mMWebView.setOnTouchListener(null);
            mMWebView.setOnLongClickListener(null);
            mMWebView.setVisibility(8);
            mMWebView.removeAllViews();
            mMWebView.clearView();
        } catch (Exception e16) {
            m2.e("MicroMsg.GameFloatWebView", "onDestroy, set web infos to null,  ex = %s", e16.getMessage());
        }
        try {
            mMWebView.destroy();
        } catch (Exception e17) {
            m2.s("MicroMsg.GameFloatWebView", "onDestroy, viewWV destroy, ex = %s", e17.getMessage());
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.t3
    public void P(WebView webView, String str) throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        m2.j("MicroMsg.GameFloatWebView", "onPageFinished opt, url = %s, now = %d", str, Long.valueOf(jCurrentTimeMillis));
        q qVar = this.C;
        GameWebPerformanceInfo gameWebPerformanceInfo = qVar.f291089k;
        if (gameWebPerformanceInfo.F == 0) {
            gameWebPerformanceInfo.F = jCurrentTimeMillis;
        }
        d0 d0Var = qVar.f291090l;
        if (d0Var.f291028e == 0) {
            d0Var.f291028e = jCurrentTimeMillis;
        }
        if (gameWebPerformanceInfo.f64195z == 0) {
            gameWebPerformanceInfo.f64195z = jCurrentTimeMillis;
            qVar.f291091m = jCurrentTimeMillis;
        }
        this.f177369b.setVisibility(0);
        ((cm4.x) qVar.f291086h).h(webView, str);
        u uVar = qVar.f291093o.f291108f;
        uVar.getClass();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        v vVar = uVar.f291102a;
        vVar.f291105c = jCurrentTimeMillis2;
        vVar.f291106d = System.currentTimeMillis();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.t3
    public void Q(WebView webView, String str, Bitmap bitmap) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        m2.j("MicroMsg.GameFloatWebView", "onPageStarted opt, url = %s, now = %d", str, Long.valueOf(jCurrentTimeMillis));
        q qVar = this.C;
        GameWebPerformanceInfo gameWebPerformanceInfo = qVar.f291089k;
        if (gameWebPerformanceInfo.E == 0) {
            gameWebPerformanceInfo.E = jCurrentTimeMillis;
        }
        d0 d0Var = qVar.f291090l;
        if (d0Var.f291027d == 0) {
            d0Var.f291027d = jCurrentTimeMillis;
        }
        v vVar = qVar.f291093o.f291108f.f291102a;
        vVar.f291107e = null;
        vVar.f291104b = 0L;
        vVar.f291105c = 0L;
        vVar.f291106d = 0L;
        cm4.x xVar = (cm4.x) qVar.f291086h;
        xVar.getClass();
        xVar.f25346b = System.currentTimeMillis();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.t3
    public void R(gj4.m mVar) {
        m2.j("MicroMsg.GameFloatWebView", "jsapi ready", null);
        this.C.f291085g = mVar;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.t3
    public void S(v2 v2Var) {
        m2.j("MicroMsg.GameFloatWebView", "jsloader ready", null);
        this.C.getClass();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.t3
    public void T(v0 v0Var, com.tencent.mm.plugin.webview.permission.v vVar) {
        this.C.f291084f = v0Var;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.t3
    public void U(String str) {
        try {
            m2.j("MicroMsg.GameFloatWebView", "onURLFilteredOut url:%s", str);
            this.C.f291082d.removeView(this.f177369b);
        } catch (Exception unused) {
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.t3
    public boolean W(Bundle bundle) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        q qVar = this.C;
        GameWebPerformanceInfo gameWebPerformanceInfo = qVar.f291089k;
        if (gameWebPerformanceInfo.H == 0) {
            gameWebPerformanceInfo.H = jCurrentTimeMillis;
        }
        d0 d0Var = qVar.f291090l;
        if (d0Var.f291030g == 0) {
            d0Var.f291030g = jCurrentTimeMillis;
        }
        return super.W(bundle);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.t3
    public void Y(String str, boolean z16) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        q qVar = this.C;
        GameWebPerformanceInfo gameWebPerformanceInfo = qVar.f291089k;
        if (gameWebPerformanceInfo.G == 0) {
            gameWebPerformanceInfo.G = jCurrentTimeMillis;
        }
        d0 d0Var = qVar.f291090l;
        if (d0Var.f291029f == 0) {
            d0Var.f291029f = jCurrentTimeMillis;
        }
        Z(str, z16, 0);
    }

    @Override // kk4.t, com.tencent.mm.plugin.webview.ui.tools.widget.t3
    public boolean a0(String str) {
        return super.a0(str);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.t3, com.tencent.xweb.h1
    public y0 y(WebView webView, x0 x0Var) {
        if (x0Var == null || x0Var.getUrl() == null) {
            return super.y(webView, x0Var);
        }
        y0 y0VarI = ((cm4.x) this.C.f291086h).i(webView, x0Var.getUrl().toString(), x0Var);
        return y0VarI != null ? y0VarI : super.y(webView, x0Var);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.t3, com.tencent.xweb.h1
    public y0 z(WebView webView, x0 x0Var, Bundle bundle) {
        if (x0Var == null || x0Var.getUrl() == null) {
            return super.y(webView, x0Var);
        }
        y0 y0VarI = ((cm4.x) this.C.f291086h).i(webView, x0Var.getUrl().toString(), x0Var);
        return y0VarI != null ? y0VarI : super.z(webView, x0Var, bundle);
    }
}
