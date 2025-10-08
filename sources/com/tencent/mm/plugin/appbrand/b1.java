package com.tencent.mm.plugin.appbrand;

import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public final class b1 {

    /* renamed from: a, reason: collision with root package name */
    public final k6 f72343a;

    /* renamed from: b, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.ui.b9 f72344b;

    /* renamed from: c, reason: collision with root package name */
    public final long f72345c;

    /* renamed from: d, reason: collision with root package name */
    public final long f72346d;

    public b1(k6 runtime, com.tencent.mm.plugin.appbrand.ui.b9 splash) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        kotlin.jvm.internal.o.g(splash, "splash");
        this.f72343a = runtime;
        this.f72344b = splash;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f72345c = timeUnit.toMillis(20L);
        this.f72346d = timeUnit.toMillis(10L);
        splash.getView().addOnAttachStateChangeListener(new z0(this));
        a1 a1Var = new a1(this);
        yd ydVar = runtime.G;
        if (ydVar.f86914b.get()) {
            return;
        }
        ydVar.f86913a.add(a1Var);
    }
}
