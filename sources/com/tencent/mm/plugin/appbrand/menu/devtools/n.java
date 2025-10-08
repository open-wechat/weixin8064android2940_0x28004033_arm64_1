package com.tencent.mm.plugin.appbrand.menu.devtools;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.i6;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;

/* loaded from: classes6.dex */
public class n implements ba1.b {
    @Override // ba1.b
    public void a(Context context, p5 p5Var, String str) {
        h7 h7Var = (h7) p5Var;
        if (!((AppBrandSysConfigWC) h7Var.b(AppBrandSysConfigWC.class)).f28829x) {
            com.tencent.mm.plugin.appbrand.performance.h.c(str);
            co.a.makeText(context, R.string.f46198of, 0).show();
        } else {
            com.tencent.mm.plugin.appbrand.performance.h.a(str);
            co.a.makeText(context, R.string.f46192o9, 0).show();
        }
        h7Var.T1().O();
    }

    @Override // ba1.b
    public String b(Context context, p5 p5Var, String str) {
        return ((AppBrandSysConfigWC) ((h7) p5Var).b(AppBrandSysConfigWC.class)).f28829x ? context.getString(R.string.f46191o8) : context.getString(R.string.f46197oe);
    }

    @Override // ba1.b
    public boolean c(Context context, p5 p5Var, String str) {
        AppBrandSysConfigWC appBrandSysConfigWC = (AppBrandSysConfigWC) ((h7) p5Var).b(AppBrandSysConfigWC.class);
        if (appBrandSysConfigWC.f258277r.f71036d == 1 || appBrandSysConfigWC.f258277r.f71036d == 2 || vs4.c.a()) {
            return true;
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        return i6.a(str).f73919o;
    }
}
