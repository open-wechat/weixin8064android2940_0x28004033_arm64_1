package com.tencent.mm.plugin.appbrand.menu.devtools;

import android.content.Context;
import com.tencent.luggage.sdk.config.AppBrandSysConfigLU;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.i6;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x3;
import h21.s0;

/* loaded from: classes6.dex */
public class m implements ba1.b {
    public static void d(com.tencent.mm.plugin.appbrand.y yVar, String str, boolean z16) {
        s0.b(str, z16);
        x3.h(new l(yVar, z16 ? yVar.getF139119d().getResources().getString(R.string.f46065kn) : yVar.getF139119d().getResources().getString(R.string.f46064km)));
    }

    @Override // ba1.b
    public void a(Context context, p5 p5Var, String str) {
        d((com.tencent.luggage.sdk.jsapi.component.b) p5Var, str, !r2.T1().i0().f28828w);
    }

    @Override // ba1.b
    public String b(Context context, p5 p5Var, String str) {
        return (((AppBrandSysConfigLU) ((com.tencent.luggage.sdk.jsapi.component.b) p5Var).b(AppBrandSysConfigLU.class)).f28828w ? context.getString(R.string.f46085l8) : context.getString(R.string.f46087la)).toString();
    }

    @Override // ba1.b
    public boolean c(Context context, p5 p5Var, String str) {
        ge.n nVarT1 = ((com.tencent.luggage.sdk.jsapi.component.b) p5Var).T1();
        r4 r4Var = s0.f258367a;
        com.tencent.mm.plugin.appbrand.performance.a aVar = (com.tencent.mm.plugin.appbrand.performance.a) nVarT1.T(com.tencent.mm.plugin.appbrand.performance.a.class, false);
        if (!((aVar == null || nVarT1.N1()) ? false : aVar.f82228e)) {
            if (!(((ib1.l0) bv4.n0.c(ib1.l0.class)) != null && i6.a(str).f73919o)) {
                return false;
            }
        }
        return true;
    }
}
