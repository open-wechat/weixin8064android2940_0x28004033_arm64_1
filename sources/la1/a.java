package la1;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.jsapi.c0;
import ge.n;
import java.util.Objects;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class a {
    public a(kotlin.jvm.internal.i iVar) {
    }

    public final g a(c0 component) {
        g gVar;
        o.g(component, "component");
        AppBrandRuntime runtime = component.getRuntime();
        o.e(runtime, "null cannot be cast to non-null type com.tencent.luggage.sdk.runtime.AppBrandRuntimeLU");
        n nVar = (n) runtime;
        if (nVar.Q1[0] != null) {
            gVar = nVar.Q1[0];
        } else if (nVar.q0() || nVar.R) {
            gVar = null;
        } else {
            synchronized (nVar.Q1) {
                g[] gVarArr = nVar.Q1;
                if (gVarArr[0] == null) {
                    com.tencent.mm.plugin.appbrand.networking.c0 c0Var = (com.tencent.mm.plugin.appbrand.networking.c0) nVar.i1(com.tencent.mm.plugin.appbrand.networking.c0.class);
                    Objects.requireNonNull(c0Var);
                    gVarArr[0] = new g(nVar, c0Var);
                }
            }
            gVar = nVar.Q1[0];
        }
        o.f(gVar, "getCgiServiceImplByLibServer(...)");
        return gVar;
    }
}
