package s31;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.xb;
import h21.e2;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class a {
    public a(i iVar) {
    }

    public final k6 a(k6 embedWxa) {
        xb xbVar;
        o.g(embedWxa, "embedWxa");
        if (b(embedWxa) && (xbVar = embedWxa.f70464e) != null && xbVar.m(embedWxa)) {
            return (k6) xbVar.i(embedWxa);
        }
        return null;
    }

    public final boolean b(k6 embedWxa) {
        o.g(embedWxa, "embedWxa");
        HalfScreenConfig halfScreenConfig = embedWxa.a0().D1;
        o.f(halfScreenConfig, "halfScreenConfig");
        if (halfScreenConfig.c()) {
            if (halfScreenConfig.D == e2.f258156e) {
                return true;
            }
        }
        return false;
    }

    public final boolean c(k6 host) {
        k6 k6Var;
        AppBrandRuntime appBrandRuntimeI;
        o.g(host, "host");
        xb xbVar = host.f70464e;
        if (xbVar != null && (k6Var = (k6) xbVar.getActiveRuntime()) != null && !o.b(host, k6Var) && b(k6Var)) {
            try {
                appBrandRuntimeI = xbVar.i(k6Var);
            } catch (Throwable unused) {
                appBrandRuntimeI = null;
            }
            if (appBrandRuntimeI == host) {
                return true;
            }
        }
        return false;
    }
}
