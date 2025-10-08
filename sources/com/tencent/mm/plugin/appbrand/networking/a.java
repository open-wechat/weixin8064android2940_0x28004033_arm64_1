package com.tencent.mm.plugin.appbrand.networking;

import android.util.Log;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public abstract class a {
    public static final boolean a(String str, String str2) {
        boolean z16 = true;
        if (!(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_app_brand_cgi_valid_check, 1) == 1)) {
            return true;
        }
        String str3 = str == null ? "" : str;
        String str4 = str2 != null ? str2 : "";
        if ((str == null && str2 == null) || (wk5.n0.K(str3) && (wk5.n0.K(str4) || !wk5.i0.l(str4, "@app", false) || str4.length() < 5))) {
            z16 = false;
        }
        if (!z16) {
            m2.e("MicroMsg.AppBrandCgiArgsCheckUtil", "isValidCgiArgs: invalid cgi args appId [" + str + "] userName [" + str2 + "] stack [" + Log.getStackTraceString(new Throwable()) + ']', null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(369, 34);
        }
        return z16;
    }
}
