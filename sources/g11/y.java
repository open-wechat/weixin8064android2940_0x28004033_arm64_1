package g11;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/* loaded from: classes8.dex */
public final class y implements Function {

    /* renamed from: a */
    public final /* synthetic */ AppBrandRuntime f235092a;

    public y(AppBrandRuntime appBrandRuntime) {
        this.f235092a = appBrandRuntime;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        AppBrandRuntime it = (AppBrandRuntime) obj;
        kotlin.jvm.internal.o.g(it, "it");
        a0 a0Var = new a0(null);
        AppBrandRuntime appBrandRuntime = this.f235092a;
        x xVar = new x(appBrandRuntime, a0Var);
        kotlin.jvm.internal.o.g(appBrandRuntime, "<this>");
        String str = appBrandRuntime.f70470m;
        kotlin.jvm.internal.o.f(str, "getAppId(...)");
        je.k kVar = new je.k(str);
        xVar.invoke(kVar);
        appBrandRuntime.M.a(kVar);
        AppBrandRuntime appBrandRuntime2 = this.f235092a;
        ConcurrentHashMap concurrentHashMap = a0.f234982e;
        String str2 = appBrandRuntime2.f70470m;
        kotlin.jvm.internal.o.f(str2, "getAppId(...)");
        concurrentHashMap.put(str2, appBrandRuntime2);
        return a0Var;
    }
}
