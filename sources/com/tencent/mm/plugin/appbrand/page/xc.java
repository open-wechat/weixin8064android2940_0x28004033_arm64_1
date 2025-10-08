package com.tencent.mm.plugin.appbrand.page;

import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;
import java.net.URL;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public final class xc extends ga implements wc {

    /* renamed from: e, reason: collision with root package name */
    public p5 f82161e;

    /* renamed from: f, reason: collision with root package name */
    public vc f82162f;

    /* renamed from: g, reason: collision with root package name */
    public final q9 f82163g;

    /* renamed from: h, reason: collision with root package name */
    public volatile boolean f82164h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f82165i;

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f82166m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f82167n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f82168o;

    /* renamed from: p, reason: collision with root package name */
    public final AtomicBoolean f82169p;

    /* renamed from: q, reason: collision with root package name */
    public String f82170q;

    /* renamed from: r, reason: collision with root package name */
    public long f82171r;

    public xc(za zaVar) {
        super(zaVar);
        this.f82164h = false;
        this.f82165i = false;
        this.f82166m = new LinkedList();
        this.f82167n = false;
        this.f82168o = false;
        this.f82169p = new AtomicBoolean(false);
        this.f82170q = null;
        this.f82171r = 0L;
        yc ycVar = new yc(this, null);
        this.f82163g = ycVar;
        zaVar.setAppBrandWebViewClient(ycVar);
        za zaVar2 = this.f81585d;
        if (zaVar2.r0(db1.f.class) != null) {
            return;
        }
        zaVar2.setOnTrimListener(new zc(this));
    }

    public static void s(xc xcVar) {
        xcVar.f81585d.destroy();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.wc
    public void A() {
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.MPWebViewRenderEngineLegacyImpl", "dispatchPreload", null);
        u(true);
        dd ddVar = new dd(this);
        if (!this.f82164h) {
            this.f82166m.addLast(ddVar);
        } else {
            v();
            ddVar.run();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.wc
    public void G() {
        this.f82167n = false;
        q9 q9Var = this.f82163g;
        String strA = ((nc) this.f82162f).a();
        this.f82170q = strA;
        q9Var.f81938c = strA;
        za zaVar = this.f81585d;
        if (zaVar.r0(db1.f.class) == null) {
            zaVar.setOnTrimListener(new zc(this));
        }
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.MPWebViewRenderEngineLegacyImpl", "dispatchInit %s, mPageFrameReady %b, mPageFrameLoaded %b", this.f82170q, Boolean.valueOf(this.f82164h), Boolean.valueOf(this.f82165i));
        u(false);
        ed edVar = new ed(this);
        if (!this.f82164h) {
            this.f82166m.addLast(edVar);
        } else {
            v();
            edVar.run();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.wc
    public void O(Runnable runnable) {
        if (!this.f82164h) {
            this.f82166m.addLast(runnable);
        } else {
            v();
            runnable.run();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public final void W(URL url, String str, ValueCallback valueCallback) {
        if (!TextUtils.isEmpty(str) && !this.f82169p.get()) {
            zc1.k0.b(new bd(this, url, str, valueCallback));
        } else if (valueCallback != null) {
            valueCallback.onReceiveValue("FATAL");
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void b() {
        this.f81585d.b();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void c() {
        this.f81585d.c();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.wc
    public void d0(String str, ValueCallback valueCallback) {
        if (this.f82164h) {
            this.f81585d.evaluateJavascript(str, valueCallback);
        } else {
            this.f82166m.addLast(new cd(this, str, valueCallback));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za, com.tencent.mm.plugin.appbrand.jsruntime.t
    public void destroy() {
        if (this.f82169p.getAndSet(true)) {
            return;
        }
        boolean z16 = this.f82161e.getRuntime() instanceof ge.n;
        LinkedList linkedList = this.f82166m;
        za zaVar = this.f81585d;
        if (z16 && ((ge.n) this.f82161e.getRuntime()).y1()) {
            linkedList.clear();
            zaVar.evaluateJavascript("\n        ;(function() {\n            let data = (globalThis || {}).__coverage__ || new Function(\"return this\")().__coverage__;\n            if (typeof data === 'string' || typeof data === 'undefined') {\n                return data;\n            } else {\n                return JSON.stringify(data);\n            }\n        })();\n    ", new ValueCallback() { // from class: com.tencent.mm.plugin.appbrand.page.xc$$a
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    final xc xcVar = this.f82172a;
                    com.tencent.mm.plugin.appbrand.jsapi.w1.a(xcVar.f82161e, xcVar, (String) obj);
                    ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.page.xc$$b
                        @Override // java.lang.Runnable
                        public final void run() {
                            xc.s(xcVar);
                        }
                    });
                }
            });
        } else {
            zaVar.destroy();
            linkedList.clear();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.wc
    public boolean e0() {
        return this.f82167n;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.c0
    public final void evaluateJavascript(String str, ValueCallback valueCallback) {
        W(null, str, valueCallback);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public p5 getPageView() {
        return this.f82161e;
    }

    @Override // zd.a
    public boolean m() {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.wc
    public boolean q() {
        return this.f82164h;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.wc
    public boolean s0() {
        return this.f82168o;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void setAppBrandInfo(Map map) {
        this.f81585d.setAppBrandInfo(map);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void setDisableContextMenuItems(int i16) {
        this.f81585d.setDisableContextMenuItems(i16);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void setOnTrimListener(da daVar) {
        throw new UnsupportedOperationException();
    }

    public final void u(boolean z16) {
        String str;
        if (this.f82165i) {
            return;
        }
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        this.f82171r = SystemClock.elapsedRealtime();
        nc ncVar = (nc) this.f82162f;
        if (z16) {
            ncVar.getClass();
            str = com.tencent.luggage.sdk.jsapi.component.o.f28887k0 + "preload/page-frame.html";
        } else {
            str = ncVar.a() + "page-frame.html";
        }
        pc pcVar = ncVar.f81825d;
        String strN = ((com.tencent.luggage.sdk.jsapi.component.b) pcVar.F()).z().n("WAPageFrame.html");
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.MPPageViewRenderer", "loadPageFrame url[%s] preload[%b]", str, Boolean.valueOf(z16));
        if (!z16) {
            com.tencent.mm.plugin.appbrand.keylogger.w.g(pcVar.H(), KSProcessWeAppLaunch.stepInjectWAPageFrameHtml);
            pcVar.i0().O(new mc(ncVar));
        }
        pcVar.i0().m0(str, strN);
        this.f82165i = true;
        if (z16) {
            this.f82167n = true;
        }
    }

    public final void v() {
        LinkedList linkedList = this.f82166m;
        LinkedList linkedList2 = new LinkedList(linkedList);
        linkedList.clear();
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.MPWebViewRenderEngineLegacyImpl", "executeDeferredEvaluations %s size %d, hash[%d]", this.f82170q, Integer.valueOf(linkedList2.size()), Integer.valueOf(hashCode()));
        je.g.b("executeDeferredEvaluations", new ad(this, linkedList2));
    }
}
