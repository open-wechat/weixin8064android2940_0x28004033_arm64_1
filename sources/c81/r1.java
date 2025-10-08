package c81;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.URLUtil;
import android.widget.FrameLayout;
import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import com.tencent.luggage.sdk.config.AppBrandSysConfigLU;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntimeWCAccessible;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.u2;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.report.l2;
import com.tencent.mm.plugin.appbrand.report.n2;
import com.tencent.mm.plugin.appbrand.ui.y6;
import com.tencent.mm.plugin.appbrand.widget.input.k2;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.pluginsdk.ui.tools.c9;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.ui.base.MMFalseProgressBar;
import com.tencent.mm.ui.tools.m5;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import xb0.d4;
import xb0.r3;
import yb0.b3;
import yb0.k3;

/* loaded from: classes6.dex */
public final class r1 extends FrameLayout implements com.tencent.mm.plugin.appbrand.jsapi.webview.o, t1 {
    public static final /* synthetic */ int E = 0;
    public final g1 A;
    public final Runnable B;
    public final oh5.g C;
    public ArrayList D;

    /* renamed from: d */
    public final k6 f20759d;

    /* renamed from: e */
    public final h7 f20760e;

    /* renamed from: f */
    public final int f20761f;

    /* renamed from: g */
    public boolean f20762g;

    /* renamed from: h */
    public int f20763h;

    /* renamed from: i */
    public boolean f20764i;

    /* renamed from: m */
    public volatile String f20765m;

    /* renamed from: n */
    public volatile String f20766n;

    /* renamed from: o */
    public final AtomicBoolean f20767o;

    /* renamed from: p */
    public k2 f20768p;

    /* renamed from: q */
    public final h1 f20769q;

    /* renamed from: r */
    public final o1 f20770r;

    /* renamed from: s */
    public final MMWebView f20771s;

    /* renamed from: t */
    public final MMFalseProgressBar f20772t;

    /* renamed from: u */
    public final com.tencent.xweb.o0 f20773u;

    /* renamed from: v */
    public View f20774v;

    /* renamed from: w */
    public final oh5.g f20775w;

    /* renamed from: x */
    public final t0.d f20776x;

    /* renamed from: y */
    public final com.tencent.mm.plugin.appbrand.report.model.s0 f20777y;

    /* renamed from: z */
    public final oh5.g f20778z;

    static {
        ((d4) ((k3) bv4.n0.c(k3.class))).getClass();
        gj4.d.f247356a.a();
    }

    public r1(y6 y6Var, k6 k6Var, h7 h7Var, kotlin.jvm.internal.i iVar) {
        boolean z16;
        super(y6Var);
        this.f20759d = k6Var;
        this.f20760e = h7Var;
        try {
            z16 = k6Var.i0().f28832z ? k6Var.i0().f28831y : k6Var.i0().f28828w;
        } catch (NullPointerException unused) {
            z16 = false;
        }
        this.f20761f = z16 ? 55 : 49;
        k6 k6Var2 = this.f20759d;
        try {
            if (k6Var2.i0().f28832z) {
                boolean z17 = k6Var2.i0().f28831y;
            } else {
                boolean z18 = k6Var2.i0().f28828w;
            }
        } catch (NullPointerException unused2) {
        }
        this.f20764i = true;
        this.f20767o = new AtomicBoolean(false);
        this.f20769q = new h1(this);
        this.f20770r = new o1(this);
        this.f20775w = oh5.h.a(new q1(this));
        l1 l1Var = new l1(this);
        m2.j("MicroMsg.AppBrand.HTMLWebViewWithBWC", "<init> start hash[" + hashCode() + ']', null);
        MMWebView mMWebViewA = y45.d2.a(y6Var);
        this.f20771s = mMWebViewA;
        mMWebViewA.setBackgroundColor(0);
        com.tencent.xweb.z0 settings = mMWebViewA.getSettings();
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
        settings.C(true);
        settings.D(true);
        settings.k(true);
        settings.t(true);
        settings.p(true);
        mMWebViewA.setWebViewClientExtension(l1Var);
        settings.R(2);
        String strG = settings.g();
        zc1.n0 yVar = (zc1.n0) uc.f.a(zc1.n0.class);
        if (yVar == null) {
            ((r3) ((b3) bv4.n0.c(b3.class))).getClass();
            yVar = new com.tencent.mm.plugin.appbrand.luggage.customize.y(y6Var);
        }
        kotlin.jvm.internal.o.d(strG);
        if (!wk5.n0.y(strG, " MicroMessenger/", false)) {
            settings.Q(zc1.o0.a(y6Var, strG, yVar) + " miniProgram/" + k6Var.f70470m);
        }
        mMWebViewA.setDownloadListener(new x0(this));
        this.f20773u = mMWebViewA.w0(new y0(this));
        m2.j("MicroMsg.AppBrand.HTMLWebViewWithBWC", "<init> end WebView construct hash[" + hashCode() + ']', null);
        addView(mMWebViewA, new FrameLayout.LayoutParams(-1, -1));
        MMFalseProgressBar mMFalseProgressBar = new MMFalseProgressBar(y6Var);
        mMFalseProgressBar.setProgressDrawable(is4.a.i(y6Var, R.drawable.ap4));
        this.f20772t = mMFalseProgressBar;
        addView(mMFalseProgressBar, new FrameLayout.LayoutParams(-1, is4.a.b(y6Var, 3)));
        h7Var.f(new com.tencent.mm.plugin.appbrand.jsapi.w() { // from class: c81.z0
            @Override // com.tencent.mm.plugin.appbrand.jsapi.w
            public final void onDestroy() {
                this.f20823d.destroy();
            }
        });
        SparseArray sparseArray = com.tencent.mm.plugin.appbrand.jsapi.webview.a.f78942a;
        synchronized (sparseArray) {
            sparseArray.put(getBinderID(), this);
        }
        m2.j("MicroMsg.AppBrand.HTMLWebViewWithBWC", "<init> end hash[" + hashCode() + "], supportOrientationControl[" + getXwVideoOrientationControlSupported() + ']', null);
        this.f20776x = new t0.d(0);
        this.f20777y = k6Var.d0().getReporter().k();
        this.f20778z = oh5.h.a(new d1(this));
        this.A = new g1();
        this.B = new m1(this);
        this.C = oh5.h.a(new f1(this));
    }

    private final boolean getEnableAutoPlay() {
        return ((Boolean) ((oh5.n) this.C).getValue()).booleanValue();
    }

    public final com.tencent.mm.plugin.appbrand.jsapi.l getEventContext() {
        h7 h7Var = this.f20760e;
        if (!AppBrandRuntimeWCAccessible.c(h7Var)) {
            return h7Var;
        }
        com.tencent.mm.plugin.appbrand.service.c0 c0VarC1 = h7Var.c1();
        kotlin.jvm.internal.o.f(c0VarC1, "getService(...)");
        return c0VarC1;
    }

    private final db1.h getMPullDown() {
        return (db1.h) this.f20760e.P0(db1.h.class);
    }

    public final com.tencent.mm.plugin.appbrand.jsapi.webview.m getREPORTER() {
        return (com.tencent.mm.plugin.appbrand.jsapi.webview.m) ((oh5.n) this.f20778z).getValue();
    }

    public final s1 getWebViewController() {
        return (s1) ((oh5.n) this.f20775w).getValue();
    }

    private final boolean getXwVideoOrientationControlSupported() {
        com.tencent.xweb.o0 o0Var = this.f20773u;
        return o0Var != null && o0Var.d();
    }

    private final void setCurrentUrl(String str) {
        this.f20765m = str;
        if (str == null || str.length() == 0) {
            db1.h mPullDown = getMPullDown();
            if (mPullDown != null) {
                mPullDown.h("");
                return;
            }
            return;
        }
        try {
            String host = Uri.parse(str).getHost();
            if (host == null || host.length() == 0) {
                db1.h mPullDown2 = getMPullDown();
                if (mPullDown2 != null) {
                    mPullDown2.h("");
                    return;
                }
                return;
            }
            db1.h mPullDown3 = getMPullDown();
            if (mPullDown3 != null) {
                mPullDown3.h(getContext().getString(R.string.l6m, host));
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public boolean B0() {
        return !getXwVideoOrientationControlSupported();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public void F(com.tencent.xweb.x0 x0Var, com.tencent.xweb.y0 y0Var) {
        if (x0Var == null || y0Var == null) {
            return;
        }
        m2.e("MicroMsg.AppBrand.HTMLWebViewWithBWC", "onReceivedHttpError url:" + x0Var.getUrl() + ", isForMainFrame:" + x0Var.isForMainFrame() + ", statusCode:" + y0Var.f204625c + ", reason:" + y0Var.f204626d, null);
        if (x0Var.isForMainFrame()) {
            com.tencent.mm.plugin.appbrand.jsapi.webview.r rVar = new com.tencent.mm.plugin.appbrand.jsapi.webview.r();
            rVar.u(getEventContext());
            rVar.s("htmlId", Integer.valueOf(this.f20763h));
            rVar.s("httpCode", Integer.valueOf(y0Var.f204625c));
            rVar.s("description", y0Var.f204626d);
            rVar.s("src", x0Var.getUrl().toString());
            rVar.m();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public boolean I() {
        return getEnableAutoPlay();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public void K() {
        u2 u2Var = this.f20760e.W;
        if (u2Var == null) {
            return;
        }
        this.f20759d.d0().y(u2Var, "scene_other");
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public void S(String str, com.tencent.xweb.x0 x0Var) {
        Uri url;
        com.tencent.mm.plugin.appbrand.jsapi.webview.q qVar = new com.tencent.mm.plugin.appbrand.jsapi.webview.q();
        qVar.u(getEventContext());
        qVar.s("src", (x0Var == null || (url = x0Var.getUrl()) == null) ? null : url.toString());
        qVar.s("htmlId", Integer.valueOf(this.f20763h));
        qVar.s("isMainFrame", Boolean.FALSE);
        qVar.m();
    }

    @Override // db1.f
    public void V() {
        m2.j("MicroMsg.AppBrand.HTMLWebViewWithBWC", "restoreRendering hash[%d]", Integer.valueOf(hashCode()));
        this.f20771s.onShow();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public void Y(com.tencent.mm.plugin.appbrand.jsapi.webview.n nVar) {
        if (nVar == null || this.f20762g) {
            return;
        }
        this.f20776x.add(nVar);
    }

    @Override // db1.f
    public void b0() {
        m2.j("MicroMsg.AppBrand.HTMLWebViewWithBWC", "pauseRendering hash[%d]", Integer.valueOf(hashCode()));
        this.f20771s.onHide();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public void destroy() {
        removeCallbacks(this.B);
        e1 e1Var = new e1(this);
        if (x3.e()) {
            e1Var.run();
        } else {
            x3.h(e1Var);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev5) {
        db1.h mPullDown;
        db1.h mPullDown2;
        kotlin.jvm.internal.o.g(ev5, "ev");
        if (this.f20762g) {
            return false;
        }
        int actionMasked = ev5.getActionMasked();
        if (actionMasked == 0) {
            db1.h mPullDown3 = getMPullDown();
            if (mPullDown3 != null) {
                mPullDown3.requestDisallowInterceptTouchEvent(true);
            }
        } else if ((actionMasked == 1 || actionMasked == 3) && (mPullDown2 = getMPullDown()) != null) {
            mPullDown2.requestDisallowInterceptTouchEvent(false);
        }
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(ev5);
        if (!zDispatchTouchEvent && (mPullDown = getMPullDown()) != null) {
            mPullDown.requestDisallowInterceptTouchEvent(false);
        }
        return zDispatchTouchEvent;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public void f(Context context) {
        if (context == null) {
            return;
        }
        Context context2 = getContext();
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.ui.AppBrandRuntimePersistentContextWrapper");
        ((y6) context2).setBaseContext(context);
        try {
            this.f20771s.f(context);
        } catch (Exception unused) {
        }
        v0 v0Var = (v0) getController();
        v0Var.getClass();
        m mVar = v0Var.T1;
        if (mVar == null) {
            kotlin.jvm.internal.o.o("viewScanHelper");
            throw null;
        }
        ((ScanCodeSheetItemLogic) mVar.f20736s).f149309d = context;
        m5 m5Var = mVar.f20728h;
        com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar = mVar.f20650d;
        if (m5Var != null) {
            try {
                com.tencent.mm.ui.widget.dialog.i1 i1Var = m5Var.f197254e;
                if (i1Var.i()) {
                    i1Var.t();
                }
            } catch (Exception unused2) {
            } catch (Throwable th6) {
                oVar.getWebView().setOnLongClickListener(null);
                mVar.f20728h = null;
                throw th6;
            }
            oVar.getWebView().setOnLongClickListener(null);
            mVar.f20728h = null;
        }
        if (context instanceof Activity) {
            m5 m5Var2 = new m5(mVar.a());
            mVar.f20728h = m5Var2;
            m5Var2.c(oVar.getWebView(), mVar, null);
        }
        if (mt4.a.a(getContext()) == null) {
            this.f20768p = null;
        } else {
            if (mt4.a.a(getContext()) == null) {
                return;
            }
            k2 k2VarE = com.tencent.mm.plugin.appbrand.widget.input.g1.e(this);
            if (k2VarE != null) {
                k2VarE.a(this.f20769q);
            }
            this.f20768p = k2VarE;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public void f0(String str, int i16, String str2) {
        m2.e("MicroMsg.AppBrand.HTMLWebViewWithBWC", "onReceivedError url:" + str + ", errorCode:" + i16 + ", message:" + str2, null);
        if (ym5.l.c(c9.a(str), c9.a(this.f20765m))) {
            com.tencent.mm.plugin.appbrand.jsapi.webview.r rVar = new com.tencent.mm.plugin.appbrand.jsapi.webview.r();
            rVar.u(getEventContext());
            rVar.s("htmlId", Integer.valueOf(this.f20763h));
            rVar.s(OpenSDKTool4Assistant.EXTRA_ERROR_CODE, Integer.valueOf(i16));
            rVar.s("description", str2);
            rVar.s("src", str);
            rVar.m();
        }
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
        String str = this.f20759d.f70470m;
        kotlin.jvm.internal.o.d(str);
        return str;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public int getBinderID() {
        return ((v0) getController()).V();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public ArrayList<String> getBizDomainList() {
        return this.D;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public int getCoverViewId() {
        return this.f20763h;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public String getCurrentUrl() {
        return this.f20765m;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public int getEnterScene() {
        return this.f20759d.D1();
    }

    public final com.tencent.mm.plugin.appbrand.report.model.r0 getExitReporter() {
        com.tencent.mm.plugin.appbrand.report.model.r0 r0VarN = this.f20759d.d0().getReporter().n();
        kotlin.jvm.internal.o.f(r0VarN, "getHTMLWebViewUrlExitReporter(...)");
        return r0VarN;
    }

    public final int getHtmlId() {
        return this.f20763h;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public String[] getJsApiReportArgs() {
        if (this.f20762g) {
            return new String[0];
        }
        h7 h7Var = this.f20760e;
        k6 k6VarT1 = h7Var.T1();
        AppBrandStatObject appBrandStatObjectH1 = k6VarT1.H1();
        AppBrandInitConfigWC appBrandInitConfigWCA0 = k6VarT1.a0();
        r1 r1VarF2 = h7Var.f2();
        String[] strArr = new String[19];
        strArr[0] = "" + appBrandStatObjectH1.f82713f;
        strArr[1] = appBrandStatObjectH1.f82714g;
        strArr[2] = k6VarT1.f70470m;
        strArr[3] = "" + k6VarT1.i0().f258277r.pkgVersion;
        strArr[4] = appBrandInitConfigWCA0.f28806v;
        strArr[5] = "" + (k6VarT1.i0().f258277r.f71036d + 1);
        strArr[6] = "" + appBrandStatObjectH1.f82715h;
        strArr[7] = h7Var.e1();
        strArr[8] = r1VarF2 == null ? "" : r1VarF2.getWebView().getUrl();
        strArr[9] = n2.b(h7Var.getF139119d());
        strArr[10] = "";
        strArr[11] = "";
        strArr[12] = "";
        strArr[13] = "";
        strArr[14] = "";
        strArr[15] = "";
        strArr[16] = "" + appBrandStatObjectH1.f82711d;
        strArr[17] = "" + appBrandStatObjectH1.f82712e;
        strArr[18] = "" + (k6VarT1.a0().f28816z + 1000);
        return strArr;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public androidx.lifecycle.y getLifecycleOwner() {
        return getPageView().f81887z1;
    }

    public com.tencent.mm.plugin.appbrand.jsapi.webview.m getReporter() {
        return getREPORTER();
    }

    public String getUrl() {
        return getWebView().getUrl();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public MMWebView getWebView() {
        return this.f20771s;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public void i0(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            try {
                jSONObject.put("htmlId", this.f20763h);
            } catch (JSONException unused) {
            }
        }
        if (jSONObject != null) {
            jSONObject.put("webviewId", hashCode());
        }
        com.tencent.mm.plugin.appbrand.jsapi.webview.b bVar = new com.tencent.mm.plugin.appbrand.jsapi.webview.b();
        String string = jSONObject != null ? jSONObject.toString() : null;
        if (string == null) {
            string = "";
        }
        bVar.f76779f = string;
        h7 h7Var = this.f20760e;
        h7Var.j(bVar, new int[]{h7Var.c1().hashCode()});
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public boolean k() {
        return this.f20759d.L1();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public void n0(String str) {
        if (!URLUtil.isValidUrl(str)) {
            this.f20760e.L1(str);
        } else if (ym5.l.a(str, this.f20765m) || ym5.l.a(str, this.f20766n)) {
            this.f20760e.L1("");
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public void o0(String str) {
        m2.j("MicroMsg.AppBrand.HTMLWebViewWithBWC", "onPageCommitVisible url[%s] hash[%d] destroyed[%b]", str, Integer.valueOf(hashCode()), Boolean.valueOf(this.f20762g));
        if (this.f20762g) {
            return;
        }
        setCurrentUrl(str);
        this.f20771s.evaluateJavascript("window.__wxjs_environment = \"miniprogram\";", null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (mt4.a.a(getContext()) != null) {
            k2 k2VarE = com.tencent.mm.plugin.appbrand.widget.input.g1.e(this);
            if (k2VarE != null) {
                k2VarE.a(this.f20769q);
            }
            this.f20768p = k2VarE;
        }
        this.f20760e.A(this.f20770r);
        this.f20760e.x(this.f20770r);
        if (this.f20760e.R) {
            this.f20770r.b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h7 h7Var = this.f20760e;
        boolean zIsRunning = h7Var.isRunning();
        o1 o1Var = this.f20770r;
        if (!zIsRunning) {
            o1Var.c();
            destroy();
        }
        k2 k2Var = this.f20768p;
        if (k2Var != null) {
            k2Var.g(this.f20769q);
        }
        h7Var.l(o1Var);
        h7Var.r(o1Var);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        if (getParent() instanceof ViewGroup) {
            ViewParent parent = getParent();
            kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) parent;
            int mode = View.MeasureSpec.getMode(i17);
            if (mode == Integer.MIN_VALUE) {
                i17 = View.MeasureSpec.makeMeasureSpec(Math.max(0, Math.min(viewGroup.getMeasuredHeight(), View.MeasureSpec.getSize(i17))), Integer.MIN_VALUE);
            } else if (mode == 0) {
                i17 = View.MeasureSpec.makeMeasureSpec(viewGroup.getMeasuredHeight(), Integer.MIN_VALUE);
            } else if (mode == 1073741824 && View.MeasureSpec.getSize(i17) > viewGroup.getMeasuredHeight()) {
                i17 = View.MeasureSpec.makeMeasureSpec(viewGroup.getMeasuredHeight(), 1073741824);
            }
        }
        super.onMeasure(i16, i17);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public void runOnUiThread(Runnable runnable) {
        this.f20760e.q0(runnable);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public void setAdjustResizeOnKeyboardStateChanged(boolean z16) {
        this.f20764i = z16;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public void setAndroidViewId(int i16) {
        getAndroidView().setId(i16);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public void setAudioMuted(boolean z16) {
        m2.j("MicroMsg.AppBrand.HTMLWebViewWithBWC", "setAudioMuted " + z16, null);
        this.f20771s.setAudioMuted(z16);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public void setBizDomainList(ArrayList<String> arrayList) {
        this.D = arrayList;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public void setCoverViewId(int i16) {
        this.f20763h = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public void t(String str, com.tencent.xweb.x0 x0Var) {
        com.tencent.mm.plugin.appbrand.report.model.s0 s0Var = this.f20777y;
        h7 h7Var = this.f20760e;
        xe1.c cVar = x0Var != null ? new xe1.c(x0Var) : null;
        if (s0Var.f83004a || cVar == null) {
            return;
        }
        s0Var.f83011h = str;
        s0Var.f83012i = cVar.getUrl().toString();
        s0Var.f83013j = cVar.getMethod();
        s0Var.f83014k = cVar.getRequestHeaders().get("Referer");
        AppBrandSysConfigLU appBrandSysConfigLUI0 = h7Var.T1().i0();
        if (appBrandSysConfigLUI0 != null) {
            s0Var.f83007d = appBrandSysConfigLUI0.f258277r.pkgVersion;
        }
        s0Var.f83010g = n2.b(a3.f181960a);
        ge.n nVarT1 = h7Var.T1();
        AppBrandInitConfigLU appBrandInitConfigLUA0 = nVarT1 == null ? null : nVarT1.a0();
        if (appBrandInitConfigLUA0 != null) {
            s0Var.f83009f = appBrandInitConfigLUA0.f28816z;
        } else {
            int iB = com.tencent.mm.plugin.appbrand.report.t0.b(s0Var.f83005b, -1);
            s0Var.f83009f = iB;
            m2.j("MicroMsg.AppBrand.Report.kv_19358", "prepareCommonFields null = initConfig! apptype:%s", Integer.valueOf(iB));
        }
        s0Var.f83009f += 1000;
        if (s0Var.f83004a) {
            return;
        }
        m2.j("MicroMsg.AppBrand.Report.kv_19358", "report " + s0Var.toString(), null);
        ((q91.d) ((com.tencent.mm.plugin.appbrand.profile.c) uc.f.d(com.tencent.mm.plugin.appbrand.profile.c.class, true))).c(19358, l2.a(s0Var.f83005b, Integer.valueOf(s0Var.f83007d), Integer.valueOf(s0Var.f83008e), Integer.valueOf(s0Var.f83009f), s0Var.f83010g, s0Var.f83011h, s0Var.f83012i, s0Var.f83013j, 0, 0, 0, 0, s0Var.f83014k));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public boolean u0() {
        if (this.f20762g) {
            return false;
        }
        MMWebView mMWebView = this.f20771s;
        boolean zCanGoBack = mMWebView.canGoBack();
        h7 h7Var = this.f20760e;
        if (!zCanGoBack) {
            getExitReporter().a(h7Var, false);
            return false;
        }
        getExitReporter().a(h7Var, true);
        mMWebView.goBack();
        this.A.f20696a = true;
        return true;
    }

    public void v() {
        View view = this.f20774v;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/webview/bwc/HTMLWebViewWithBWC", "hideScreenshotCover", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/appbrand/jsapi/webview/bwc/HTMLWebViewWithBWC", "hideScreenshotCover", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setBackground(null);
            removeView(view);
        }
        this.f20774v = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void y(java.lang.String r17) throws java.io.IOException {
        /*
            r16 = this;
            r0 = r16
            java.lang.String r1 = r0.f20766n
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L11
            int r1 = r1.length()
            if (r1 != 0) goto Lf
            goto L11
        Lf:
            r1 = r2
            goto L12
        L11:
            r1 = r3
        L12:
            if (r1 != 0) goto L15
            return
        L15:
            com.tencent.mm.plugin.appbrand.page.h7 r1 = r16.getPageView()
            com.tencent.mm.plugin.appbrand.k6 r1 = r1.T1()
            if (r1 == 0) goto La6
            java.lang.Class<v61.c> r4 = v61.c.class
            com.tencent.mm.plugin.appbrand.jsapi.f0 r1 = r1.b(r4)
            v61.c r1 = (v61.c) r1
            if (r1 == 0) goto La6
            boolean r4 = r1.f379234d
            if (r4 != 0) goto L2e
            return
        L2e:
            java.util.concurrent.atomic.AtomicBoolean r4 = r0.f20767o
            boolean r4 = r4.getAndSet(r3)
            if (r4 == 0) goto L37
            return
        L37:
            int r4 = r0.f20763h
            java.lang.String[] r5 = r1.f379235e
            if (r5 == 0) goto L48
            int r1 = r5.length
            if (r1 != 0) goto L42
            r1 = r3
            goto L43
        L42:
            r1 = r2
        L43:
            if (r1 == 0) goto L46
            goto L48
        L46:
            r1 = r2
            goto L49
        L48:
            r1 = r3
        L49:
            r15 = 0
            if (r1 == 0) goto L4e
            r1 = r15
            goto L8c
        L4e:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r6 = "\n            ;\n            (function (window) {\n                var htmlId = "
            r1.<init>(r6)
            r1.append(r4)
            java.lang.String r4 = "\n                var types = \""
            r1.append(r4)
            java.lang.StringBuffer r4 = new java.lang.StringBuffer
            r4.<init>()
            java.lang.String r7 = "|"
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 124(0x7c, float:1.74E-43)
            r14 = 0
            r6 = r4
            ph5.z.U(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r1.append(r4)
            java.lang.String r4 = "\"\n                var webviewUrl = \""
            r1.append(r4)
            if (r17 != 0) goto L7e
            java.lang.String r4 = ""
            goto L80
        L7e:
            r4 = r17
        L80:
            r1.append(r4)
            java.lang.String r4 = "\"\n                var result = {}\n                result['htmlId'] = htmlId\n                result['webviewUrl'] = webviewUrl\n                types.split('|').forEach(function (type) {\n                    if ('textContent' === type) {\n                        result[type] = window.document.documentElement.textContent\n                    } else if ('innerHTML' === type) {\n                        result[type] = window.document.documentElement.innerHTML\n                    } else if ('innerText' === type) {\n                        result[type] = window.document.documentElement.innerText\n                    }\n                })\n                return JSON.stringify(result)\n            })(this)\n            ;\n        "
            r1.append(r4)
            java.lang.String r1 = r1.toString()
        L8c:
            if (r1 == 0) goto La6
            int r4 = r1.length()
            if (r4 <= 0) goto L95
            r2 = r3
        L95:
            if (r2 == 0) goto L98
            r15 = r1
        L98:
            if (r15 == 0) goto La6
            com.tencent.mm.ui.widget.MMWebView r1 = r16.getWebView()
            c81.n1 r2 = new c81.n1
            r2.<init>(r0)
            r1.evaluateJavascript(r15, r2)
        La6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c81.r1.y(java.lang.String):void");
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public void y0(String str) throws IOException {
        Integer numValueOf = Integer.valueOf(hashCode());
        Boolean boolValueOf = Boolean.valueOf(this.f20762g);
        WeakHashMap weakHashMap = g4.o1.f235921a;
        m2.j("MicroMsg.AppBrand.HTMLWebViewWithBWC", "onPageFinished url[%s] hash[%d] destroyed[%b] attached[%b]", str, numValueOf, boolValueOf, Boolean.valueOf(g4.a1.b(this)));
        if (this.f20762g) {
            return;
        }
        setCurrentUrl(str);
        this.f20771s.evaluateJavascript("window.__wxjs_environment = \"miniprogram\";", null);
        g1 g1Var = this.A;
        if (!g1Var.f20697b && !g1Var.f20696a) {
            com.tencent.mm.plugin.appbrand.report.model.r0 exitReporter = getExitReporter();
            h7 h7Var = this.f20760e;
            String str2 = g1Var.f20698c;
            LinkedList linkedList = exitReporter.f82979c;
            exitReporter.f82992p = (String) linkedList.peekFirst();
            exitReporter.f82993q = 2;
            exitReporter.f82994r = str;
            linkedList.push(str2);
            exitReporter.b(h7Var);
        }
        g1Var.f20697b = false;
        g1Var.f20696a = false;
        g1Var.f20698c = str;
        com.tencent.mm.plugin.appbrand.jsapi.webview.p pVar = new com.tencent.mm.plugin.appbrand.jsapi.webview.p();
        pVar.u(getEventContext());
        pVar.s("src", str);
        pVar.s("htmlId", Integer.valueOf(this.f20763h));
        pVar.m();
        postDelayed(this.B, 1000L);
        this.f20766n = null;
        y(str);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public void z(String str) {
        Integer numValueOf = Integer.valueOf(hashCode());
        Boolean boolValueOf = Boolean.valueOf(this.f20762g);
        WeakHashMap weakHashMap = g4.o1.f235921a;
        m2.j("MicroMsg.AppBrand.HTMLWebViewWithBWC", "onPageStarted url[%s] hash[%d] destroyed[%b] attached[%b]", str, numValueOf, boolValueOf, Boolean.valueOf(g4.a1.b(this)));
        if (this.f20762g) {
            return;
        }
        this.f20766n = str;
        this.f20767o.set(false);
        this.f20771s.evaluateJavascript("window.__wxjs_environment = \"miniprogram\";", null);
        com.tencent.mm.plugin.appbrand.jsapi.webview.q qVar = new com.tencent.mm.plugin.appbrand.jsapi.webview.q();
        qVar.u(getEventContext());
        qVar.s("src", str);
        qVar.s("htmlId", Integer.valueOf(this.f20763h));
        qVar.s("isMainFrame", Boolean.TRUE);
        qVar.m();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public s1 getController() {
        return getWebViewController();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.o
    public h7 getPageView() {
        return this.f20760e;
    }
}
