package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class h9 extends f {
    private static final int CTRL_INDEX = 1458;
    private static final String NAME = "openMyAddress";

    /* renamed from: g, reason: collision with root package name */
    public final int f76503g = je.a.a(this);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject data, int i16) {
        com.tencent.mm.plugin.appbrand.k6 k6Var;
        AppBrandInitConfigWC appBrandInitConfigWCA0;
        c0 c0Var = (c0) lVar;
        kotlin.jvm.internal.o.g(data, "data");
        if (c0Var == null) {
            return;
        }
        int iOptInt = data.optInt("selectedAddressId", -1);
        String strOptString = data.optString("from", "select");
        Intent intent = new Intent();
        AppBrandRuntime runtime = c0Var.getRuntime();
        if ((runtime instanceof com.tencent.mm.plugin.appbrand.k6) && (appBrandInitConfigWCA0 = (k6Var = (com.tencent.mm.plugin.appbrand.k6) runtime).a0()) != null && appBrandInitConfigWCA0.D1.c()) {
            if (!k6Var.f79175w2.g()) {
                intent.putExtra("content_view_height", appBrandInitConfigWCA0.D1.f72936d);
                intent.putExtra("click_empty_close", appBrandInitConfigWCA0.D1.f72938f);
            }
            if (appBrandInitConfigWCA0.D1.f72940h) {
                intent.putExtra("force_light_mode", true);
            }
        }
        intent.putExtra("req_app_id", c0Var.getAppId());
        intent.putExtra("enter_scene_address", 2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenMyAddress", "invoke from: " + strOptString, null);
        if (kotlin.jvm.internal.o.b(strOptString, "select")) {
            intent.putExtra("pageTitle", com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.mjo));
            intent.putExtra("init_addr_id", iOptInt);
            intent.putExtra("KEY_ITEM_SHOW_EDIT", true);
            intent.putExtra("KEY_ITEM_SHOW_COPY", false);
            intent.putExtra("item_selectable", true);
            Activity activityU = c0Var.getRuntime().U();
            ue.h hVarA = ue.h.a(activityU);
            if (hVarA != null) {
                hVarA.f(new g9(this, c0Var, i16));
            }
            oq4.l.o(activityU, "address", ".ui.WalletSelectAddrUI", intent, this.f76503g, false);
            return;
        }
        if (kotlin.jvm.internal.o.b(strOptString, "manage")) {
            intent.putExtra("pageTitle", com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.mjg));
            intent.putExtra("KEY_ITEM_SHOW_COPY", true);
            intent.putExtra("KEY_ITEM_SHOW_EDIT", false);
            Activity activityU2 = c0Var.getRuntime().U();
            if (activityU2 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenMyAddress", "invoke appId:%s, callbackId:%d, context == null", c0Var.getAppId(), Integer.valueOf(i16));
                c0Var.a(i16, o("fail:internal error invalid android context"));
            } else {
                ue.h hVarA2 = ue.h.a(activityU2);
                if (hVarA2 != null) {
                    hVarA2.f(new f9(this, c0Var, i16));
                }
                oq4.l.o(activityU2, "address", ".ui.WalletSelectAddrUI", intent, this.f76503g, false);
            }
        }
    }
}
