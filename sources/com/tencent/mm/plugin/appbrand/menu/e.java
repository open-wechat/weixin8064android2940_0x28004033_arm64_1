package com.tencent.mm.plugin.appbrand.menu;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.jsapi.ef;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.g4;

/* loaded from: classes6.dex */
public class e extends ba1.a {

    /* renamed from: b */
    public static final d f80986b = new d();

    public e() {
        super(0);
    }

    @Override // ba1.a
    public void a(Context context, p5 p5Var, g4 g4Var, String str) {
        AppBrandSysConfigWC appBrandSysConfigWCI0 = ((h7) p5Var).T1().i0();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = appBrandSysConfigWCI0.X;
        m2.j("MicroMsg.MenuDelegate_CopyPath", "current time = %d , expire time = %d, time interval in seconds = %d", Long.valueOf(jCurrentTimeMillis), Long.valueOf(j16), Long.valueOf((j16 - jCurrentTimeMillis) / 1000));
        int iOrdinal = (!((System.currentTimeMillis() > j16 ? 1 : (System.currentTimeMillis() == j16 ? 0 : -1)) > 0) ? u0.SHOW_CLICKABLE : u0.HIDDEN).ordinal();
        int i16 = this.f13712a;
        if (iOrdinal == 1) {
            g4Var.g(i16, context.getString(R.string.ki), R.raw.app_brand_menu_copy_path);
        } else {
            if (iOrdinal != 2) {
                return;
            }
            g4Var.l(i16, context.getString(R.string.ki), R.raw.app_brand_menu_copy_path, true);
        }
    }

    @Override // ba1.a
    public void c(Context context, p5 p5Var, String str, t0 t0Var) {
        h7 h7Var = (h7) p5Var;
        d dVar = f80986b;
        dVar.f80924a = str;
        dVar.f80925b = h7Var.e1();
        ef.f76078a.b(com.tencent.mm.plugin.appbrand.jsapi.c1.f75641e, 10000L, dVar);
        new com.tencent.mm.plugin.appbrand.jsapi.s0(false).x(h7Var.M0(), h7Var.c1());
    }
}
