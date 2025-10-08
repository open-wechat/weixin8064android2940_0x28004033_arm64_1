package gj4;

import com.tencent.mm.plugin.webview.ui.tools.widget.t3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.xweb.WebView;
import java.io.IOException;
import java.util.HashMap;
import org.json.JSONException;

/* loaded from: classes6.dex */
public class v2 {

    /* renamed from: f */
    public static int f247532f = -1;

    /* renamed from: g */
    public static String f247533g;

    /* renamed from: h */
    public static final String f247534h = vj0.b.e() + "/jscache/";

    /* renamed from: a */
    public WebView f247535a;

    /* renamed from: b */
    public m f247536b;

    /* renamed from: c */
    public u2 f247537c;

    /* renamed from: d */
    public final boolean f247538d;

    /* renamed from: e */
    public boolean f247539e = false;

    public v2(WebView webView, m mVar, u2 u2Var, boolean z16) {
        this.f247535a = webView;
        this.f247536b = mVar;
        this.f247537c = u2Var;
        this.f247538d = z16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsLoader", "JsLoader <init>, jsapi: %d, this: %d", Integer.valueOf(mVar.hashCode()), Integer.valueOf(hashCode()));
    }

    public static boolean c(WebView webView) {
        com.tencent.mm.plugin.webview.core.p1 p1Var = com.tencent.mm.plugin.webview.core.r1.f171936a;
        if (((Boolean) ((oh5.n) com.tencent.mm.plugin.webview.core.r1.f171937b).getValue()).booleanValue()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsLoader", "local disableWXJSCodeCache", null);
            return false;
        }
        if (f247532f == -1) {
            f247532f = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_xweb_code_cache, 0);
        }
        if ((f247532f & 1) != 0) {
            return webView.v(2002);
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return false;
    }

    public void a(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsLoader", "auth url: %s", str);
        if (this.f247535a == null || this.f247536b == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsLoader", "auth, viewWV or jsapi is null", null);
            return;
        }
        HashMap map = new HashMap();
        map.put("state", "authorized");
        if (str != null) {
            map.put("fullUrl", str);
        }
        this.f247536b.z0(true);
        this.f247536b.g0("sys:auth", map, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b() throws org.json.JSONException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 414
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gj4.v2.b():void");
    }

    public void d() throws JSONException {
        m mVar;
        MMWebView mMWebView;
        u2 u2Var;
        if (this.f247535a == null || (mVar = this.f247536b) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsLoader", "ready, viewWV or jsapi is null", null);
            return;
        }
        if (mVar.f247423a == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiHandler", "jsapi init wv is null", null);
        } else {
            mVar.B0();
            mVar.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + x2.c("sys:init", null, mVar.f247439q, mVar.f247440r) + ")", new s0(mVar));
            mVar.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + x2.c("sys:bridged", null, mVar.f247439q, mVar.f247440r) + ")", new c1(mVar));
            mVar.z0(true);
            mVar.p();
            if (!x8.K0(mVar.M) && (mMWebView = mVar.f247423a) != null) {
                mMWebView.evaluateJavascript(mVar.u(mVar.M, mVar.N), null);
                mVar.M = null;
                mVar.N = 0;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsLoader", "jsapi init done", null);
        if (w2.a()) {
            try {
                String str = new String(wm5.d.c(com.tencent.mm.sdk.platformtools.a3.f181960a.getAssets().open("jsapi/vconsole.js")));
                WebView webView = this.f247535a;
                if (webView != null) {
                    webView.evaluateJavascript(str, null);
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsLoader", e16, "openVConsole", new Object[0]);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsLoader", "onTimerExpired, js loaded ret = %b", Boolean.valueOf(this.f247539e));
        if (this.f247539e && (u2Var = this.f247537c) != null) {
            t3 t3Var = ((com.tencent.mm.plugin.webview.ui.tools.widget.t2) u2Var).f177367a;
            t3Var.R(t3Var.f177374g);
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.idkeyStat(156L, 1L, 1L, false);
        if (this.f247539e) {
            return;
        }
        g0Var.idkeyStat(156L, 0L, 1L, false);
    }
}
