package af;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static volatile boolean f2820a;

    public static h81.f a(ze.f fVar) {
        if (!f2820a) {
            m2.j("AppBrand.MicroMsg.AudioOfVideoBackgroundPlayManagerProvider", "provide, not support", null);
            return null;
        }
        com.tencent.mm.plugin.appbrand.jsapi.l lVarL = fVar.l();
        AppBrandRuntime runtime = lVarL instanceof p5 ? ((p5) lVarL).getRuntime() : lVarL instanceof t8 ? ((t8) lVarL).getRuntime() : null;
        if (runtime == null) {
            m2.s("AppBrand.MicroMsg.AudioOfVideoBackgroundPlayManagerProvider", "provide, runtime is null", null);
            return null;
        }
        if (runtime.q0() || runtime.R) {
            m2.s("AppBrand.MicroMsg.AudioOfVideoBackgroundPlayManagerProvider", "provide, runtime is destroyed or finishing", null);
            return null;
        }
        h81.f fVar2 = (h81.f) runtime.Y(h81.f.class);
        if (fVar2 != null) {
            return fVar2;
        }
        m2.j("AppBrand.MicroMsg.AudioOfVideoBackgroundPlayManagerProvider", "provide, create", null);
        h81.f fVar3 = new h81.f(runtime);
        runtime.l(fVar3);
        return fVar3;
    }
}
