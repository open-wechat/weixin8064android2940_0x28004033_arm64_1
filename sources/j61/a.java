package j61;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.page.g3;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class a {
    public a(kotlin.jvm.internal.i iVar) {
    }

    public final void a(AppBrandRuntime rt5, int i16) {
        p5 pageView;
        kotlin.jvm.internal.o.g(rt5, "rt");
        b bVar = new b(null);
        m2.j("AppBrandOnNavigateBackInterceptEvent", "[dispatch] type=" + i16, null);
        HashMap map = new HashMap(1);
        map.put("type", Integer.valueOf(i16));
        bVar.t(map);
        bVar.u(rt5.g0());
        bVar.m();
        g3 g3VarD0 = rt5.d0();
        if (g3VarD0 == null || (pageView = g3VarD0.getPageView()) == null) {
            return;
        }
        bVar.t(map);
        bVar.u(pageView);
        bVar.m();
    }
}
