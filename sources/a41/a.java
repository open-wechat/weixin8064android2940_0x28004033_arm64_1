package a41;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.y;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.jvm.internal.o;
import lb1.y1;
import nb1.g;

/* loaded from: classes8.dex */
public final class a implements c {
    @Override // a41.c
    public d Q7(y component) {
        g gVarE0;
        o.g(component, "component");
        AppBrandRuntime runtime = component.getRuntime();
        if (runtime == null || (gVarE0 = runtime.k0()) == null) {
            gVarE0 = component.e0();
        }
        o.d(gVarE0);
        Context context = component.getContext();
        if (context == null) {
            context = a3.f181960a;
        }
        o.d(context);
        String appId = component.getAppId();
        o.f(appId, "getAppId(...)");
        y1 y1Var = new y1(context, appId, gVarE0);
        if ((!(ue.y.f372556b != null ? r5.e() : false)) && gVarE0.isLargeScreenWindow()) {
            y1Var.b(1);
        }
        return y1Var;
    }
}
