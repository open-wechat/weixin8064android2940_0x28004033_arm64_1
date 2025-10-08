package com.tencent.mm.plugin.appbrand.screenshot;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.l8;

/* loaded from: classes8.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final AppBrandRuntime f83378a;

    /* renamed from: b, reason: collision with root package name */
    public final g0 f83379b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f83380c;

    /* renamed from: d, reason: collision with root package name */
    public final x0 f83381d;

    public e(AppBrandRuntime runtime, g0 listener) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f83378a = runtime;
        this.f83379b = listener;
        this.f83380c = oh5.h.a(new d(this));
        this.f83381d = new x0(new c(this));
        l8 l8Var = new l8(new b(this));
        if (runtime.S) {
            l8Var.a();
        } else {
            runtime.F.add(l8Var);
        }
    }

    public static final String a(e eVar) {
        return (String) ((oh5.n) eVar.f83380c).getValue();
    }
}
