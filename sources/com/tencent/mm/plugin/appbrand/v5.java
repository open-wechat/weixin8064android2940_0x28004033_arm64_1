package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public final class v5 extends qi.f {

    /* renamed from: a */
    public static final v5 f85390a = new v5();

    /* renamed from: b */
    public static final com.tencent.mm.sdk.platformtools.q3 f85391b = new com.tencent.mm.sdk.platformtools.q3("AppBrandRuntimeInitUiThreadLagDetector");

    /* renamed from: c */
    public static final oh5.g f85392c = oh5.h.a(t5.f83769d);

    /* renamed from: d */
    public static final oh5.g f85393d = oh5.h.a(s5.f83359d);

    /* renamed from: e */
    public static final t0.d f85394e = new t0.d(0);

    /* renamed from: f */
    public static final Runnable f85395f = u5.f84053d;

    public final void a(AppBrandRuntime rt5) {
        kotlin.jvm.internal.o.g(rt5, "rt");
        if (((Boolean) ((oh5.n) f85393d).getValue()).booleanValue()) {
            t0.d dVar = f85394e;
            dVar.remove(rt5);
            if (dVar.f360044f == 0) {
                ni.o oVar = ni.o.f311543n;
                if (oVar.f311550m) {
                    synchronized (oVar.f311545e) {
                        oVar.f311545e.remove(this);
                        if (oVar.f311545e.isEmpty()) {
                            oVar.f();
                        }
                    }
                }
            }
        }
    }
}
