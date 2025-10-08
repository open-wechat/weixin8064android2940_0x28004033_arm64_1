package com.tencent.mm.plugin.appbrand.menu;

import android.content.Context;
import android.content.SharedPreferences;
import c81.r1;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.midas.api.APMidasPayAPI;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.MultiProcessSharedPreferences;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.HashMap;

/* loaded from: classes6.dex */
public abstract class y0 {
    public static void a(h7 h7Var, t0 t0Var) {
        AppBrandSysConfigWC appBrandSysConfigWCI0 = h7Var.T1().i0();
        x0 x0Var = new x0();
        HashMap map = new HashMap();
        map.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, appBrandSysConfigWCI0.f258266d);
        map.put("desc", "");
        map.put(ConstantsKinda.INTENT_LITEAPP_PATH, h7Var.f1());
        r1 r1VarF2 = h7Var.f2();
        map.put("webViewUrl", r1VarF2 != null ? r1VarF2.getWebView().getUrl() : null);
        map.put("imgUrl", appBrandSysConfigWCI0.f258268f);
        map.put("mode", k1.c(t0Var, "enable_share_with_share_ticket", false) ? "withShareTicket" : APMidasPayAPI.ACCOUNT_TYPE_COMMON);
        map.put("dynamic", Boolean.valueOf(k1.c(t0Var, "enable_share_dynamic", false)));
        map.put(oa.b.ORIGIN, "weixin");
        k1.d(t0Var, "user_clicked_share_btn", true);
        x0Var.v((com.tencent.mm.plugin.appbrand.service.c0) h7Var.T1().f70473p, h7Var.getComponentId());
        x0Var.t(map);
        x0Var.m();
    }

    public static void b(Context context, h7 h7Var, t0 t0Var, Runnable runnable) {
        AppBrandSysConfigWC appBrandSysConfigWCI0 = h7Var.T1().i0();
        SharedPreferences sharedPreferencesB = MultiProcessSharedPreferences.b(context, "pref_appbrand_" + h7Var.T1().a0().f28811x0, 4);
        if (appBrandSysConfigWCI0.f258277r.f71036d == 1) {
            r4 r4Var = (r4) sharedPreferencesB;
            if (!r4Var.contains("has_share_dev_tips")) {
                r4Var.putLong("has_share_dev_tips", System.currentTimeMillis()).commit();
                tw4.e1.o(context, R.string.f46110lx, R.string.f46545yv, false, new v0(runnable, h7Var, t0Var));
                return;
            }
        }
        if (appBrandSysConfigWCI0.f258277r.f71036d == 2) {
            r4 r4Var2 = (r4) sharedPreferencesB;
            if (!r4Var2.contains("has_share_beta_tips")) {
                r4Var2.putLong("has_share_beta_tips", System.currentTimeMillis()).commit();
                tw4.e1.o(context, R.string.f46109lw, R.string.f46545yv, false, new w0(runnable, h7Var, t0Var));
                return;
            }
        }
        if (runnable != null) {
            runnable.run();
        }
        a(h7Var, t0Var);
    }
}
