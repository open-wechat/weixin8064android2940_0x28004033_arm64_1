package af1;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.y;

/* loaded from: classes8.dex */
public abstract class u {
    public static final com.tencent.mm.plugin.appbrand.jsruntime.t a(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        AppBrandRuntime runtime;
        t8 t8VarG0;
        y yVar = lVar instanceof y ? (y) lVar : null;
        if (yVar == null || (runtime = yVar.getRuntime()) == null || (t8VarG0 = runtime.g0()) == null) {
            return null;
        }
        return t8VarG0.getF139120e();
    }
}
