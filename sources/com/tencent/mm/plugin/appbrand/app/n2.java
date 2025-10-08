package com.tencent.mm.plugin.appbrand.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.appbrand.ui.AppBrandLauncherUI;
import java.util.ArrayList;
import java.util.Collections;

@cv4.b(dependencies = {PluginAppBrand.class})
/* loaded from: classes6.dex */
public final class n2 extends bv4.w implements com.tencent.mm.plugin.appbrand.service.e5 {
    public void aa(Context context, int i16, boolean z16) {
        if (!z16) {
            z16 = vc1.a.c();
        }
        Context context2 = context == null ? com.tencent.mm.sdk.platformtools.a3.f181960a : context;
        Intent intent = new Intent(context2, (Class<?>) AppBrandLauncherUI.class);
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        Intent intentAddFlags = intent.putExtra("extra_start_activity_click_timestamp_ms", System.currentTimeMillis()).putExtra("extra_enter_scene", i16).putExtra("extra_show_recommend", z16).addFlags(context instanceof Activity ? 0 : 268435456);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intentAddFlags);
        Collections.reverse(arrayList);
        Context context3 = context2;
        ie0.a.d(context3, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/app/ExportUILauncher", "openLauncherUI", "(Landroid/content/Context;IZ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context3, "com/tencent/mm/plugin/appbrand/app/ExportUILauncher", "openLauncherUI", "(Landroid/content/Context;IZ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public void da(Context context, String str, String str2, String str3, int i16, String str4, com.tencent.mm.plugin.appbrand.service.d5 d5Var) {
        if (!(str2 == null || str2.length() == 0)) {
            str = str2;
        }
        if (!(str == null || str.length() == 0)) {
            ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).fa(str, new q0(str, d5Var, i16, str3, context));
        } else if (d5Var != null) {
            d5Var.onResult(-1, "Invalid username");
        }
    }

    public boolean fa() {
        if (((com.tencent.mm.plugin.appbrand.debugger.j0) bv4.n0.c(com.tencent.mm.plugin.appbrand.debugger.j0.class)) == null) {
            return false;
        }
        return com.tencent.mm.plugin.appbrand.ui.d4.g();
    }
}
