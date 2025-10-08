package com.tencent.mm.plugin.appbrand.page;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.webkit.ValueCallback;
import android.webkit.WebResourceResponse;
import com.tencent.mapsdk.internal.rv;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.xweb.WebView;
import com.tencent.xweb.internal.ProxyWebViewClientExtension;
import java.net.URL;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class p9 extends WebView implements za, ze.g, db1.f, je.f {
    public nf.c A;
    public boolean B;
    public ha C;
    public final LinkedList D;
    public final com.tencent.xweb.h1 E;
    public final com.tencent.xweb.s0 F;
    public final com.tencent.xweb.g1 G;
    public final ProxyWebViewClientExtension H;
    public Boolean I;

    /* renamed from: s */
    public fa f81895s;

    /* renamed from: t */
    public ca f81896t;

    /* renamed from: u */
    public ea f81897u;

    /* renamed from: v */
    public q9 f81898v;

    /* renamed from: w */
    public nb1.k f81899w;

    /* renamed from: x */
    public Animator f81900x;

    /* renamed from: y */
    public boolean f81901y;

    /* renamed from: z */
    public String f81902z;

    static {
        xe1.b[] bVarArr = xe1.b.f422838d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandXWebSameLayerPluginInstaller", "<clinit>", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public p9(android.content.Context r7) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.page.p9.<init>(android.content.Context):void");
    }

    public static com.tencent.xweb.y0 P0(p9 p9Var, String str) {
        WebResourceResponse webResourceResponseA;
        p9Var.getClass();
        if (TextUtils.isEmpty(str) || (webResourceResponseA = p9Var.f81898v.a(str)) == null) {
            return null;
        }
        return new com.tencent.xweb.y0(webResourceResponseA.getMimeType(), webResourceResponseA.getEncoding(), webResourceResponseA.getStatusCode(), webResourceResponseA.getReasonPhrase(), webResourceResponseA.getResponseHeaders(), webResourceResponseA.getData());
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public boolean A0() {
        return (!isXWalkKernel() || XWalkEnvironment.d() < 472) ? getWebScrollY() == 0 : y();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public boolean C() {
        return this.B;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void H(int i16, long j16) {
        Animator animator = this.f81900x;
        if (animator != null) {
            animator.cancel();
            this.f81900x = null;
        }
        if (v(TXLiveConstants.PLAY_EVT_PLAY_PROGRESS)) {
            smoothScroll(getWebScrollX(), i16, j16);
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(getWebScrollY(), i16);
        valueAnimatorOfInt.addUpdateListener(new j9(this));
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfInt.setDuration(j16);
        valueAnimatorOfInt.start();
        this.f81900x = valueAnimatorOfInt;
    }

    public final void Q0(String str, ValueCallback valueCallback) {
        try {
            super.evaluateJavascript(str, valueCallback);
        } catch (IllegalStateException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandWebView", "evaluateJavascript get exception:%s", e16);
        }
    }

    @Override // je.f
    public final String R() {
        return String.format(Locale.ENGLISH, "AppBrandWebView(%s)@%d", com.tencent.mm.plugin.appbrand.report.i1.a(null), Integer.valueOf(hashCode()));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public void T(URL url, String str, String str2, int i16, String str3, ValueCallback valueCallback) {
        evaluateJavascript(str3, valueCallback);
    }

    @Override // db1.f
    public final void V() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWebView", "restoreRendering hash[%d]", Integer.valueOf(hashCode()));
        onShow();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public void W(URL url, String str, ValueCallback valueCallback) {
        evaluateJavascript(str, valueCallback);
    }

    @Override // db1.f
    public final void b0() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWebView", "pauseRendering hash[%d]", Integer.valueOf(hashCode()));
        onHide();
    }

    @Override // com.tencent.xweb.WebView, zf5.f
    public void destroy() {
        if (this.f81901y) {
            return;
        }
        LinkedList linkedList = this.D;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWebView", "fireAllPendingReRenderedTasks size=%d", Integer.valueOf(linkedList.size()));
        while (!linkedList.isEmpty()) {
            ((o9) linkedList.pollFirst()).run();
        }
        try {
            super.destroy();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandWebView", e16, "[CAUGHT CRASH]", new Object[0]);
        }
        Animator animator = this.f81900x;
        if (animator != null) {
            animator.cancel();
            this.f81900x = null;
        }
        nb1.k kVar = this.f81899w;
        if (kVar != null) {
            kVar.b(null);
            this.f81899w.release();
        }
        this.f81899w = null;
        try {
            f(getContext().getApplicationContext());
        } catch (Exception unused) {
        }
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).removeView(this);
        }
        this.f81901y = true;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWebView", "destroyed hash[%d]", Integer.valueOf(hashCode()));
    }

    @Override // com.tencent.xweb.WebView, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        try {
            super.dispatchDraw(canvas);
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandWebView", "dispatchDraw %s", Log.getStackTraceString(new Throwable()));
        }
    }

    @Override // com.tencent.xweb.WebView, zf5.f
    public void evaluateJavascript(String str, ValueCallback valueCallback) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            Q0(str, valueCallback);
        } else {
            com.tencent.mm.sdk.platformtools.x3.h(new i9(this, str, valueCallback));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public abstract void f(Context context);

    @Override // com.tencent.xweb.WebView, zf5.f
    public Bitmap g() {
        return super.g();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public boolean g0() {
        Boolean bool = this.I;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            if (WebView.K0()) {
                try {
                    com.tencent.xweb.a3.f204196a = com.tencent.xweb.p2.a("remote-debugging");
                } catch (Exception e16) {
                    gg5.w3.d("XWebSdkInternal", "getEnableRemoteDebug, xweb error:", e16);
                }
            }
            Boolean boolValueOf = Boolean.valueOf(com.tencent.xweb.a3.f204196a);
            this.I = boolValueOf;
            return boolValueOf.booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public q9 getAppBrandWebViewClient() {
        return this.f81898v;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public View getContentView() {
        return super.getView();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public nb1.k getFullscreenImpl() {
        return this.f81899w;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public /* bridge */ /* synthetic */ p5 getPageView() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public String getUserAgentString() {
        return this.f81902z;
    }

    @Override // ze.g
    public nf.c getWebViewPluginClientProxy() {
        return this.A;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public View getWrapperView() {
        return this;
    }

    @Override // ma5.a
    public boolean h0(Canvas canvas) {
        if (isXWalkKernel()) {
            E0(canvas);
            return true;
        }
        draw(canvas);
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void k0(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (this.f81901y) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandWebView", "postOnReRendered webview destroyed, stack=%s", Log.getStackTraceString(new Throwable()));
            return;
        }
        o9 o9Var = new o9(this, runnable, null);
        if (isXWalkKernel()) {
            postDelayed(o9Var, 200L);
        } else {
            postOnAnimation(o9Var);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void m0(String str, String str2) {
        loadDataWithBaseURL(str, str2, "text/html", rv.f32703b, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void n(String str, xa xaVar) {
        boolean zK = com.tencent.xweb.z2.k(TXLiveConstants.PLAY_EVT_GET_METADATA);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWebView", "getImageFromDiskCache, url = %s, supportFeature = %b", str, Boolean.valueOf(zK));
        if (zK) {
            getImageFromDiskCache(str, new d9(this, xaVar, str));
        } else {
            ((com.tencent.mm.plugin.appbrand.jsapi.media.j6) xaVar).a(str, null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        try {
            super.onAttachedToWindow();
        } catch (SecurityException unused) {
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        ca caVar = this.f81896t;
        if (caVar != null) {
            caVar.j(z16, i16, i17, i18, i19);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public final com.tencent.mm.plugin.appbrand.jsruntime.u r0(Class cls) {
        if (cls != db1.f.class) {
            if (cls.isInstance(this)) {
                return (com.tencent.mm.plugin.appbrand.jsruntime.u) cls.cast(this);
            }
            return null;
        }
        xe1.n nVar = xe1.n.f422849a;
        if (v(1040)) {
            return (com.tencent.mm.plugin.appbrand.jsruntime.u) cls.cast(this);
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void setAppBrandInfo(Map<String, String> map) {
        h9 h9Var = new h9(this, map);
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            h9Var.run();
        } else {
            com.tencent.mm.sdk.platformtools.x3.h(h9Var);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void setAppBrandWebViewClient(q9 q9Var) {
        this.f81898v = q9Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public /* bridge */ /* synthetic */ void setAppBrandWebViewContentsSizeLogEnabled(boolean z16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void setDisableContextMenuItems(int i16) {
        getSettings().x(i16);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void setFullscreenImpl(nb1.k kVar) {
        this.f81899w = kVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public void setJsExceptionHandler(com.tencent.mm.plugin.appbrand.jsruntime.s sVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void setOnScrollChangedListener(fa faVar) {
        this.f81895s = faVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void setOnTrimListener(da daVar) {
    }

    public void setOverScrolledListener(ea eaVar) {
        this.f81897u = eaVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void setWebViewLayoutListener(ca caVar) {
        this.f81896t = caVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void setXWebKeyboardImpl(ha haVar) {
        this.C = haVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public boolean x() {
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void z0() {
        getView().scrollTo(getWebScrollX(), 0);
    }
}
