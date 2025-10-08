package com.tencent.mm.plugin.appbrand.jsapi.fakenative;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime$$l;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime$$m;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.jd;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.kd;
import com.tencent.mm.plugin.appbrand.lc;
import com.tencent.mm.plugin.appbrand.mc;
import com.tencent.mm.plugin.appbrand.nd;
import com.tencent.mm.plugin.appbrand.w0;
import com.tencent.mm.plugin.appbrand.x0;

/* loaded from: classes8.dex */
public final class c implements kd {

    /* renamed from: h, reason: collision with root package name */
    public static final b f76161h = new b(null);

    /* renamed from: i, reason: collision with root package name */
    public static final oh5.g f76162i = oh5.h.a(a.f76153d);

    /* renamed from: d, reason: collision with root package name */
    public final k6 f76163d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f76164e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f76165f;

    /* renamed from: g, reason: collision with root package name */
    public jd f76166g;

    public c(k6 businessViewRuntime) {
        kotlin.jvm.internal.o.g(businessViewRuntime, "businessViewRuntime");
        this.f76163d = businessViewRuntime;
        AppBrandLaunchReferrer.OpenBusinessViewExtraArgs openBusinessViewExtraArgs = businessViewRuntime.a0().D.f72903p;
        this.f76164e = openBusinessViewExtraArgs != null && openBusinessViewExtraArgs.f72908d;
        AppBrandLaunchReferrer.OpenBusinessViewExtraArgs openBusinessViewExtraArgs2 = businessViewRuntime.a0().D.f72903p;
        this.f76165f = openBusinessViewExtraArgs2 != null && openBusinessViewExtraArgs2.f72909e;
        getLifecycle().a(new androidx.lifecycle.x() { // from class: com.tencent.mm.plugin.appbrand.jsapi.fakenative.BusinessViewEmbeddingPage$1
            @androidx.lifecycle.l0(androidx.lifecycle.m.ON_PAUSE)
            public final void onPaused() {
                jd jdVar;
                lc lcVar;
                c cVar = this.f76108d;
                if (!cVar.f76165f || (jdVar = cVar.f76166g) == null || (lcVar = ((nd) jdVar).f81086c) == null) {
                    return;
                }
                ((AppBrandRuntime$$m) lcVar).f70510a.J(false);
            }

            @androidx.lifecycle.l0(androidx.lifecycle.m.ON_RESUME)
            public final void onResumed() {
                jd jdVar;
                mc mcVar;
                c cVar = this.f76108d;
                if (!cVar.f76165f || (jdVar = cVar.f76166g) == null || (mcVar = ((nd) jdVar).f81085b) == null) {
                    return;
                }
                ((AppBrandRuntime$$l) mcVar).f70509a.M();
            }
        });
    }

    @Override // com.tencent.mm.plugin.appbrand.kd
    public void W2(jd host) {
        kotlin.jvm.internal.o.g(host, "host");
        jd jdVar = this.f76166g;
        nh5.a.g(null, jdVar == null || kotlin.jvm.internal.o.b(jdVar, host));
        this.f76166g = null;
        z.d(this.f76163d, h0.DetachFromStack);
    }

    @Override // com.tencent.mm.plugin.appbrand.kd
    public void Y8(jd host) {
        kotlin.jvm.internal.o.g(host, "host");
        this.f76166g = host;
        nd ndVar = (nd) host;
        if (x0.d(ndVar.f81084a.f70470m) == w0.LAUNCH_MINI_PROGRAM) {
            x0.g(ndVar.f81084a.f70470m, w0.HIDE);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.kd
    public void bringToFront() {
        jd jdVar = this.f76166g;
        kotlin.jvm.internal.o.d(jdVar);
        AppBrandRuntime appBrandRuntime = ((nd) jdVar).f81084a;
        kotlin.jvm.internal.o.e(appBrandRuntime, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.AppBrandRuntimeWC");
        k6 k6Var = this.f76163d;
        AppBrandInitConfigWC appBrandInitConfigWCA0 = k6Var.a0();
        appBrandInitConfigWCA0.f28798p0 = true;
        ((k6) appBrandRuntime).P1(appBrandInitConfigWCA0, k6Var.H1());
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        kd other = (kd) obj;
        kotlin.jvm.internal.o.g(other, "other");
        if (other instanceof c) {
            if (kotlin.jvm.internal.o.b(this.f76163d, ((c) other).f76163d)) {
                return 0;
            }
        }
        return hashCode() - other.hashCode();
    }

    @Override // com.tencent.mm.plugin.appbrand.kd
    public boolean g1() {
        return this.f76164e;
    }

    @Override // androidx.lifecycle.y
    public androidx.lifecycle.o getLifecycle() {
        androidx.lifecycle.o lifecycle = this.f76163d.N.getLifecycle();
        kotlin.jvm.internal.o.f(lifecycle, "getLifecycle(...)");
        return lifecycle;
    }

    @Override // com.tencent.mm.plugin.appbrand.kd
    public w0 n8() {
        return x0.d(this.f76163d.f70470m);
    }

    public String toString() {
        return "BusinessViewEmbeddingPage(" + this.f76163d + ')';
    }

    @Override // com.tencent.mm.plugin.appbrand.kd
    public boolean x0() {
        return this.f76165f;
    }
}
