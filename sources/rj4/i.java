package rj4;

import android.content.Intent;
import android.net.Uri;
import android.os.Message;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.p2;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.webview.core.c3;
import com.tencent.mm.plugin.webview.core.d0;
import com.tencent.mm.plugin.webview.core.d3;
import com.tencent.mm.plugin.webview.core.e3;
import com.tencent.mm.plugin.webview.core.f3;
import com.tencent.mm.plugin.webview.core.g3;
import com.tencent.mm.plugin.webview.core.n1;
import com.tencent.mm.plugin.webview.core.p1;
import com.tencent.mm.plugin.webview.core.q0;
import com.tencent.mm.plugin.webview.core.r1;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.plugin.webview.ui.tools.ed;
import com.tencent.mm.pluginsdk.ui.tools.a5;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.xweb.WebView;
import com.tencent.xweb.x0;
import com.tencent.xweb.y0;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedList;
import java.util.Map;
import lh4.y;
import org.json.JSONArray;
import org.json.JSONObject;
import rd5.t0;
import rj1.c1;
import sj1.c0;
import sj1.e0;
import sj1.f0;
import vk4.k0;
import wk5.i0;
import wk5.n0;
import wq4.kx6;
import wq4.nh5;
import wq4.sz2;
import wq4.tz2;
import yy0.j1;

/* loaded from: classes6.dex */
public final class i extends g3 {

    /* renamed from: b, reason: collision with root package name */
    public c0 f346617b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f346618c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f346619d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f346620e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f346621f;

    /* renamed from: h, reason: collision with root package name */
    public boolean f346623h;

    /* renamed from: i, reason: collision with root package name */
    public q f346624i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f346625j;

    /* renamed from: l, reason: collision with root package name */
    public long f346627l;

    /* renamed from: n, reason: collision with root package name */
    public Boolean f346629n;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f346622g = oh5.h.a(c.f346610d);

    /* renamed from: k, reason: collision with root package name */
    public final u f346626k = new u();

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f346628m = oh5.h.a(new h(this));

    /* renamed from: o, reason: collision with root package name */
    public final n1 f346630o = new f(this);

    /* renamed from: p, reason: collision with root package name */
    public final e3 f346631p = new g(this);

    @Override // com.tencent.mm.plugin.webview.core.g3
    public int a(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        if (!y(url)) {
            c0 c0Var = this.f346617b;
            if (!kotlin.jvm.internal.o.b(url, c0Var != null ? c0Var.f356761a : null)) {
                return -1;
            }
        }
        return 10;
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public n1 b() {
        return this.f346630o;
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public d3 d() {
        return this.f346631p;
    }

    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [boolean, int] */
    @Override // com.tencent.mm.plugin.webview.core.g3
    public y0 f(WebView webview, x0 request) {
        String host;
        ?? r36;
        c0 c0VarR;
        e0 e0Var;
        y0 y0Var;
        kotlin.jvm.internal.o.g(webview, "webview");
        kotlin.jvm.internal.o.g(request, "request");
        if (this.f346617b == null) {
            return null;
        }
        String string = request.getUrl().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        boolean z16 = false;
        if (request.isForMainFrame()) {
            c0 c0Var = this.f346617b;
            if (!kotlin.jvm.internal.o.b(string, c0Var != null ? c0Var.f356761a : null)) {
                c0 c0Var2 = this.f346617b;
                if (c0Var2 != null && c0Var2.f356773m) {
                    z16 = true;
                }
                if (!z16) {
                    return null;
                }
            }
            c0 c0Var3 = this.f346617b;
            if (c0Var3 == null || (e0Var = c0Var3.f356767g) == null || (y0Var = e0Var.f356779a) == null) {
                return null;
            }
            q0 q0VarC = c();
            String strV = v();
            kotlin.jvm.internal.o.f(strV, "<get-prefetchId>(...)");
            k0 k0Var = q0VarC.U;
            k0Var.getClass();
            k0Var.f384022h = strV;
            kotlin.jvm.internal.o.d(this.f346617b);
            p1 p1Var = r1.f171936a;
            String str = z.f182616a;
            return y0Var;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strA0 = c().a0();
            if (strA0 != null && (host = Uri.parse(strA0).getHost()) != null) {
                if (x() != null) {
                    c0 c0Var4 = this.f346617b;
                    r36 = 1;
                    c0VarR = new fl1.o(string, com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.o(com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.j(host), string), y.P, p2.f89038d, com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.j(host), c0Var4 != null ? c0Var4.f356770j : null, null, null, false, c0Var4 != null ? c0Var4.f356772l : null, null, 1472, null).r();
                } else {
                    r36 = 1;
                    c0VarR = null;
                }
                if (c0VarR != null) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    u uVar = this.f346626k;
                    uVar.f346658e += jCurrentTimeMillis2 - jCurrentTimeMillis;
                    uVar.f346659f += r36;
                    e0 e0Var2 = c0VarR.f356767g;
                    if (e0Var2 != null) {
                        y0 y0Var2 = e0Var2.f356779a;
                    }
                    String str2 = c0VarR.f356766f;
                    if (!this.f346625j) {
                        this.f346625j = r36;
                        p1 p1Var2 = r1.f171936a;
                        String str3 = z.f182616a;
                    }
                    String str4 = "";
                    if (kotlin.jvm.internal.o.b(str2, "JS")) {
                        LinkedList linkedList = c().U.f384026l;
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append(request.getUrl().toString());
                        sb6.append(';');
                        e0 e0Var3 = c0VarR.f356767g;
                        String str5 = e0Var3 != null ? e0Var3.f356780b : null;
                        if (str5 != null) {
                            str4 = str5;
                        }
                        sb6.append(str4);
                        linkedList.add(sb6.toString());
                        oh5.g gVar = vj4.s.f383556a;
                        g0.INSTANCE.B(1200L, 11L, 1L);
                        vj4.s.c(8L, 1L, ((c1) x()).c(w()));
                    } else if (kotlin.jvm.internal.o.b(str2, "CSS")) {
                        LinkedList linkedList2 = c().U.f384027m;
                        StringBuilder sb7 = new StringBuilder();
                        sb7.append(request.getUrl().toString());
                        sb7.append(';');
                        e0 e0Var4 = c0VarR.f356767g;
                        String str6 = e0Var4 != null ? e0Var4.f356780b : null;
                        if (str6 != null) {
                            str4 = str6;
                        }
                        sb7.append(str4);
                        linkedList2.add(sb7.toString());
                        oh5.g gVar2 = vj4.s.f383556a;
                        g0.INSTANCE.B(1200L, 12L, 1L);
                        vj4.s.c(9L, 1L, ((c1) x()).c(w()));
                    }
                    e0 e0Var5 = c0VarR.f356767g;
                    if (e0Var5 != null) {
                        return e0Var5.f356779a;
                    }
                }
            }
            return null;
        } catch (Exception e16) {
            m2.n("MicroMsg.WebPrefetcherInterceptor", e16, "interceptRequest getCurrentUrl host", new Object[0]);
            return null;
        }
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public boolean k(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        return !y(url);
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public boolean l(int i16, String reqUrl, sz2 resp) {
        kotlin.jvm.internal.o.g(reqUrl, "reqUrl");
        kotlin.jvm.internal.o.g(resp, "resp");
        if (resp.f410300f != 38) {
            if (this.f346618c && i16 == 9) {
                c().f171881a0 = true;
            }
            return false;
        }
        if (y(reqUrl)) {
            nh5 nh5Var = resp.C;
            byte[] bArrD = nh5Var != null ? j1.d(nh5Var) : null;
            try {
                tz2 tz2Var = new tz2();
                tz2Var.parseFrom(bArrD);
                StringBuilder sb6 = new StringBuilder("overrideProcessResultL, prefetchVersion: ");
                c0 c0Var = this.f346617b;
                sb6.append(c0Var != null ? c0Var.f356765e : 0L);
                sb6.append(", verifyInfo.Version: ");
                sb6.append(tz2Var.f411170e);
                sb6.append(", redirectUrl: ");
                sb6.append(tz2Var.f411169d);
                m2.j("MicroMsg.WebPrefetcherInterceptor", sb6.toString(), null);
                c0 c0Var2 = this.f346617b;
                if ((c0Var2 != null ? c0Var2.f356765e : 0L) < tz2Var.f411170e) {
                    f0 f0VarX = x();
                    if (f0VarX != null) {
                        c0 c0Var3 = this.f346617b;
                        String str = c0Var3 != null ? c0Var3.f356763c : null;
                        String str2 = "";
                        if (str == null) {
                            str = "";
                        }
                        String str3 = c0Var3 != null ? c0Var3.f356762b : null;
                        if (str3 != null) {
                            str2 = str3;
                        }
                        ((c1) f0VarX).a(str, str2, reqUrl);
                    }
                    String str4 = tz2Var.f411169d;
                    z();
                    c().f171881a0 = true;
                    c().N();
                    if (!(str4 == null || str4.length() == 0)) {
                        reqUrl = str4;
                    }
                    c().V0(reqUrl, true, 8);
                }
            } catch (IOException e16) {
                m2.n("MicroMsg.WebPrefetcherInterceptor", e16, "parse GetA8KeyRespVerifyPrefetchInfo", new Object[0]);
            }
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public boolean m(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        c0 c0Var = this.f346617b;
        if ((!kotlin.jvm.internal.o.b(url, c0Var != null ? c0Var.f356761a : null) && !this.f346618c) || !c().N()) {
            return false;
        }
        m2.j("MicroMsg.WebPrefetcherInterceptor", "overrideReload url: %s", url);
        z();
        c().f171881a0 = true;
        c().V0(url, true, 8);
        c().f171892g.f356829l = true;
        return true;
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public boolean o(String url) throws IllegalAccessException, InstantiationException {
        String strConcat;
        String host;
        ed edVar;
        WebViewUI webViewUI;
        String str;
        String strX;
        kotlin.jvm.internal.o.g(url, "url");
        boolean zN = false;
        if (!y(url)) {
            m2.j("MicroMsg.WebPrefetcherInterceptor", "not match " + url + ", rawUrl: " + c().i() + ", prefetchResp: " + this.f346617b, null);
            z();
            return false;
        }
        this.f346625j = false;
        c0 c0Var = this.f346617b;
        if ((c0Var != null ? c0Var.f356767g : null) != null) {
            sj4.n.f356857a.b(sj4.a.f356804f, c().f171892g);
            m2.j("MicroMsg.WebPrefetcherInterceptor", "url has been cached, bizScene:" + c0Var.f356764d + ", subBizScene:" + c0Var.f356768h + ", prefetchId: " + v() + ", resp.url: %s", c0Var.f356761a);
            r rVar = r.f346650b;
            com.tencent.mm.protobuf.g gVar = c0Var.f356771k;
            q qVar = new q(rVar, new JsapiPermissionWrapper(gVar != null ? gVar.f181696a : null), c().f171880a);
            this.f346624i = qVar;
            JsapiPermissionWrapper jsapiPermissionWrapper = qVar.f346639b;
            if (jsapiPermissionWrapper != null ? jsapiPermissionWrapper.f(434) : false) {
                this.f346621f = true;
            }
            StringBuilder sb6 = new StringBuilder("initPrefetcherJsApiHandler canInjectPrefetcherJsBridge: ");
            sb6.append(this.f346621f);
            sb6.append(", controlBytes size: ");
            com.tencent.mm.protobuf.g gVar2 = c0Var.f356771k;
            sb6.append(gVar2 != null ? Integer.valueOf(gVar2.f181696a.length) : null);
            m2.j("MicroMsg.WebPrefetcherInterceptor", sb6.toString(), null);
            if (this.f346621f) {
                q qVar2 = this.f346624i;
                if (qVar2 != null && qVar2.f346645h && !qVar2.f346647j) {
                    qVar2.f346647j = true;
                    MMWebView mMWebView = qVar2.f346640c;
                    String randomStr = mMWebView != null ? mMWebView.getRandomStr() : null;
                    if (randomStr == null || randomStr.length() == 0) {
                        strX = x8.X(16);
                        kotlin.jvm.internal.o.f(strX, "getRandomString(...)");
                    } else {
                        kotlin.jvm.internal.o.d(mMWebView);
                        strX = mMWebView.getRandomStr();
                        if (strX == null) {
                            strX = "";
                        }
                    }
                    qVar2.f346648k = strX;
                    m2.j("MicroMsg.WebPrefetcherJsApiHandler", "setDigestVerify isDigestVerify: " + qVar2.f346647j + ", randomStr: " + qVar2.f346648k + ", hashCode: " + qVar2.hashCode(), null);
                }
                q qVar3 = this.f346624i;
                if (qVar3 != null) {
                    qVar3.f346649l = true;
                }
                kotlin.jvm.internal.o.d(qVar3);
                q0 q0VarC = c();
                int i16 = s.f346652a;
                MMWebView wv5 = q0VarC.f171880a;
                kotlin.jvm.internal.o.g(wv5, "wv");
                try {
                    m2.j("MicroMsg.WebPrefetcherJsLoader", "injectWebPrefetcherJsBridge", null);
                    MMWebView mMWebView2 = qVar3.f346640c;
                    if (mMWebView2 != null) {
                        mMWebView2.addJavascriptInterface(qVar3, "__wxPrefetcher");
                    }
                    wv5.evaluateJavascript("window.__wx_web_prefetcher_js_isLoaded = 'loaded';", null);
                } catch (Exception e16) {
                    m2.n("MicroMsg.WebPrefetcherJsLoader", e16, "injectWebPrefetcherJsBridge exception", new Object[0]);
                }
                InputStream inputStream = c0Var.f356767g.f356779a.f204628f;
                StringBuilder sb7 = new StringBuilder("<script>");
                m2.j("MicroMsg.WebPrefetcherJsLoader", "getWebPrefetcherJs path: %s", "jsapi/WebPrefetcherWebView.js");
                try {
                    str = new String(wm5.d.c(a3.f181960a.getAssets().open("jsapi/WebPrefetcherWebView.js")), wk5.c.f393260a);
                } catch (Exception e17) {
                    m2.n("MicroMsg.WebPrefetcherJsLoader", e17, "getWebPrefetcherJs exception", new Object[0]);
                    str = "";
                }
                sb7.append(str);
                sb7.append("</script>");
                byte[] bytes = sb7.toString().getBytes(wk5.c.f393260a);
                kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
                kotlin.jvm.internal.o.d(inputStream);
                a5 a5Var = new a5(byteArrayInputStream, inputStream);
                m2.j("MicroMsg.WebPrefetcherInterceptor", "updatePrefetchResp origin: %s, prefetch: %s, merged: %s", Integer.valueOf(inputStream.available()), Integer.valueOf(byteArrayInputStream.available()), Integer.valueOf(a5Var.available()));
                c0Var.f356767g.f356779a.f204628f = a5Var;
                this.f346617b = c0Var;
            } else {
                this.f346617b = c0Var;
            }
            c0 c0Var2 = this.f346617b;
            String str2 = c0Var2 != null ? c0Var2.f356770j : null;
            if (!(str2 == null || n0.K(str2))) {
                c().f171880a.addJavascriptInterface(new d(str2, this), "wxPrefetcherClient");
            }
            sj4.i.a(sj4.h.f356848h, url, c0Var.f356761a, c0Var.f356769i, c0Var.f356764d, c0Var.f356768h);
            q0 q0VarC2 = c();
            String str3 = c0Var.f356774n;
            strConcat = str3 != null ? str3 : "";
            q qVar4 = this.f346624i;
            JsapiPermissionWrapper jsapiPermissionWrapper2 = qVar4 != null ? qVar4.f346639b : null;
            c3 c3Var = (c3) q0VarC2;
            if ((strConcat.length() > 0) && (edVar = c3Var.T0) != null && (webViewUI = edVar.f174070e) != null && edVar.f174071f != null && webViewUI.f173779o2 != null && jsapiPermissionWrapper2 != null) {
                try {
                    JSONArray jSONArrayOptJSONArray = new JSONObject(strConcat).optJSONArray("uiConfigs");
                    if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                        int length = jSONArrayOptJSONArray.length();
                        for (int i17 = 0; i17 < length; i17++) {
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i17);
                            if (jSONObjectOptJSONObject != null) {
                                edVar.b(jSONObjectOptJSONObject.optString("func"), jSONObjectOptJSONObject.optJSONObject("data"), jsapiPermissionWrapper2);
                            }
                        }
                    }
                } catch (Exception e18) {
                    m2.n("MicroMsg.WebViewUIStyleHelper", e18, "configWebPrefetchUIStyle exception", new Object[0]);
                }
            }
            q0 q0VarC3 = c();
            String url2 = c0Var.f356761a;
            kotlin.jvm.internal.o.f(url2, "url");
            Map map = c0Var.f356767g.f356779a.f204627e;
            m2.j(q0VarC3.U(), "WebView-Trace loadCacheUrl#" + q0VarC3.V() + " baseUrl " + url2, null);
            q0VarC3.C = url2;
            q0VarC3.f171916s = true;
            q0VarC3.J(q0VarC3.f171897i0);
            q0VarC3.U.a("clientLoadUrl", System.currentTimeMillis());
            q0VarC3.f171880a.loadUrl(url2, map);
            q0VarC3.Q0(url2);
            q0VarC3.J(q0VarC3.f171895h0);
            ((t0) t0.f344539d).B(new d0(q0VarC3));
            q0 q0VarC4 = c();
            String url3 = c0Var.f356761a;
            kotlin.jvm.internal.o.f(url3, "url");
            q0.W0(q0VarC4, url3, false, 10, 2, null);
            this.f346618c = true;
            c().U.f384021g = this.f346618c;
            c().U.f384028n.putAll(c0Var.f356767g.f356779a.f204627e);
            oh5.g gVar3 = vj4.s.f383556a;
            g0.INSTANCE.B(1200L, 10L, 1L);
            f0 f0VarX = x();
            vj4.s.c(7L, 1L, f0VarX != null ? ((c1) f0VarX).c(w()) : 0);
            u uVar = this.f346626k;
            uVar.f346654a = true;
            uVar.getClass();
            uVar.f346655b = url;
            uVar.f346656c = c0Var;
            this.f346626k.f346657d = this.f346627l;
        } else {
            c().U.f384021g = false;
            sj4.n.f356857a.b(sj4.a.f356804f, c().f171892g);
            m2.j("MicroMsg.WebPrefetcherInterceptor", "async geta8key:".concat(url), null);
            ((c1) x()).getClass();
            kx6 kx6VarA = fl1.p.a(url, null);
            String str4 = kx6VarA != null ? kx6VarA.f403578i : null;
            strConcat = str4 != null ? str4 : "";
            if (strConcat.length() == 0) {
                strConcat = url;
            }
            m2.j("MicroMsg.WebPrefetcherInterceptor", "async geta8key respUrl:".concat(strConcat), null);
            if (!ue.e.c(strConcat, "http", true)) {
                strConcat = "http://".concat(url);
            }
            sj4.i.a(sj4.h.f356849i, url, strConcat, 0, 0, 0);
            c().f171880a.loadUrl(strConcat);
            q0.W0(c(), strConcat, false, 10, 2, null);
        }
        this.f346619d = true;
        if (x() != null && !n0.K(url) && (host = Uri.parse(url).getHost()) != null) {
            zN = rj1.f0.f346482i.n(host, false);
        }
        this.f346620e = zN;
        c().U.f384019e = this.f346619d;
        c().U.f384020f = this.f346620e;
        c().U.f384026l.clear();
        c().U.f384027m.clear();
        return true;
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public boolean p(String url, Intent intent) {
        kotlin.jvm.internal.o.g(url, "url");
        if (i0.w(url, "http", false)) {
            sj4.n nVar = sj4.n.f356857a;
            sj4.d controllerInfo = c().f171892g;
            kotlin.jvm.internal.o.g(controllerInfo, "controllerInfo");
            long j16 = controllerInfo.f356822e;
            boolean z16 = true;
            if (j16 - controllerInfo.f356821d > 50000) {
                m2.s("MicroMsg.WebViewPrefetchTestReportUtil", "checkValid WebViewUI create cost invalid, create: %d, start: %d", Long.valueOf(j16), Long.valueOf(controllerInfo.f356821d));
                oh5.g gVar = vj4.s.f383556a;
                g0.INSTANCE.B(1281L, 14L, 1L);
                controllerInfo.f356829l = true;
                z16 = false;
            }
            if (z16) {
                if (y(url)) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    f0 f0VarX = x();
                    c0 c0VarB = f0VarX != null ? ((c1) f0VarX).b(url, v()) : null;
                    this.f346627l = System.currentTimeMillis() - jCurrentTimeMillis;
                    if ((c0VarB != null ? c0VarB.f356767g : null) != null) {
                        this.f346617b = c0VarB;
                        q0 q0VarC = c();
                        sj4.b bVar = sj4.b.f356814h;
                        sj4.d dVar = q0VarC.f171892g;
                        dVar.getClass();
                        dVar.f356831n = bVar;
                    } else {
                        q0 q0VarC2 = c();
                        sj4.b bVar2 = sj4.b.f356813g;
                        sj4.d dVar2 = q0VarC2.f171892g;
                        dVar2.getClass();
                        dVar2.f356831n = bVar2;
                    }
                } else {
                    z();
                    q0 q0VarC3 = c();
                    sj4.b bVar3 = sj4.b.f356812f;
                    sj4.d dVar3 = q0VarC3.f171892g;
                    dVar3.getClass();
                    dVar3.f356831n = bVar3;
                }
                nVar.b(sj4.a.f356803e, c().f171892g);
            }
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public f3 q(WebView webView, x0 request) {
        kotlin.jvm.internal.o.g(webView, "webView");
        kotlin.jvm.internal.o.g(request, "request");
        q0 q0VarC = c();
        if (request.isForMainFrame() && request.getUrl() != null && q0VarC.N()) {
            m2.j("MicroMsg.WebPrefetcherInterceptor", "shouldOverride url exitTmpl %s", request.getUrl());
            z();
        }
        return super.q(webView, request);
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public boolean s(int i16, boolean z16, String reqUrl, String fullUrl) {
        kotlin.jvm.internal.o.g(reqUrl, "reqUrl");
        kotlin.jvm.internal.o.g(fullUrl, "fullUrl");
        return !z16 && i16 == 10;
    }

    public final String v() {
        return (String) ((oh5.n) this.f346628m).getValue();
    }

    public final String w() {
        return c().i();
    }

    public final f0 x() {
        return (f0) ((oh5.n) this.f346622g).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean y(java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rj4.i.y(java.lang.String):boolean");
    }

    public final void z() {
        m2.j("MicroMsg.WebPrefetcherInterceptor", "resetPrefetchInfo", null);
        this.f346617b = null;
        this.f346618c = false;
        this.f346619d = false;
        this.f346620e = false;
        this.f346621f = false;
        this.f346629n = null;
        q qVar = this.f346624i;
        if (qVar != null) {
            q3 q3Var = qVar.f346641d;
            if (q3Var != null) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 3;
                messageObtain.obj = null;
                q3Var.sendMessage(messageObtain);
            }
            MMWebView mMWebView = qVar.f346640c;
            if (mMWebView != null) {
                mMWebView.removeJavascriptInterface("__wxPrefetcher");
            }
        }
        this.f346624i = null;
        u uVar = this.f346626k;
        uVar.f346657d = 0L;
        uVar.f346658e = 0L;
        uVar.f346659f = 0;
    }
}
