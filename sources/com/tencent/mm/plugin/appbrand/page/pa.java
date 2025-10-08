package com.tencent.mm.plugin.appbrand.page;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.tencent.mapsdk.internal.rv;
import java.net.URL;
import java.util.Map;

/* loaded from: classes6.dex */
public class pa extends WebView implements za {

    /* renamed from: d, reason: collision with root package name */
    public String f81903d;

    /* renamed from: e, reason: collision with root package name */
    public q9 f81904e;

    /* renamed from: f, reason: collision with root package name */
    public fa f81905f;

    /* renamed from: g, reason: collision with root package name */
    public ca f81906g;

    /* renamed from: h, reason: collision with root package name */
    public nb1.k f81907h;

    /* renamed from: i, reason: collision with root package name */
    public Animator f81908i;

    public pa(Context context, q9 q9Var) {
        super(context);
        oa oaVar = new oa(this);
        WebChromeClient webChromeClient = new WebChromeClient(this) { // from class: com.tencent.mm.plugin.appbrand.page.DefaultWebViewImpl$4
        };
        this.f81904e = q9Var;
        getSettings().setDomStorageEnabled(true);
        getSettings().setJavaScriptEnabled(true);
        getSettings().setMediaPlaybackRequiresUserGesture(false);
        getSettings().setMixedContentMode(0);
        getSettings().setUserAgentString(getSettings().getUserAgentString() + "/ DEMO");
        this.f81903d = getSettings().getUserAgentString();
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        setWebViewClient(oaVar);
        setWebChromeClient(webChromeClient);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public boolean A0() {
        return getWebScrollY() == 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void H(int i16, long j16) {
        Animator animator = this.f81908i;
        if (animator != null) {
            animator.cancel();
            this.f81908i = null;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(getContentView().getScrollY(), i16);
        valueAnimatorOfInt.addUpdateListener(new na(this));
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfInt.setDuration(j16);
        valueAnimatorOfInt.start();
        this.f81908i = valueAnimatorOfInt;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public void T(URL url, String str, String str2, int i16, String str3, ValueCallback valueCallback) {
        evaluateJavascript(str3, valueCallback);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void U(int i16, int i17) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public void W(URL url, String str, ValueCallback valueCallback) {
        evaluateJavascript(str, valueCallback);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void b() {
        onResume();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void c() {
        onPause();
    }

    @Override // android.webkit.WebView, com.tencent.mm.plugin.appbrand.page.za, com.tencent.mm.plugin.appbrand.jsruntime.t
    public void destroy() {
        super.destroy();
    }

    @Override // android.webkit.WebView, com.tencent.mm.plugin.appbrand.jsruntime.c0
    public void evaluateJavascript(String str, ValueCallback valueCallback) {
        ma maVar = new ma(this, str, valueCallback);
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            maVar.run();
        } else {
            com.tencent.mm.sdk.platformtools.x3.h(maVar);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void f(Context context) {
        if (getContext() instanceof MutableContextWrapper) {
            ((MutableContextWrapper) getContext()).setBaseContext(context);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public Bitmap g() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public boolean g0() {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public View getContentView() {
        return this;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public nb1.k getFullscreenImpl() {
        return this.f81907h;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public /* bridge */ /* synthetic */ p5 getPageView() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public String getUserAgentString() {
        return this.f81903d;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public int getWebScrollX() {
        return getScrollX();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public int getWebScrollY() {
        return getScrollY();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public View getWrapperView() {
        return this;
    }

    @Override // ma5.a
    public boolean h0(Canvas canvas) {
        draw(canvas);
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void k0(Runnable runnable) {
        if (runnable != null) {
            postOnAnimation(runnable);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void m0(String str, String str2) {
        loadDataWithBaseURL(str, str2, "text/html", rv.f32703b, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void n(String str, xa xaVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DefaultWebViewImpl", "getImageFromDiskCache url:%s", str);
        ((com.tencent.mm.plugin.appbrand.jsapi.media.j6) xaVar).a(str, null);
    }

    @Override // android.widget.AbsoluteLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        ca caVar = this.f81906g;
        if (caVar != null) {
            caVar.j(z16, i16, i17, i18, i19);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public void onScrollChanged(int i16, int i17, int i18, int i19) {
        super.onScrollChanged(i16, i17, i18, i19);
        fa faVar = this.f81905f;
        if (faVar != null) {
            faVar.d(i16, i17, i18, i19, this);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public com.tencent.mm.plugin.appbrand.jsruntime.u r0(Class cls) {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void setAppBrandInfo(Map<String, String> map) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void setAppBrandWebViewClient(q9 q9Var) {
        this.f81904e = q9Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public /* bridge */ /* synthetic */ void setAppBrandWebViewContentsSizeLogEnabled(boolean z16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public /* bridge */ /* synthetic */ void setDisableContextMenuItems(int i16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void setFullscreenImpl(nb1.k kVar) {
        this.f81907h = kVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public void setJsExceptionHandler(com.tencent.mm.plugin.appbrand.jsruntime.s sVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void setOnScrollChangedListener(fa faVar) {
        this.f81905f = faVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void setOnTrimListener(da daVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void setWebViewLayoutListener(ca caVar) {
        this.f81906g = caVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void setXWebKeyboardImpl(ha haVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public boolean x() {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void z0() {
        scrollTo(getScrollX(), 0);
    }
}
