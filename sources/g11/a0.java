package g11;

import com.tencent.mm.autogen.mmdata.rpt.AppBrandSplashAdWorkerReportStruct;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class a0 {

    /* renamed from: c */
    public static final z f234980c = new z(null);

    /* renamed from: d */
    public static final ConcurrentHashMap f234981d = new ConcurrentHashMap();

    /* renamed from: e */
    public static final ConcurrentHashMap f234982e = new ConcurrentHashMap();

    /* renamed from: a */
    public final e f234983a = new e();

    /* renamed from: b */
    public AppBrandSplashAdWorkerReportStruct f234984b;

    public a0(kotlin.jvm.internal.i iVar) {
    }

    public static final e a(AppBrandRuntime appBrandRuntime) {
        z zVar = f234980c;
        if (appBrandRuntime == null) {
            return null;
        }
        return zVar.a(appBrandRuntime).f234983a;
    }

    public static final e b(String str) {
        AppBrandRuntime appBrandRuntime;
        z zVar = f234980c;
        if ((str == null || str.length() == 0) || (appBrandRuntime = (AppBrandRuntime) f234982e.get(str)) == null) {
            return null;
        }
        return zVar.a(appBrandRuntime).f234983a;
    }

    public static final AppBrandSplashAdWorkerReportStruct c(AppBrandRuntime runtime) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        a0 a0Var = (a0) f234981d.get(runtime);
        if (a0Var != null) {
            return a0Var.f234984b;
        }
        return null;
    }
}
