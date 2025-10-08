package nb1;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.jsapi.c0;
import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.plugin.appbrand.utils.o2;
import com.tencent.mm.plugin.appbrand.utils.p2;
import com.tencent.mm.plugin.appbrand.xb;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class q implements o2 {
    public q(kotlin.jvm.internal.i iVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.o2
    public p2 a(t tVar) {
        com.tencent.mm.plugin.appbrand.utils.o oVar;
        Context context;
        Context context2;
        xb xbVar;
        g windowAndroid;
        n orientationHandler;
        if (tVar instanceof c0) {
            AppBrandRuntime runtime = ((c0) tVar).getRuntime();
            if (runtime != null && (xbVar = runtime.f70464e) != null && (windowAndroid = xbVar.getWindowAndroid()) != null && (orientationHandler = windowAndroid.getOrientationHandler()) != null) {
                return new r(orientationHandler);
            }
            if (tVar == null || (context2 = tVar.getContext()) == null) {
                context2 = a3.f181960a;
            }
            kotlin.jvm.internal.o.d(context2);
            oVar = new com.tencent.mm.plugin.appbrand.utils.o(context2);
            m2.s("MicroMsg.AppBrand.WxaOrientationGetter", "create, something null, use AndroidOrientationGetter as fallback", null);
        } else {
            m2.s("MicroMsg.AppBrand.WxaOrientationGetter", "create, componentView is not AppBrandComponentWithExtra, use AndroidOrientationGetter as fallback", null);
            if (tVar == null || (context = tVar.getContext()) == null) {
                context = a3.f181960a;
            }
            kotlin.jvm.internal.o.d(context);
            oVar = new com.tencent.mm.plugin.appbrand.utils.o(context);
        }
        return oVar;
    }
}
