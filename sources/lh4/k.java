package lh4;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.appbrand.appcache.u3;
import com.tencent.mm.plugin.appbrand.appcache.v3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.util.HashMap;
import rd5.t0;
import wq4.lz2;
import wq4.mz2;

/* loaded from: classes6.dex */
public final class k {
    public k(kotlin.jvm.internal.i iVar) {
    }

    public final int a(String str) {
        try {
            return y.K.o(str + "-MinBizPkgVersion", 0);
        } catch (Exception e16) {
            k kVar = y.I;
            m2.n("MicroMsg.WebPrefetcherJsEngine", e16, "getMinPkgVersion:" + str, new Object[0]);
            return 0;
        }
    }

    public final u3 b(String str, di5.a aVar) {
        u3 u3Var;
        u3 u3Var2 = null;
        if (str == null) {
            return null;
        }
        HashMap map = y.U;
        synchronized (map) {
            u3Var = (u3) map.get(str);
            if (u3Var == null) {
                u3 u3Var3 = (u3) aVar.invoke();
                if (u3Var3 != null) {
                    map.put(str, u3Var3);
                    k kVar = y.I;
                    de5.c cVar = y.T;
                    if (cVar != null) {
                        cVar.cancel(false);
                    }
                    y.T = null;
                    y.T = ((t0) t0.f344539d).j(h.f298205d, 5000L);
                    u3Var2 = u3Var3;
                }
                u3Var = u3Var2;
            }
        }
        return u3Var;
    }

    public final a c(String str) {
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (!vs4.c.a()) {
            return null;
        }
        kh4.n nVar = kh4.w.f289556y;
        kh4.j jVarA = nVar.a("prefetcher/" + str + ".wspkg", true, "", "matchDebugManifest");
        String str3 = jVarA.f289531c;
        if (w6.k(str3)) {
            k kVar = y.I;
            m2.j("MicroMsg.WebPrefetcherJsEngine", "matchDebugManifest " + str + " path=" + str3, null);
            try {
                lf0.g gVar = new lf0.g(v3.a(kh4.n.b(nVar, jVarA, e.f298202d, null, false, 4, null), "/config.json"));
                lz2 lz2Var = new lz2();
                lz2Var.f404521d = gVar.optString("domain");
                mz2 mz2Var = new mz2();
                mz2Var.f405265d = gVar.optString(ConstantsKinda.INTENT_LITEAPP_PATH);
                mz2Var.f405270i = str;
                mz2Var.f405266e = gVar.optString("manifest");
                return new a(lz2Var, mz2Var, null, 0, 0, true, null, 92, null);
            } catch (Exception e16) {
                k kVar2 = y.I;
                m2.n("MicroMsg.WebPrefetcherJsEngine", e16, "matchDebugManifest", new Object[0]);
            }
        }
        return null;
    }
}
