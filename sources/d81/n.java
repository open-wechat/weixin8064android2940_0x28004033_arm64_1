package d81;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.luggage.customize.y;
import com.tencent.mm.plugin.appbrand.page.l5;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.page.u2;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.plugin.appbrand.ui.y6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.xweb.x0;
import com.tencent.xweb.y0;
import com.tencent.xweb.z0;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import xb0.r3;
import y45.d2;
import yb0.b3;
import zc1.n0;
import zc1.o0;

/* loaded from: classes6.dex */
public final class n extends FrameLayout implements com.tencent.mm.plugin.appbrand.jsapi.webview.o {

    /* renamed from: p */
    public static final h f208955p = new h(null);

    /* renamed from: d */
    public final k6 f208956d;

    /* renamed from: e */
    public int f208957e;

    /* renamed from: f */
    public boolean f208958f;

    /* renamed from: g */
    public final MMWebView f208959g;

    /* renamed from: h */
    public final AtomicBoolean f208960h;

    /* renamed from: i */
    public final b f208961i;

    /* renamed from: m */
    public final r f208962m;

    /* renamed from: n */
    public final oh5.g f208963n;

    /* renamed from: o */
    public final t0.d f208964o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(y6 context, k6 rt5) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(rt5, "rt");
        this.f208956d = rt5;
        this.f208960h = new AtomicBoolean(false);
        this.f208961i = new b(this);
        this.f208962m = new r(this);
        this.f208963n = oh5.h.a(new j(this));
        m mVar = new m();
        l lVar = new l(this);
        MMWebView mMWebViewA = d2.a(context);
        mMWebViewA.setBackgroundColor(0);
        z0 settings = mMWebViewA.getSettings();
        settings.z(true);
        settings.E(true);
        settings.I(false);
        settings.J(0);
        mMWebViewA.setHorizontalScrollBarEnabled(false);
        mMWebViewA.setVerticalScrollBarEnabled(false);
        settings.r(true);
        settings.G(true);
        settings.M(false);
        settings.L(false);
        settings.C(false);
        settings.D(false);
        settings.k(true);
        settings.t(true);
        settings.p(true);
        mMWebViewA.setWebViewClientExtension(mVar);
        mMWebViewA.setWebViewClient(lVar);
        settings.R(2);
        settings.h(false);
        String strG = settings.g();
        n0 yVar = (n0) uc.f.a(n0.class);
        if (yVar == null) {
            ((r3) ((b3) bv4.n0.c(b3.class))).getClass();
            yVar = new y(context);
        }
        kotlin.jvm.internal.o.d(strG);
        if (!wk5.n0.y(strG, " MicroMessenger/", false)) {
            settings.Q(o0.a(context, strG, yVar) + " miniProgram/" + rt5.f70470m);
        }
        mMWebViewA.setDownloadListener(g.f208950a);
        this.f208959g = mMWebViewA;
        addView(mMWebViewA, new FrameLayout.LayoutParams(-1, -1));
        mMWebViewA.addJavascriptInterface(new e(this), "WeixinJSCore");
        mMWebViewA.loadDataWithBaseURL(com.tencent.luggage.sdk.jsapi.component.o.f28887k0 + getAppId() + '/' + rt5.A1() + "/vConsole.html", rt5.l2(false).n("WAPageFrame.html"), "text/html", rv.f32703b, null);
        this.f208964o = new t0.d(0);
    }

    private final i getREPORTER() {
        return (i) ((oh5.n) this.f208963n).getValue();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public boolean B0() {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public void F(x0 x0Var, y0 y0Var) {
        StringBuilder sb6 = new StringBuilder("onReceivedHttpError url:");
        sb6.append(x0Var != null ? x0Var.getUrl() : null);
        m2.e("MicroMsg.AppBrand.HTMLVConsoleView", sb6.toString(), null);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public boolean I() {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public void K() {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public void S(String str, x0 x0Var) {
    }

    @Override // db1.f
    public void V() {
        m2.j("MicroMsg.AppBrand.HTMLVConsoleView", "restoreRendering hash[%d]", Integer.valueOf(hashCode()));
        this.f208959g.onShow();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public void Y(com.tencent.mm.plugin.appbrand.jsapi.webview.n nVar) {
        if (nVar == null || this.f208958f) {
            return;
        }
        this.f208964o.add(nVar);
    }

    @Override // db1.f
    public void b0() {
        m2.j("MicroMsg.AppBrand.HTMLVConsoleView", "pauseRendering hash[%d]", Integer.valueOf(hashCode()));
        this.f208959g.onHide();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public void destroy() {
        k kVar = new k(this);
        if (x3.e()) {
            kVar.run();
        } else {
            x3.h(kVar);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public void f(Context context) {
        if (context == null) {
            return;
        }
        Context context2 = getContext();
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.ui.AppBrandRuntimePersistentContextWrapper");
        ((y6) context2).setBaseContext(context);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public void f0(String str, int i16, String str2) {
        m2.e("MicroMsg.AppBrand.HTMLVConsoleView", "onReceivedError url:" + str + ", code:" + i16 + ", message:" + str2, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public Context getAndroidContext() {
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return context;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public View getAndroidView() {
        return this;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public String getAppId() {
        String str = this.f208956d.f70470m;
        kotlin.jvm.internal.o.f(str, "getAppId(...)");
        return str;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public int getBinderID() {
        return this.f208961i.hashCode();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public /* bridge */ /* synthetic */ ArrayList getBizDomainList() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public com.tencent.mm.plugin.appbrand.jsapi.webview.l getController() {
        return this.f208961i;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public int getCoverViewId() {
        return this.f208957e;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public String getCurrentUrl() {
        if (this.f208958f) {
            return null;
        }
        return this.f208959g.getUrl();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public int getEnterScene() {
        return this.f208956d.D1();
    }

    public final int getHtmlId() {
        return this.f208957e;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public String[] getJsApiReportArgs() {
        return new String[0];
    }

    public final r getJsBridgeComponentDelegate() {
        return this.f208962m;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public androidx.lifecycle.y getLifecycleOwner() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public p5 getPageView() {
        u2 currentPage;
        l5 l5VarD0 = this.f208956d.d0();
        if (l5VarD0 == null || (currentPage = l5VarD0.getCurrentPage()) == null) {
            return null;
        }
        return currentPage.getCurrentPageView();
    }

    public com.tencent.mm.plugin.appbrand.jsapi.webview.m getReporter() {
        return getREPORTER();
    }

    public final k6 getRt() {
        return this.f208956d;
    }

    public final MMWebView getViewWV() {
        return this.f208959g;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public MMWebView getWebView() {
        return this.f208959g;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public void i0(JSONObject jSONObject) {
        c0 c0Var = (c0) this.f208956d.f70473p;
        if (c0Var == null) {
            return;
        }
        if (jSONObject != null) {
            try {
                jSONObject.put("htmlId", this.f208957e);
            } catch (JSONException unused) {
            }
        }
        if (jSONObject != null) {
            jSONObject.put("webviewId", hashCode());
        }
        com.tencent.mm.plugin.appbrand.jsapi.webview.b bVar = new com.tencent.mm.plugin.appbrand.jsapi.webview.b();
        bVar.v(c0Var, hashCode());
        String string = jSONObject != null ? jSONObject.toString() : null;
        if (string == null) {
            string = "";
        }
        bVar.f76779f = string;
        bVar.m();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public boolean k() {
        return this.f208956d.L1();
    }

    public final void m() {
        if (this.f208960h.getAndSet(true)) {
            return;
        }
        MMWebView mMWebView = this.f208959g;
        mMWebView.evaluateJavascript("window.__wxjs_environment = \"miniprogram\";", null);
        mMWebView.evaluateJavascript(zc1.h.e("wxa_library/vconsole-wxjs.js"), null);
        this.f208962m.e("sys:init", "{}", 0);
        mMWebView.evaluateJavascript(this.f208956d.l2(false).n("WAGlobalConsole.js"), null);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public void n0(String str) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public void o0(String str) {
        m();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public void runOnUiThread(Runnable runnable) {
        this.f208956d.g1(runnable);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public void setAdjustResizeOnKeyboardStateChanged(boolean z16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public void setAndroidViewId(int i16) {
        getAndroidView().setId(i16);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public void setAudioMuted(boolean z16) {
        m2.j("MicroMsg.AppBrand.HTMLVConsoleView", "setAudioMuted " + z16, null);
        this.f208959g.setAudioMuted(z16);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public /* bridge */ /* synthetic */ void setBizDomainList(ArrayList arrayList) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public void setCoverViewId(int i16) {
        this.f208957e = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public void t(String str, x0 x0Var) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public boolean u0() {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public void y0(String str) {
        m();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public void z(String str) {
    }
}
