package com.tencent.mm.plugin.appbrand.menu;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import tw4.g4;

/* loaded from: classes6.dex */
public class c0 extends ba1.a {
    public c0() {
        super(31);
    }

    @Override // ba1.a
    public void a(Context context, p5 p5Var, g4 g4Var, String str) throws Resources.NotFoundException {
        if (((h7) p5Var).U0(31).f81031c) {
            return;
        }
        g4Var.h(this.f13712a, context.getString(R.string.a2u), R.raw.appbrand_menu_sales_driving, context.getResources().getColor(R.color.dl));
    }

    @Override // ba1.a
    public void c(Context context, p5 p5Var, String str, t0 t0Var) {
        h7 h7Var = (h7) p5Var;
        com.tencent.mm.plugin.appbrand.report.s0.e(str, h7Var.e1(), 39, "", x8.i1(), 1, 0);
        t61.b bVar = new t61.b();
        HashMap map = new HashMap();
        bVar.u(h7Var.c1());
        m2.j("MicroMsg.OnSalesDrivingMessageJsEvent", "dispatch data", null);
        bVar.t(map);
        bVar.m();
        m2.j("MicroMsg.MenuDelegate_SalesDriving", "performItemClick", null);
    }
}
