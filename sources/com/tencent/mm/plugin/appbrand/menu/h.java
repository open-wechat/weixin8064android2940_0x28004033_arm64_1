package com.tencent.mm.plugin.appbrand.menu;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ad.ui.AppBrandAdUI;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.jsapi.ef;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.Map;
import tw4.g4;

/* loaded from: classes6.dex */
public class h extends ba1.a {

    /* renamed from: b */
    public final g f81007b;

    public h() {
        super(30);
        this.f81007b = new g(null);
    }

    public static u0 d(h7 h7Var, Context context) {
        AppBrandSysConfigWC appBrandSysConfigWCI0 = h7Var.T1().i0();
        int iA = appBrandSysConfigWCI0 != null ? h21.a.f258089f.a(appBrandSysConfigWCI0) : 0;
        int i16 = ac1.y.f2356a;
        r4 r4VarA = com.tencent.mm.plugin.appbrand.app.k0.f70805a.a();
        kotlin.jvm.internal.o.d(r4VarA);
        Boolean boolValueOf = Boolean.valueOf(r4VarA.getBoolean("last_appbrand_switch_short_link_highlight", false));
        boolValueOf.booleanValue();
        if (!boolValueOf.booleanValue() || iA == 1) {
            return u0.HIDDEN;
        }
        if (k0.e(h7Var) && iA == 0 && !s31.b.a(h7Var.T1())) {
            Map map = g11.j.f235055a;
            if (!(context instanceof AppBrandAdUI)) {
                return u0.SHOW_CLICKABLE;
            }
        }
        return u0.SHOW_UNCLICKABLE;
    }

    @Override // ba1.a
    public void a(Context context, p5 p5Var, g4 g4Var, String str) {
        int iOrdinal = d((h7) p5Var, context).ordinal();
        int i16 = this.f13712a;
        if (iOrdinal == 1) {
            g4Var.g(i16, context.getString(R.string.kj), R.raw.app_brand_menu_copy_shortlink);
        } else {
            if (iOrdinal != 2) {
                return;
            }
            g4Var.l(i16, context.getString(R.string.kj), R.raw.app_brand_menu_copy_shortlink, true);
        }
    }

    @Override // ba1.a
    public void c(Context context, p5 p5Var, String str, t0 t0Var) {
        h7 h7Var = (h7) p5Var;
        g gVar = this.f81007b;
        gVar.f80989a = str;
        gVar.f80990b = h7Var.e1();
        gVar.f80991c = h7Var;
        ef.f76078a.b(com.tencent.mm.plugin.appbrand.jsapi.c1.f75640d, 10000L, gVar);
        new com.tencent.mm.plugin.appbrand.jsapi.s0(true).x(h7Var.M0(), h7Var.c1());
    }
}
