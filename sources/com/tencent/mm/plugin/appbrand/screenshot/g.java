package com.tencent.mm.plugin.appbrand.screenshot;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.page.aa;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;

/* loaded from: classes8.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final List f83385a;

    public g(AppBrandRuntime runtime) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        this.f83385a = ph5.c0.i(new t0(), new v0());
        new e(runtime, new f(this));
    }

    public static final boolean a(g gVar, AppBrandRuntime appBrandRuntime) {
        boolean z16;
        gVar.getClass();
        com.tencent.mm.plugin.appbrand.page.z zVar = appBrandRuntime.f70485u1;
        if (zVar == null) {
            return false;
        }
        Iterator it = ((ConcurrentLinkedDeque) zVar.f81393c).iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            }
            if (((aa) it.next()).f81358f) {
                z16 = true;
                break;
            }
        }
        return true == z16;
    }
}
