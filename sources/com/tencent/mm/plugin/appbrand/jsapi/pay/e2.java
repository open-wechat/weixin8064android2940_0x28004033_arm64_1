package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import java.util.HashMap;
import java.util.concurrent.ExecutionException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class e2 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 285;
    public static final String NAME = "requestVirtualPayment";

    /* renamed from: g, reason: collision with root package name */
    public boolean f77727g = false;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws ExecutionException, InterruptedException {
        t8 t8Var = (t8) lVar;
        if (jSONObject == null) {
            t8Var.a(i16, o("fail"));
            return;
        }
        Activity activityP0 = t8Var.p0();
        if (activityP0 == null) {
            t8Var.a(i16, o("fail:internal error invalid android context"));
            return;
        }
        if (this.f77727g) {
            HashMap map = new HashMap();
            map.put("errCode", 2);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiRequestVirtualPayment", "errCode: %d, errMsg: an order is being paid", 2);
            t8Var.a(i16, r("fail an order is being paid", map));
            return;
        }
        this.f77727g = true;
        c2 c2Var = new c2(this, t8Var, i16);
        p5 p5VarL0 = t8Var.l0();
        if (p5VarL0 != null) {
            jd.g gVar = (jd.g) p5VarL0.P0(jd.g.class);
            if (gVar != null) {
                ((jd.o) gVar).S(true, true, null);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiRequestVirtualPayment", "hy: associated page view is null!!", null);
        }
        Intent intent = new Intent();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRequestVirtualPayment", "iap payment start ... data : " + jSONObject, null);
        intent.putExtra("key_appid", t8Var.getAppId());
        intent.putExtra("key_product_id", jSONObject.optString("priceLevel"));
        intent.putExtra("key_price", jSONObject.optString("priceLevel"));
        intent.putExtra("key_currency_type", jSONObject.optString("currencyType", "CNY"));
        intent.putExtra("key_desc", jSONObject.optString("desc"));
        intent.putExtra("key_count", jSONObject.optInt("count", 1));
        intent.putExtra("key_is_mini_program", true);
        intent.putExtra("key_busiid", jSONObject.optString("outTradeNo"));
        intent.putExtra("key_virtual_pay_sign", jSONObject.optString("virtualPaySign"));
        intent.putExtra("key_attach", jSONObject.optString("attach"));
        intent.putExtra("key_extInfo", jSONObject.optString("extInfo"));
        k6 k6Var = (k6) t8Var.getRuntime();
        if (k6Var != null && k6Var.H1() != null) {
            intent.putExtra("key_wxAppScene", k6Var.H1().f82713f);
            intent.putExtra("key_wxAppRawScene", k6Var.H1().f82716i);
        }
        if (p5VarL0 != null && p5VarL0.k1()) {
            intent.putExtra("key_request_fullscreen", true);
        }
        ue.h.a(activityP0).f(new d2(this, c2Var));
        oq4.l.n(activityP0, "wallet_index", ".ui.WalletIapUI", intent, hashCode() & 65535);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public boolean z() {
        return true;
    }
}
