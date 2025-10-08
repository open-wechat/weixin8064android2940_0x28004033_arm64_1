package u81;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes6.dex */
public abstract class h {
    public static final AppBrandRuntime a(ze.f fVar) {
        kotlin.jvm.internal.o.g(fVar, "<this>");
        if (!(fVar instanceof com.tencent.mm.plugin.appbrand.extendplugin.b)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        com.tencent.mm.plugin.appbrand.jsapi.l lVarL = ((com.tencent.mm.plugin.appbrand.extendplugin.b) fVar).l();
        if (!(lVarL instanceof com.tencent.mm.plugin.appbrand.y)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        AppBrandRuntime runtime = ((com.tencent.mm.plugin.appbrand.y) lVarL).getRuntime();
        kotlin.jvm.internal.o.f(runtime, "getRuntime(...)");
        return runtime;
    }
}
