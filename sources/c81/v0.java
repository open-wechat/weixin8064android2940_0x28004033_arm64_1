package c81;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.URLUtil;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.utils.n4;
import com.tencent.mm.plugin.webview.WebViewTransHelper;
import com.tencent.mm.plugin.webview.core.c3;
import com.tencent.mm.plugin.webview.ui.tools.jd;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import com.tencent.xweb.WebView;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public final class v0 extends c3 implements com.tencent.mm.plugin.appbrand.jsapi.webview.l, s1 {
    public final int K1;
    public final String L1;
    public final String M1;
    public final String N1;
    public final int O1;
    public final String P1;
    public final String Q1;
    public final oh5.g R1;
    public com.tencent.mm.plugin.appbrand.jsapi.webview.o S1;
    public m T1;
    public v U1;
    public di5.l V1;
    public WebViewTransHelper W1;
    public final boolean X1;
    public String Y1;
    public String Z1;

    /* renamed from: a2 */
    public final w f20802a2;

    /* renamed from: b2 */
    public final u0 f20803b2;

    public v0(MMWebView viewWV, int i16, int i17, String getA8KeyMsgUsername, String getA8keyMsgTalkerName, String msgId, int i18, String sceneNote, String weAppUserName) {
        kotlin.jvm.internal.o.g(viewWV, "viewWV");
        kotlin.jvm.internal.o.g(getA8KeyMsgUsername, "getA8KeyMsgUsername");
        kotlin.jvm.internal.o.g(getA8keyMsgTalkerName, "getA8keyMsgTalkerName");
        kotlin.jvm.internal.o.g(msgId, "msgId");
        kotlin.jvm.internal.o.g(sceneNote, "sceneNote");
        kotlin.jvm.internal.o.g(weAppUserName, "weAppUserName");
        yb0.g2 g2Var = new yb0.g2(null, false, false, false, false, 0, false, 127, null);
        g2Var.f433525f = i16;
        super(viewWV, null, g2Var, null, w0.f20806b, 2, null);
        this.K1 = i17;
        this.L1 = getA8KeyMsgUsername;
        this.M1 = getA8keyMsgTalkerName;
        this.N1 = msgId;
        this.O1 = i18;
        this.P1 = sceneNote;
        this.Q1 = weAppUserName;
        this.R1 = oh5.h.a(new d0(this));
        this.X1 = true;
        this.f20802a2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_appbrand_cover_webview_remove_clear_history_logic, 1) == 1 ? new a0(this) : new c0(this);
        this.f20803b2 = new u0(this, viewWV);
    }

    public static final void B1(v0 v0Var, String str) {
        v0Var.getClass();
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("useJs", true);
        intent.putExtra("geta8key_username", v0Var.M1);
        intent.putExtra("geta8key_msg_scene", v0Var.K1);
        intent.putExtra("msgUsername", v0Var.L1);
        intent.putExtra("serverMsgID", v0Var.N1);
        intent.putExtra("weapp_scene", v0Var.O1);
        intent.putExtra("weapp_scene_note", v0Var.P1);
        intent.putExtra("weapp_username", v0Var.Q1);
        com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar = v0Var.S1;
        if (oVar == null) {
            kotlin.jvm.internal.o.o("mView");
            throw null;
        }
        intent.putExtra("geta8key_open_webview_appid", oVar.getAppId());
        com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar2 = v0Var.S1;
        if (oVar2 == null) {
            kotlin.jvm.internal.o.o("mView");
            throw null;
        }
        h21.f fVarW0 = oVar2.getPageView().W0();
        intent.putExtra("KSetHiddenOnCaptureAsDefault", fVarW0 != null && "hidden".equals(fVarW0.f258331p));
        v0Var.j(intent);
        if (v0Var.E0 != null) {
            v0Var.s0(str);
        }
    }

    @Override // com.tencent.xweb.h1
    public com.tencent.xweb.y0 A(WebView webView, String str) {
        if (!(str == null || str.length() == 0)) {
            try {
                Uri uri = Uri.parse(str);
                kotlin.jvm.internal.o.f(uri, "parse(...)");
                return D1(uri);
            } catch (Exception e16) {
                m2.e(C1(), "shouldInterceptRequest called as legacy method, try intercept gif but get exception:" + e16, null);
            }
        }
        return null;
    }

    public final String C1() {
        return (String) this.R1.getValue();
    }

    public final com.tencent.xweb.y0 D1(Uri uri) {
        byte[] bArr;
        com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar = this.S1;
        if (oVar == null) {
            kotlin.jvm.internal.o.o("mView");
            throw null;
        }
        if (!oVar.k()) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            return null;
        }
        if (!kotlin.jvm.internal.o.b(uri.getScheme(), "wagame")) {
            return null;
        }
        if (!kotlin.jvm.internal.o.b(uri.getPath(), "/getemoticon") && !kotlin.jvm.internal.o.b(uri.getPath(), "getemoticon")) {
            return null;
        }
        String queryParameter = uri.getQueryParameter("md5");
        String queryParameter2 = uri.getQueryParameter("encrypturl");
        String queryParameter3 = uri.getQueryParameter("aeskey");
        if ((queryParameter == null || queryParameter.length() == 0) || !this.Q.c().f(414) || (bArr = (byte[]) kotlinx.coroutines.l.f(null, new h0(queryParameter, queryParameter2, queryParameter3, null), 1, null)) == null) {
            return null;
        }
        return new com.tencent.xweb.y0("image/gif", ProtocolPackage.ServerEncoding, new ByteArrayInputStream(bArr));
    }

    public final void E1(boolean z16) {
        com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar = this.S1;
        n4 n4Var = null;
        if (oVar == null) {
            kotlin.jvm.internal.o.o("mView");
            throw null;
        }
        p5 pageView = oVar.getPageView();
        if (pageView != null) {
            AppBrandRuntime runtime = pageView.getRuntime();
            if (runtime == null) {
                m2.s("MicroMsg.AppBrand.SafeScreenShotRecordSwitcher", "get, runtime is null", null);
            } else {
                n4Var = runtime.K1;
            }
            if (n4Var == null) {
                return;
            }
            if (z16) {
                j0 j0Var = new j0(this);
                this.V1 = j0Var;
                n4Var.f85269d.add(j0Var);
            }
            n1().b(n4Var.f85268c, jd.f174827f);
        }
    }

    @Override // com.tencent.mm.plugin.webview.core.c3, com.tencent.mm.plugin.webview.core.q0
    public void F0() {
        super.F0();
        gj4.m mVarG0 = g0();
        com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar = this.S1;
        if (oVar == null) {
            kotlin.jvm.internal.o.o("mView");
            throw null;
        }
        mVarG0.B = oVar.getAppId();
        gj4.m mVarG02 = g0();
        com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar2 = this.S1;
        if (oVar2 == null) {
            kotlin.jvm.internal.o.o("mView");
            throw null;
        }
        p5 pageView = oVar2.getPageView();
        mVarG02.C = pageView != null ? pageView.e1() : null;
    }

    @Override // com.tencent.mm.plugin.webview.core.q0
    public boolean H(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        if (url.length() == 0) {
            return true;
        }
        if (URLUtil.isAboutUrl(url)) {
            return false;
        }
        if (URLUtil.isFileUrl(url)) {
            return kotlin.jvm.internal.o.b("file:///android_asset/jsapi/wxjs.js", url);
        }
        Uri uri = Uri.parse(url);
        String host = uri.getHost();
        if (host == null || host.length() == 0) {
            return true;
        }
        String host2 = uri.getHost();
        if (host2 == null) {
            host2 = "";
        }
        kotlin.jvm.internal.o.f(ue.t.a(), "getSelfIp(...)");
        return !wk5.n0.y(host2, r0, false);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.l
    public void H0(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar = this.S1;
        if (oVar == null) {
            kotlin.jvm.internal.o.o("mView");
            throw null;
        }
        MMWebView webView = oVar.getWebView();
        if (webView != null) {
            webView.evaluateJavascript(str, new e0(this));
        }
    }

    @Override // com.tencent.mm.plugin.webview.core.c3, com.tencent.mm.plugin.webview.core.q0
    public boolean J0(WebView webView, String url) {
        kotlin.jvm.internal.o.g(webView, "webView");
        kotlin.jvm.internal.o.g(url, "url");
        if (!wk5.i0.w(url, "file:///android_asset", false)) {
            return super.J0(webView, url);
        }
        m2.s(C1(), "overrideUrl found ".concat(url), null);
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.l
    public void a(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        this.f20802a2.a(str);
    }

    @Override // com.tencent.mm.plugin.webview.core.c3
    public boolean h1(String str) {
        boolean z16 = false;
        if (str != null && ue.e.c(str, "weixin://dl/", true)) {
            z16 = true;
        }
        if (z16 && this.X1) {
            return true;
        }
        return super.h1(str);
    }

    @Override // com.tencent.mm.plugin.webview.core.c3, com.tencent.xweb.h1
    public void l(WebView view, String url, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(url, "url");
        LinkedList linkedList = new LinkedList();
        boolean z17 = false;
        if (URLUtil.isAboutUrl(url)) {
            linkedList.add(new IDKey(1097, 2, 1));
            linkedList.add(new IDKey(1097, 6, 1));
        } else if (wk5.i0.w(url, "file:///android_asset/", false)) {
            linkedList.add(new IDKey(1097, 4, 1));
            linkedList.add(new IDKey(1097, 6, 1));
        } else if (!URLUtil.isNetworkUrl(url)) {
            linkedList.add(new IDKey(1097, 6, 1));
        }
        if (URLUtil.isAboutUrl(view.getUrl())) {
            linkedList.add(new IDKey(1097, 1, 1));
            linkedList.add(new IDKey(1097, 5, 1));
        } else {
            String url2 = view.getUrl();
            if (url2 != null && wk5.i0.w(url2, "file:///android_asset/", false)) {
                linkedList.add(new IDKey(1097, 3, 1));
                linkedList.add(new IDKey(1097, 5, 1));
            } else if (!URLUtil.isNetworkUrl(view.getUrl())) {
                linkedList.add(new IDKey(1097, 5, 1));
            }
        }
        if (!linkedList.isEmpty()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.j(new ArrayList(linkedList), false, false);
        }
        if (!URLUtil.isAboutUrl(view.getUrl())) {
            String url3 = view.getUrl();
            if (url3 != null && wk5.i0.w(url3, "file:///android_asset/", false)) {
                z17 = true;
            }
            if (!z17) {
                super.l(view, url, z16);
                return;
            }
        }
        m2.e(C1(), "WebView-Trace doUpdateVisitedHistory, url = " + url + ", wvUrl = " + view.getUrl() + ", isReload = " + z16 + ". invalid view.url", null);
    }

    @Override // com.tencent.mm.plugin.webview.core.c3, com.tencent.xweb.h1
    public void n(WebView webView, String str) {
        super.n(webView, str);
        com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar = this.S1;
        if (oVar != null) {
            oVar.o0(str);
        } else {
            kotlin.jvm.internal.o.o("mView");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.webview.core.c3, com.tencent.xweb.h1
    public void o(WebView webView, String str) {
        super.o(webView, str);
        com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar = this.S1;
        if (oVar != null) {
            oVar.y0(str);
        } else {
            kotlin.jvm.internal.o.o("mView");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.webview.core.q0
    public Object o0(gj4.m jsapi) {
        kotlin.jvm.internal.o.g(jsapi, "jsapi");
        return new n(this);
    }

    @Override // com.tencent.mm.plugin.webview.core.c3, com.tencent.xweb.h1
    public void p(WebView view, String url, Bitmap bitmap) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(url, "url");
        super.p(view, url, bitmap);
        com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar = this.S1;
        if (oVar != null) {
            oVar.z(url);
        } else {
            kotlin.jvm.internal.o.o("mView");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.l
    public void postMessage(String str) {
    }

    @Override // com.tencent.mm.plugin.webview.core.c3, com.tencent.mm.plugin.webview.core.q0, com.tencent.xweb.h1
    public void q(WebView webView, int i16, String str, String str2) {
        super.q(webView, i16, str, str2);
        com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar = this.S1;
        if (oVar != null) {
            oVar.f0(str2, i16, str);
        } else {
            kotlin.jvm.internal.o.o("mView");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.webview.core.c3, com.tencent.mm.plugin.webview.core.q0
    public void r0() {
        F(new g0(this));
        super.r0();
    }

    @Override // com.tencent.mm.plugin.webview.core.q0, com.tencent.xweb.h1
    public void t(WebView webView, com.tencent.xweb.x0 x0Var, com.tencent.xweb.y0 y0Var) {
        super.t(webView, x0Var, y0Var);
        com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar = this.S1;
        if (oVar != null) {
            oVar.F(x0Var, y0Var);
        } else {
            kotlin.jvm.internal.o.o("mView");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.webview.core.c3, com.tencent.mm.plugin.webview.core.q0
    public com.tencent.xweb.y0 u0(WebView webview, com.tencent.xweb.x0 request, Bundle bundle) {
        kotlin.jvm.internal.o.g(webview, "webview");
        kotlin.jvm.internal.o.g(request, "request");
        int i16 = bundle != null ? bundle.getInt("resourceType") : 0;
        if (i16 == 1 || i16 == 7) {
            com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar = this.S1;
            if (oVar == null) {
                kotlin.jvm.internal.o.o("mView");
                throw null;
            }
            oVar.S(a0(), request);
        }
        return super.u0(webview, request, bundle);
    }

    @Override // com.tencent.mm.plugin.webview.core.c3
    public boolean u1() {
        com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar = this.S1;
        if (oVar != null) {
            return oVar.I();
        }
        kotlin.jvm.internal.o.o("mView");
        throw null;
    }
}
