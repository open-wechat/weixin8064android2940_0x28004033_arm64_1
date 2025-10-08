package com.tencent.mm.plugin.appbrand.menu;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.appusage.y5;
import com.tencent.mm.plugin.appbrand.i6;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import tw4.g4;

/* loaded from: classes6.dex */
public final class z extends ba1.a {
    public z() {
        super(12);
    }

    @Override // ba1.a
    public void a(Context context, p5 p5Var, g4 g4Var, String str) {
        h7 h7Var = (h7) p5Var;
        String str2 = h7Var.T1().a0().f28810x;
        int i16 = h7Var.T1().f70472o.f72851g;
        try {
            boolean zZ1 = ((y5) bv4.n0.c(y5.class)).Z1(str2, i16);
            g4Var.h(this.f13712a, zZ1 ? context.getString(R.string.s2) : context.getString(R.string.ry), zZ1 ? R.raw.appbrand_menu_modify_collection_remove : R.raw.appbrand_menu_modify_collection_add, 0);
            i6.a(str).f73911g = zZ1;
        } catch (Exception e16) {
            g4Var.removeItem(this.f13712a);
            m2.e("MicroMsg.MenuDelegate_ModifyCollection", "attachTo, query (%s %d) e = %s", str2, Integer.valueOf(i16), e16);
        }
    }

    @Override // ba1.a
    public void c(Context context, p5 p5Var, String str, t0 t0Var) {
        h7 h7Var = (h7) p5Var;
        boolean z16 = i6.b(str).f73911g;
        String str2 = h7Var.T1().a0().f28810x;
        int i16 = h7Var.T1().f70472o.f72851g;
        boolean z17 = false;
        try {
            if (!z16) {
                int iMb = ((y5) bv4.n0.c(y5.class)).mb(str2, i16);
                if (iMb == 0) {
                    le1.j jVar = new le1.j(context);
                    jVar.a(context.getResources().getString(R.string.rz));
                    jVar.b(1500L);
                    z17 = true;
                } else if (iMb == -2) {
                    com.tencent.mm.ui.widget.dialog.g0 g0VarX = tw4.e1.x(context, context.getResources().getString(R.string.ky, Integer.valueOf(((y5) bv4.n0.c(y5.class)).P6())), "", context.getResources().getString(R.string.x1), null);
                    if (g0VarX != null) {
                        g0VarX.setCanceledOnTouchOutside(false);
                        g0VarX.l(true);
                    }
                } else if (iMb == -3) {
                    com.tencent.mm.ui.widget.dialog.g0 g0VarX2 = tw4.e1.x(context, context.getResources().getString(R.string.j6), "", context.getResources().getString(R.string.x1), null);
                    if (g0VarX2 != null) {
                        g0VarX2.setCanceledOnTouchOutside(false);
                        g0VarX2.l(true);
                    }
                } else {
                    x3.h(new oc1.z(context, z16));
                }
            } else if (((y5) bv4.n0.c(y5.class)).Ff(str2, i16)) {
                le1.j jVar2 = new le1.j(context);
                jVar2.a(context.getResources().getString(R.string.s0));
                jVar2.b(1500L);
                z17 = true;
            } else {
                x3.h(new oc1.z(context, z16));
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.CollectionModifyInteractLogic", "performClick, (%s %d) added = %b, modify e = %s", str2, Integer.valueOf(i16), Boolean.valueOf(z16), e16);
            x3.h(new oc1.z(context, z16));
        }
        com.tencent.mm.plugin.appbrand.report.s0.e(str, h7Var.e1(), z16 ? 25 : 24, "", x8.i1(), z17 ? 1 : 2, 0);
        if (z17) {
            h7Var.T1().H1().f82715h = !z16 ? 1 : 2;
        }
    }
}
