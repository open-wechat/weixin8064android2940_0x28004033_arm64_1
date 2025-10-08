package kc1;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.f0;
import com.tencent.mm.plugin.appbrand.menu.t0;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.service.c0;
import tw4.g4;

/* loaded from: classes6.dex */
public final class z extends ba1.a {
    public z() {
        super(37);
    }

    @Override // ba1.a
    public void a(Context context, p5 p5Var, g4 menu, String str) {
        com.tencent.luggage.sdk.jsapi.component.b pageView = (com.tencent.luggage.sdk.jsapi.component.b) p5Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pageView, "pageView");
        kotlin.jvm.internal.o.g(menu, "menu");
        f0 f0VarT = pageView.T1().T(a.class, true);
        kotlin.jvm.internal.o.d(f0VarT);
        int iOrdinal = ((a) f0VarT).f288334d.ordinal();
        if (iOrdinal == 0) {
            menu.g(37, context.getString(R.string.m4p), R.raw.app_brand_translate);
        } else {
            if (iOrdinal != 1) {
                return;
            }
            menu.g(37, context.getString(R.string.lyb), R.raw.app_brand_cancel_translate);
        }
    }

    @Override // ba1.a
    public void c(Context context, p5 p5Var, String str, t0 t0Var) throws Resources.NotFoundException {
        com.tencent.luggage.sdk.jsapi.component.b pageView = (com.tencent.luggage.sdk.jsapi.component.b) p5Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pageView, "pageView");
        f0 f0VarT = pageView.T1().T(a.class, true);
        kotlin.jvm.internal.o.d(f0VarT);
        k kVar = ((a) f0VarT).f288334d;
        if (kVar == k.f288344g) {
            o oVar = new o();
            c0 c0VarC1 = ((h7) pageView).c1();
            kotlin.jvm.internal.o.f(c0VarC1, "getService(...)");
            oVar.x(c0VarC1, 1);
            return;
        }
        if (kVar == k.f288343f) {
            f fVar = f.f288338a;
            ge.n nVarT1 = pageView.T1();
            kotlin.jvm.internal.o.f(nVarT1, "getRuntime(...)");
            fVar.a(nVarT1);
        }
    }
}
