package com.tencent.mm.plugin.wallet_core.utils;

import android.app.Activity;
import android.os.Bundle;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import org.json.JSONObject;
import pb0.a3;

/* loaded from: classes10.dex */
public abstract class a1 {

    /* renamed from: a */
    public static long f170813a;

    public static String a(int i16) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("EnterScene", i16);
            return jSONObject.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static void b(Activity activity, int i16, int i17) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10932, Integer.valueOf(i17), Integer.valueOf(i16));
    }

    public static void c(Activity activity, PayInfo payInfo, Orders orders, int i16) {
        if (((a3) bv4.n0.c(a3.class)).Ma().w() || payInfo == null || orders == null) {
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10725, Integer.valueOf(i16), Integer.valueOf(payInfo.f181649e), Integer.valueOf((int) (orders.f169646h * 100.0d)), orders.f169649m);
    }

    public static void d(Activity activity, Bundle bundle, int i16) {
        com.tencent.mm.wallet_core.h hVarG = com.tencent.mm.wallet_core.a.g(activity);
        if (((a3) bv4.n0.c(a3.class)).Ma().w() || hVarG == null || !hVarG.s()) {
            if (((a3) bv4.n0.c(a3.class)).Ma().w() || bundle == null || !bundle.getBoolean("key_is_bind_reg_process", false)) {
                return;
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10932, Integer.valueOf(i16), Integer.valueOf(bundle.getInt("key_bind_scene", 0)));
            return;
        }
        PayInfo payInfo = (PayInfo) bundle.getParcelable("key_pay_info");
        Orders orders = (Orders) bundle.getParcelable("key_orders");
        if (payInfo == null || orders == null) {
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10725, Integer.valueOf(i16), Integer.valueOf(payInfo.f181649e), Integer.valueOf((int) (orders.f169646h * 100.0d)), orders.f169649m);
    }

    public static void e() {
        f170813a = System.currentTimeMillis();
    }
}
