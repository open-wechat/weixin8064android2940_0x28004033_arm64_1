package com.tencent.mm.plugin.appbrand.menu;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.ui.AppBrandAuthorizeUI;
import com.tencent.mm.sdk.platformtools.x8;
import tw4.g4;

/* loaded from: classes6.dex */
public class j0 extends ba1.a {
    public j0() {
        super(23);
    }

    @Override // ba1.a
    public void a(Context context, p5 p5Var, g4 g4Var, String str) {
        g4Var.g(this.f13712a, context.getString(R.string.jr), R.raw.appbrand_menu_setting);
    }

    @Override // ba1.a
    public void c(Context context, p5 p5Var, String str, t0 t0Var) {
        h7 h7Var = (h7) p5Var;
        String str2 = h7Var.T1().a0().f28810x;
        if (x8.K0(str2)) {
            return;
        }
        Intent intentPutExtra = new Intent(context, (Class<?>) AppBrandAuthorizeUI.class).putExtra("key_username", str2);
        intentPutExtra.putExtra("key_app_authorize_profile", true);
        oq4.l.j(context, "appbrand", ".ui.AppBrandAuthorizeUI", intentPutExtra, null);
        com.tencent.mm.plugin.appbrand.report.s0.e(h7Var.getAppId(), h7Var.e1(), 30, "", x8.i1(), 1, 0);
    }
}
