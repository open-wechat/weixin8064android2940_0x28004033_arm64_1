package c81;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.AppBrandRuntimeWCAccessible;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.webview.WebViewTransHelper;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMWebView;
import java.lang.ref.WeakReference;
import yr.w3;

/* loaded from: classes6.dex */
public final class q1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r1 f20756d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(r1 r1Var) {
        super(0);
        this.f20756d = r1Var;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [c81.p1] */
    @Override // di5.a
    public Object invoke() {
        AppBrandInitConfigWC appBrandInitConfigWCA0;
        AppBrandStatObject appBrandStatObject;
        AppBrandInitConfigWC appBrandInitConfigWCA02;
        AppBrandStatObject appBrandStatObject2;
        AppBrandInitConfigWC appBrandInitConfigWCA03;
        AppBrandStatObject appBrandStatObject3;
        AppBrandInitConfigWC appBrandInitConfigWCA04;
        AppBrandStatObject appBrandStatObject4;
        AppBrandInitConfigWC appBrandInitConfigWCA05;
        AppBrandStatObject appBrandStatObject5;
        AppBrandInitConfigWC appBrandInitConfigWCA06;
        AppBrandStatObject appBrandStatObject6;
        bv4.m mVarC = bv4.n0.c(w3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        final r1 r1Var = this.f20756d;
        MMWebView viewWV = (MMWebView) new kotlin.jvm.internal.y(r1Var) { // from class: c81.p1
            @Override // kotlin.jvm.internal.y, ki5.s
            public Object get() {
                return ((r1) this.receiver).f20771s;
            }
        }.get();
        int i16 = r1Var.f20761f;
        h7 pageView = r1Var.getPageView();
        if (!(pageView instanceof com.tencent.mm.plugin.appbrand.jsapi.c0)) {
            pageView = null;
        }
        AppBrandRuntime runtime = pageView != null ? pageView.getRuntime() : null;
        k6 k6Var = runtime instanceof k6 ? (k6) runtime : null;
        Integer numValueOf = (k6Var == null || (appBrandInitConfigWCA06 = k6Var.a0()) == null || (appBrandStatObject6 = appBrandInitConfigWCA06.R1) == null) ? null : Integer.valueOf(appBrandStatObject6.f82726v);
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        h7 pageView2 = r1Var.getPageView();
        if (!(pageView2 instanceof com.tencent.mm.plugin.appbrand.jsapi.c0)) {
            pageView2 = null;
        }
        AppBrandRuntime runtime2 = pageView2 != null ? pageView2.getRuntime() : null;
        k6 k6Var2 = runtime2 instanceof k6 ? (k6) runtime2 : null;
        String str = (k6Var2 == null || (appBrandInitConfigWCA05 = k6Var2.a0()) == null || (appBrandStatObject5 = appBrandInitConfigWCA05.R1) == null) ? null : appBrandStatObject5.f82724t;
        if (str == null) {
            str = "";
        }
        h7 pageView3 = r1Var.getPageView();
        if (!(pageView3 instanceof com.tencent.mm.plugin.appbrand.jsapi.c0)) {
            pageView3 = null;
        }
        AppBrandRuntime runtime3 = pageView3 != null ? pageView3.getRuntime() : null;
        k6 k6Var3 = runtime3 instanceof k6 ? (k6) runtime3 : null;
        String str2 = (k6Var3 == null || (appBrandInitConfigWCA04 = k6Var3.a0()) == null || (appBrandStatObject4 = appBrandInitConfigWCA04.R1) == null) ? null : appBrandStatObject4.f82725u;
        if (str2 == null) {
            str2 = "";
        }
        h7 pageView4 = r1Var.getPageView();
        if (!(pageView4 instanceof com.tencent.mm.plugin.appbrand.jsapi.c0)) {
            pageView4 = null;
        }
        AppBrandRuntime runtime4 = pageView4 != null ? pageView4.getRuntime() : null;
        k6 k6Var4 = runtime4 instanceof k6 ? (k6) runtime4 : null;
        String str3 = (k6Var4 == null || (appBrandInitConfigWCA03 = k6Var4.a0()) == null || (appBrandStatObject3 = appBrandInitConfigWCA03.R1) == null) ? null : appBrandStatObject3.f82723s;
        if (str3 == null) {
            str3 = "";
        }
        h7 pageView5 = r1Var.getPageView();
        if (!(pageView5 instanceof com.tencent.mm.plugin.appbrand.jsapi.c0)) {
            pageView5 = null;
        }
        AppBrandRuntime runtime5 = pageView5 != null ? pageView5.getRuntime() : null;
        k6 k6Var5 = runtime5 instanceof k6 ? (k6) runtime5 : null;
        Integer numValueOf2 = (k6Var5 == null || (appBrandInitConfigWCA02 = k6Var5.a0()) == null || (appBrandStatObject2 = appBrandInitConfigWCA02.R1) == null) ? null : Integer.valueOf(appBrandStatObject2.f82713f);
        int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : 0;
        h7 pageView6 = r1Var.getPageView();
        if (!(pageView6 instanceof com.tencent.mm.plugin.appbrand.jsapi.c0)) {
            pageView6 = null;
        }
        AppBrandRuntime runtime6 = pageView6 != null ? pageView6.getRuntime() : null;
        k6 k6Var6 = runtime6 instanceof k6 ? (k6) runtime6 : null;
        String str4 = (k6Var6 == null || (appBrandInitConfigWCA0 = k6Var6.a0()) == null || (appBrandStatObject = appBrandInitConfigWCA0.R1) == null) ? null : appBrandStatObject.f82714g;
        String str5 = str4 == null ? "" : str4;
        String strA = AppBrandRuntimeWCAccessible.a(r1Var.getPageView());
        String str6 = strA == null ? "" : strA;
        kotlin.jvm.internal.o.g(viewWV, "viewWV");
        v0 v0Var = new v0(viewWV, i16, iIntValue, str, str2, str3, iIntValue2, str5, str6);
        v0Var.S1 = r1Var;
        v0Var.T1 = new m(r1Var);
        v0Var.W1 = new WebViewTransHelper(new o(v0Var, r1Var));
        androidx.lifecycle.o lifecycle = r1Var.getLifecycleOwner().getLifecycle();
        WebViewTransHelper webViewTransHelper = v0Var.W1;
        if (webViewTransHelper == null) {
            kotlin.jvm.internal.o.o("transHelper");
            throw null;
        }
        lifecycle.a(webViewTransHelper);
        WebViewTransHelper webViewTransHelper2 = v0Var.W1;
        if (webViewTransHelper2 == null) {
            kotlin.jvm.internal.o.o("transHelper");
            throw null;
        }
        v0Var.D(new vi4.y0(new WeakReference(webViewTransHelper2)));
        WebViewTransHelper webViewTransHelper3 = v0Var.W1;
        if (webViewTransHelper3 == null) {
            kotlin.jvm.internal.o.o("transHelper");
            throw null;
        }
        String strX = x8.X(32);
        kotlin.jvm.internal.o.f(strX, "getRandomString(...)");
        webViewTransHelper3.f171719o = strX;
        int i17 = v0Var.f171882b.f433525f;
        MMWebView mMWebView = v0Var.f171880a;
        mMWebView.f197977v = i17;
        v0Var.E(new m0(v0Var));
        v vVar = new v(mMWebView, r1Var, new n0(v0Var));
        v0Var.U1 = vVar;
        mMWebView.setWebChromeClient(new y45.f2(vVar));
        v0Var.q0();
        v0Var.E1(true);
        return v0Var;
    }
}
