package com.tencent.mm.plugin.appbrand.menu;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ad.ui.AppBrandAdUI;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import tw4.g4;

/* loaded from: classes6.dex */
public class k0 extends ba1.a {
    public k0() {
        super(3);
    }

    public static u0 d(Context context, h7 h7Var) {
        AppBrandSysConfigWC appBrandSysConfigWCI0 = h7Var.T1().i0();
        if (appBrandSysConfigWCI0 != null && h21.a.f258088e.a(appBrandSysConfigWCI0) == 1) {
            return u0.HIDDEN;
        }
        if (e(h7Var)) {
            Map map = g11.j.f235055a;
            if (!(context instanceof AppBrandAdUI) && !s31.b.a(h7Var.T1())) {
                return u0.SHOW_CLICKABLE;
            }
        }
        return u0.SHOW_UNCLICKABLE;
    }

    public static boolean e(h7 h7Var) {
        AppBrandSysConfigWC appBrandSysConfigWCI0 = h7Var.T1().i0();
        if ((appBrandSysConfigWCI0 != null && appBrandSysConfigWCI0.f258277r.f71036d == 0 && h21.a.f258088e.a(appBrandSysConfigWCI0) == 2) || h7Var.U0(3) == null) {
            return false;
        }
        return !h7Var.U0(3).f81031c;
    }

    @Override // ba1.a
    public void a(Context context, p5 p5Var, g4 g4Var, String str) throws Resources.NotFoundException {
        int iOrdinal = d(context, (h7) p5Var).ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                return;
            }
            g4Var.j(this.f13712a, context.getString(R.string.a2w), R.raw.icons_filled_share, context.getResources().getColor(R.color.m), true);
        } else {
            g4Var.h(this.f13712a, context.getString(R.string.a2w), R.raw.icons_filled_share, context.getResources().getColor(R.color.m));
        }
    }

    @Override // ba1.a
    public void c(Context context, p5 p5Var, String str, t0 t0Var) {
        h7 h7Var = (h7) p5Var;
        com.tencent.mm.plugin.appbrand.report.s0.e(str, h7Var.e1(), 39, "", x8.i1(), 1, 0);
        com.tencent.mm.plugin.appbrand.weishi.c.a(h7Var.T1());
        y0.b(context, h7Var, t0Var, null);
    }
}
