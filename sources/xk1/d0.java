package xk1;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Process;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.ui.TmplWebViewMMUI;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.v1;
import com.tencent.mm.plugin.webview.core.BaseWebViewController$ControllerAction;
import com.tencent.mm.plugin.webview.core.BaseWebViewController$Inject;
import com.tencent.mm.plugin.webview.core.c3;
import com.tencent.mm.plugin.webview.core.q0;
import com.tencent.mm.plugin.webview.model.w5;
import com.tencent.mm.plugin.webview.ui.tools.q3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.mm.ui.x2;
import com.tencent.xweb.WebView;
import gj4.v2;
import gj4.y2;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import wq4.m96;
import wq4.sz2;
import wq4.sz4;
import xk1.d0;
import yb0.g2;

/* loaded from: classes6.dex */
public final class d0 extends c3 {

    /* renamed from: f2 */
    public static final c f424364f2 = new c(null);
    public final m96 K1;
    public final oh5.g L1;
    public final com.tencent.mm.plugin.brandservice.ui.timeline.preload.e0 M1;
    public long N1;
    public long O1;
    public long P1;
    public boolean Q1;
    public boolean R1;
    public final long S1;
    public final oh5.g T1;
    public String U1;
    public String V1;
    public boolean W1;
    public final String X1;
    public final List Y1;
    public final String Z1;

    /* renamed from: a2 */
    public boolean f424365a2;

    /* renamed from: b2 */
    public final HashSet f424366b2;

    /* renamed from: c2 */
    public boolean f424367c2;

    /* renamed from: d2 */
    public boolean f424368d2;

    /* renamed from: e2 */
    public final Runnable f424369e2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(m96 tmplParams, MMWebView viewWV) {
        super(viewWV, new w5(), new g2(null, false, false, false, false, 0, false, 127, null));
        kotlin.jvm.internal.o.g(tmplParams, "tmplParams");
        kotlin.jvm.internal.o.g(viewWV, "viewWV");
        this.K1 = tmplParams;
        this.L1 = oh5.h.a(new d(this));
        com.tencent.mm.plugin.brandservice.ui.timeline.preload.e0 e0Var = new com.tencent.mm.plugin.brandservice.ui.timeline.preload.e0();
        e0Var.f88859a = tmplParams;
        this.M1 = e0Var;
        this.Q1 = true;
        this.S1 = 5000L;
        this.T1 = oh5.h.a(new w(this, viewWV));
        this.X1 = "__tmpl_webview_inject_data";
        e0 e0Var2 = viewWV instanceof e0 ? (e0) viewWV : null;
        if (e0Var2 != null) {
            e0Var2.setValidUrlProxy(new a(this));
            e0Var2.setCurrentUrlProxy(new b(this));
        }
        List list = this.f171925w0;
        list.addAll(ph5.c0.i(new com.tencent.mm.plugin.webview.core.e(new BaseWebViewController$ControllerAction() { // from class: com.tencent.mm.plugin.brandservice.ui.timeline.preload.ui.MpWebViewController$UpdateData
            @Override // com.tencent.mm.plugin.webview.core.BaseWebViewController$ControllerAction
            public boolean verify() {
                q0 controller = getController();
                o.e(controller, "null cannot be cast to non-null type com.tencent.mm.plugin.brandservice.ui.timeline.preload.ui.MpWebViewController");
                return waitFor(-102) && waitFor(-111);
            }
        }, new i(this)), new com.tencent.mm.plugin.webview.core.e(new BaseWebViewController$ControllerAction() { // from class: com.tencent.mm.plugin.brandservice.ui.timeline.preload.ui.MpWebViewController$StartPreload
            @Override // com.tencent.mm.plugin.webview.core.BaseWebViewController$ControllerAction
            public boolean verify() {
                q0 controller = getController();
                o.e(controller, "null cannot be cast to non-null type com.tencent.mm.plugin.brandservice.ui.timeline.preload.ui.MpWebViewController");
                return waitFor(((d0) controller).f171893g0);
            }
        }, new k(this)), new com.tencent.mm.plugin.webview.core.e(new BaseWebViewController$ControllerAction() { // from class: com.tencent.mm.plugin.brandservice.ui.timeline.preload.ui.MpWebViewController$PreloadNext
            @Override // com.tencent.mm.plugin.webview.core.BaseWebViewController$ControllerAction
            public boolean verify() {
                q0 controller = getController();
                o.e(controller, "null cannot be cast to non-null type com.tencent.mm.plugin.brandservice.ui.timeline.preload.ui.MpWebViewController");
                return waitFor(-130);
            }
        }, new l(this)), new com.tencent.mm.plugin.webview.core.e(new BaseWebViewController$ControllerAction() { // from class: com.tencent.mm.plugin.brandservice.ui.timeline.preload.ui.MpWebViewController$NotifyAuth
            @Override // com.tencent.mm.plugin.webview.core.BaseWebViewController$ControllerAction
            public boolean verify() {
                q0 controller = getController();
                o.e(controller, "null cannot be cast to non-null type com.tencent.mm.plugin.brandservice.ui.timeline.preload.ui.MpWebViewController");
                return waitFor(-102) && ((waitFor(((d0) controller).f171891f0) && waitFor(-121)) || waitFor(-122));
            }
        }, new m(this)), new com.tencent.mm.plugin.webview.core.e(new BaseWebViewController$ControllerAction() { // from class: com.tencent.mm.plugin.brandservice.ui.timeline.preload.ui.MpWebViewController$ForceUrl
            @Override // com.tencent.mm.plugin.webview.core.BaseWebViewController$ControllerAction
            public boolean verify() {
                q0 controller = getController();
                o.e(controller, "null cannot be cast to non-null type com.tencent.mm.plugin.brandservice.ui.timeline.preload.ui.MpWebViewController");
                return (waitFor(-103) || waitFor(-113) || waitFor(-124)) && waitFor(((d0) controller).f171893g0);
            }
        }, new n(this))));
        this.Y1 = list;
        this.Z1 = "__tmpl_webview_inject_data.__getString()";
        this.f424366b2 = new HashSet();
        this.f424369e2 = new p(this);
    }

    public static final String G1(y2 y2Var) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("performance", (String) y2Var.f247333a.get("performance"));
        jSONObject.put("injectPageDataResult", (String) y2Var.f247333a.get("injectPageDataResult"));
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    @Override // com.tencent.mm.plugin.webview.core.c3, com.tencent.mm.plugin.webview.core.q0
    public boolean A0() {
        return false;
    }

    public final String B1() {
        return (String) ((oh5.n) this.L1).getValue();
    }

    public final sz4 C1() {
        return (sz4) ((oh5.n) this.T1).getValue();
    }

    public final void D1(String forceUrl) {
        kotlin.jvm.internal.o.g(forceUrl, "forceUrl");
        m2.j(B1(), "loadForceUrl", null);
        this.M1.f88882l0 = true;
        H1();
        if (com.tencent.mm.plugin.brandservice.ui.timeline.preload.g0.a().getBoolean("preload_tmpl_test_noredir", false)) {
            return;
        }
        N();
        this.f171881a0 = true;
        V0(E1(forceUrl), true, 8);
    }

    public final String E1(String str) {
        return vk4.i.b(vk4.i.d(vk4.i.d(vk4.i.d(str, "fasttmpl_flag", false, 2, null), "fasttmpl_type", false, 2, null), "fasttmpl_fullversion", false, 2, null), "forceh5", "1");
    }

    public final void F1(String str) {
        vk4.k0 k0Var = this.U;
        com.tencent.mm.plugin.brandservice.ui.timeline.preload.e0 e0Var = this.M1;
        m2.j(B1(), "notifyPageInfo pageInfo:" + str, null);
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = new JSONObject(jSONObject.optString("performance"));
            long jOptLong = jSONObject2.optLong("compileTime");
            long jOptLong2 = jSONObject2.optLong("receivePageDataTimestamp");
            long jOptLong3 = jSONObject2.optLong("firstScreenTimestamp");
            long jOptLong4 = jSONObject2.optLong("firstScreenTime");
            k0Var.a("firstScreenTimestamp", jOptLong3);
            k0Var.a("firstScreenTime", jOptLong4);
            e0Var.f88885n = jOptLong;
            e0Var.f88887o = jOptLong2;
            e0Var.f88879k = jOptLong3;
            e0Var.f88883m = jOptLong4;
            if (kotlin.jvm.internal.o.b(jSONObject.optString("injectPageDataResult", "fail"), "ok")) {
                this.f424367c2 = true;
                e0Var.X = true;
                e0Var.l(new t(this));
                tj4.a.b(this.K1.f404791o, 131, 1, true);
                tj4.a.c(108);
            } else {
                e0Var.f88882l0 = true;
                J(-124);
                m2.j(B1(), "notifyPageInfo fail", null);
            }
        } catch (JSONException e16) {
            m2.n(B1(), e16, "notifyPageInfo", new Object[0]);
            e0Var.f88882l0 = true;
            J(-124);
        }
        e0Var.B = System.currentTimeMillis();
        J1();
        H1();
    }

    @Override // com.tencent.mm.plugin.webview.core.q0, com.tencent.mm.plugin.webview.permission.a
    /* renamed from: G0 */
    public void e(int i16, String reqUrl, String fullUrl, sz2 response) {
        kotlin.jvm.internal.o.g(reqUrl, "reqUrl");
        kotlin.jvm.internal.o.g(fullUrl, "fullUrl");
        kotlin.jvm.internal.o.g(response, "response");
        if (i16 == 0) {
            this.f171928y = fullUrl;
            R0(fullUrl);
            Q0(fullUrl);
            this.C = fullUrl;
        }
        super.e(i16, reqUrl, fullUrl, response);
        if (i16 == 0) {
            this.U1 = fullUrl;
            Map mapG = com.tencent.mm.plugin.webview.permission.d.g(response.f410315x);
            tj4.a.b(this.K1.f404791o, 117, 1, true);
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.tencent.mm.plugin.brandservice.ui.timeline.preload.e0 e0Var = this.M1;
            e0Var.f88894t = jCurrentTimeMillis;
            e0Var.W = true;
            J1();
            e0Var.l(new u(this));
            K1(reqUrl, fullUrl, mapG);
            J(-121);
        }
    }

    public final void H1() {
        B1();
        c0().removeCallbacks(this.f424369e2);
        this.f424368d2 = true;
    }

    @Override // com.tencent.mm.plugin.webview.core.c3, com.tencent.mm.plugin.webview.core.q0
    public boolean I(String str) {
        if (kotlin.jvm.internal.o.b(str, this.K1.f404785f)) {
            return true;
        }
        return str != null && wk5.i0.w(str, "file://", false);
    }

    @Override // com.tencent.mm.plugin.webview.core.c3, com.tencent.mm.plugin.webview.core.q0
    public void I0() {
        char c16;
        m2.j(B1(), "onStartLoad", null);
        Intent intentD0 = d0();
        B1();
        this.B = intentD0;
        this.O1 = System.currentTimeMillis();
        boolean z16 = true;
        this.Q1 = intentD0.getBooleanExtra(x2.f199134c, true);
        this.N1 = intentD0.getLongExtra(x2.f199135d, 0L);
        vg0.a aVar = ((vg0.c) j1.p().a()).f381492e;
        String stringExtra = intentD0.getStringExtra(x2.f199136e);
        String stringExtra2 = intentD0.getStringExtra("rawUrl");
        MMWebView mMWebView = this.f171880a;
        com.tencent.mm.plugin.brandservice.ui.timeline.preload.e0 e0Var = this.M1;
        if (stringExtra2 == null || stringExtra == null) {
            m2.e(B1(), "rawUrl is null, " + com.tencent.mm.plugin.brandservice.ui.timeline.preload.s.d(intentD0), null);
            tj4.a.c(151);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17260, 1, com.tencent.mm.plugin.brandservice.ui.timeline.preload.s.d(intentD0));
            z16 = false;
        } else {
            boolean z17 = aVar.f381487f < this.N1;
            e0Var.U = z17;
            tj4.a.c(z17 ? 104 : 103);
            int intExtra = intentD0.getIntExtra(x2.f199140i, -1);
            long j16 = this.N1;
            int iMyPid = Process.myPid();
            long j17 = aVar.f381482a;
            oh5.g gVar = v1.f89085a;
            StringBuilder sb6 = new StringBuilder();
            sb6.append(intExtra);
            sb6.append('-');
            sb6.append(j16);
            int iHashCode = sb6.toString().hashCode();
            if (v1.g().getInt("_tmpl_lastest_mm_open", 0) == iHashCode) {
                StringBuilder sb7 = new StringBuilder();
                sb7.append(iMyPid);
                sb7.append('-');
                sb7.append(j17);
                int iHashCode2 = sb7.toString().hashCode();
                if (v1.g().getInt("_tmpl_lastest_mp_open", 0) == iHashCode2) {
                    c16 = 2;
                } else {
                    v1.g().putInt("_tmpl_lastest_mp_open", iHashCode2);
                    c16 = 1;
                }
            } else {
                v1.g().putInt("_tmpl_lastest_mm_open", iHashCode);
                c16 = 0;
            }
            if (c16 == 1) {
                e0Var.V = 1;
                this.N1 = aVar.f381482a;
            } else if (c16 == 2) {
                e0Var.V = 2;
                this.N1 = -1L;
            }
            e0Var.Q = C1().f410332q;
            e0Var.R = C1().f410333r;
            e0Var.S = v2.c(mMWebView);
            e0Var.T = C1().f410335t;
            e0Var.C = aVar.f381482a;
            e0Var.D = aVar.f381483b;
            e0Var.E = aVar.f381484c;
            e0Var.F = 0L;
            e0Var.G = 0L;
            e0Var.H = 0L;
            e0Var.I = aVar.f381485d;
            e0Var.f88858J = aVar.f381486e;
            e0Var.K = aVar.f381487f;
            e0Var.f88877j = this.N1;
            e0Var.f88889p = this.O1;
            e0Var.f88886n0 = C1().f410326h;
            String stringExtra3 = intentD0.getStringExtra("srcUsername");
            if (stringExtra3 == null) {
                stringExtra3 = "";
            }
            p1.f89025a.h(this, stringExtra, C1(), stringExtra3, new v(this));
        }
        if (!z16) {
            E0();
            return;
        }
        e0Var.getClass();
        m96 m96Var = this.K1;
        kotlin.jvm.internal.o.g(m96Var, "<set-?>");
        e0Var.f88859a = m96Var;
        String strI = i();
        kotlin.jvm.internal.o.g(strI, "<set-?>");
        e0Var.f88863c = strI;
        boolean zP0 = p0(-102);
        e0Var.M = zP0;
        e0Var.L = this.R1;
        e0Var.f88878j0 = mMWebView.getCurrentInstanceWebCoreType().name();
        tj4.a.c(zP0 ? 106 : 105);
        z1(Z(), i(), this.S0, iw1.d0.clicfg_android_webview_menu_search_ai_mp);
        U0(i(), false);
        if (this.f424367c2) {
            return;
        }
        H1();
        m2.j(B1(), "check notifyPage", null);
        this.f424368d2 = false;
        c0().postUIDelayed(this.f424369e2, this.S1);
    }

    public final void I1(String contentId, long j16, long j17) {
        kotlin.jvm.internal.o.g(contentId, "contentId");
        B1();
        i();
        p1.l(i());
        String strI = i();
        this.f171928y = strI;
        R0(strI);
        Q0(strI);
        this.C = strI;
        this.V1 = contentId;
        this.N1 = j16;
        this.P1 = j17;
        J(-111);
    }

    public final void J1() {
        B1();
        vk4.k0 k0Var = this.U;
        long jB = k0Var.b("onInjectStart", 0L);
        com.tencent.mm.plugin.brandservice.ui.timeline.preload.e0 e0Var = this.M1;
        e0Var.f88897w = jB;
        e0Var.f88898x = k0Var.b("onInjectEnd", 0L);
        e0Var.f88900z = k0Var.b("onTmplLoadStart", 0L);
        e0Var.A = k0Var.b("onTmplLoadEnd", 0L);
        e0Var.f88895u = k0Var.b("onCreateStart", 0L);
        e0Var.f88896v = k0Var.b("onCreateEnd", 0L);
        e0Var.N = this.f424365a2;
        e0Var.f88899y = k0Var.b("onWebInjectEnd", 0L);
        String randomStr = this.f171880a.getRandomStr();
        kotlin.jvm.internal.o.f(randomStr, "getRandomStr(...)");
        e0Var.f88861b = randomStr;
        e0Var.O = p0(-102);
    }

    public final void K1(String str, String str2, Map map) {
        m2.j(B1(), "[updatePageAuth]reqUrl:" + str + " fullUrl:" + str2 + " httpHeader:" + map, null);
        String strG = this.f171880a.getSettings().g();
        kotlin.jvm.internal.o.f(strG, "getUserAgentString(...)");
        map.put("User-agent", strG);
        g0().L = new JSONObject(map).toString();
        g0().K = Uri.parse(str2).getQueryParameter("pass_ticket");
    }

    @Override // com.tencent.mm.plugin.webview.core.q0
    public List T() {
        return this.Y1;
    }

    @Override // com.tencent.mm.plugin.webview.core.q0
    public boolean U0(String url, boolean z16) {
        kotlin.jvm.internal.o.g(url, "url");
        return !kotlin.jvm.internal.o.b(url, this.K1.f404785f) && super.U0(url, z16);
    }

    @Override // com.tencent.mm.plugin.webview.core.q0
    public boolean Y() {
        return p0(-112) || p0(-113);
    }

    @Override // com.tencent.mm.plugin.webview.core.q0
    public boolean Y0(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        return super.Y0(url) && !kotlin.jvm.internal.o.b(url, this.K1.f404785f);
    }

    @Override // com.tencent.mm.plugin.webview.core.q0
    public boolean Z0(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        return super.Y0(url) && !kotlin.jvm.internal.o.b(url, this.K1.f404785f);
    }

    @Override // com.tencent.mm.plugin.webview.core.q0
    public boolean b1() {
        return p0(this.f171895h0) && p0(-102);
    }

    @Override // com.tencent.mm.plugin.webview.core.q0, com.tencent.mm.plugin.webview.permission.a
    public void c(int i16, String reqUrl, int i17, int i18, String errMsg) {
        kotlin.jvm.internal.o.g(reqUrl, "reqUrl");
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        super.c(i16, reqUrl, i17, i18, errMsg);
        if (i16 == 0) {
            this.U1 = reqUrl;
            J(-122);
        }
    }

    @Override // com.tencent.mm.plugin.webview.core.q0
    public boolean c1() {
        boolean zContains;
        synchronized (this) {
            zContains = this.B0.contains(kotlin.jvm.internal.i0.a(BaseWebViewController$Inject.class).g());
        }
        return zContains && p0(-121);
    }

    @Override // com.tencent.mm.plugin.webview.core.q0, yb0.m2
    public String i() {
        try {
            return wk5.i0.v(q0.N0.a(d0()), "http://", "https://", false, 4, null);
        } catch (Exception e16) {
            m2.e(B1(), String.valueOf(e16.getMessage()), null);
            E0();
            return "";
        }
    }

    @Override // com.tencent.mm.plugin.webview.core.c3, com.tencent.mm.plugin.webview.core.q0, yb0.m2
    public void j(Intent intent) {
        kotlin.jvm.internal.o.g(intent, "intent");
        super.j(intent);
        T0(q3.f176610d.a(i(), intent), null);
    }

    @Override // com.tencent.mm.plugin.webview.core.c3, com.tencent.xweb.h1
    public void o(WebView webView, String str) {
        super.o(webView, str);
        m96 m96Var = this.K1;
        if (!kotlin.jvm.internal.o.b(str, m96Var.f404785f) || p0(-102) || p0(-101)) {
            return;
        }
        m2.j(B1(), "checkInject start", null);
        tj4.a.b(m96Var.f404791o, 113, 1, true);
        M("JSON.stringify(window.__appmsg_skeleton_success__)", new o(this));
        MMWebView mMWebView = this.f171880a;
        int iB = is4.a.B(mMWebView.getContext());
        float fG = is4.a.g(mMWebView.getContext());
        m2.j(B1(), "adjustInnerWidth() screenWidth:" + iB + ", density:" + fG, null);
        if (iB > 0 && fG > 0.0f) {
            int iCeil = (int) Math.ceil(iB / fG);
            m2.j(B1(), "adjustInnerWidth() innerWidth:" + iCeil, null);
            M("window.innerWidth = " + iCeil, null);
        }
        m2.j(B1(), "[onPageReady]", null);
    }

    @Override // com.tencent.mm.plugin.webview.core.c3, com.tencent.mm.plugin.webview.core.q0
    public void r0() {
        m96 m96Var = this.K1;
        MMWebView mMWebView = this.f171880a;
        F(new h(m96Var, mMWebView));
        super.r0();
        mMWebView.addJavascriptInterface(new q(this), this.X1);
        g0().w0(true);
        g0().f247443u = new r(this);
        String str = m96Var.f404785f;
        m2.j(B1(), "WebView-Trace loadTmpl getResourceResponse, requrl:%s, url:%s", str, m96Var.f404786g);
        String initFilePath = m96Var.f404786g;
        kotlin.jvm.internal.o.f(initFilePath, "initFilePath");
        B1();
        boolean z16 = x8.f182599a;
        if (c.a(f424364f2, mMWebView, initFilePath) == null) {
            m2.e(B1(), "return intercepted null", null);
            tj4.a.b(m96Var.f404791o, 126, 1, true);
        } else {
            m2.j(B1(), "return intercepted success", null);
            J(this.f171897i0);
            mMWebView.loadUrl(str);
            J(this.f171895h0);
        }
    }

    @Override // com.tencent.mm.plugin.webview.core.c3
    public void r1() {
        MMWebView mMWebView = this.f171880a;
        mMWebView.setVerticalScrollBarEnabled(false);
        mMWebView.setHorizontalScrollBarEnabled(false);
    }

    @Override // com.tencent.mm.plugin.webview.core.c3
    public boolean v1(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return kotlin.jvm.internal.o.b(context.getClass(), TmplWebViewMMUI.class);
    }

    @Override // com.tencent.mm.plugin.webview.core.q0
    public boolean w0() {
        return p0(this.f171895h0);
    }
}
