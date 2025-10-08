package com.tencent.mm.plugin.appbrand.screenshot;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class f implements g0 {

    /* renamed from: a */
    public final /* synthetic */ g f83382a;

    public f(g gVar) {
        this.f83382a = gVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.screenshot.g0
    public void a(AppBrandRuntime runtime, String path) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        kotlin.jvm.internal.o.g(path, "path");
        g gVar = this.f83382a;
        if (g.a(gVar, runtime)) {
            m2.j("MicroMsg.AppBrandScreenshotForwardComponent", "onScreenshotTaken, pageIsCompletelyBlocked", null);
            return;
        }
        Iterator it = gVar.f83385a.iterator();
        while (it.hasNext()) {
            ((g0) it.next()).a(runtime, path);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.screenshot.g0
    public void b(AppBrandRuntime runtime, String fromPath, String toPath) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        kotlin.jvm.internal.o.g(fromPath, "fromPath");
        kotlin.jvm.internal.o.g(toPath, "toPath");
        g gVar = this.f83382a;
        if (g.a(gVar, runtime)) {
            m2.j("MicroMsg.AppBrandScreenshotForwardComponent", "onScreenshotMove, pageIsCompletelyBlocked", null);
            return;
        }
        Iterator it = gVar.f83385a.iterator();
        while (it.hasNext()) {
            ((g0) it.next()).b(runtime, fromPath, toPath);
        }
    }
}
