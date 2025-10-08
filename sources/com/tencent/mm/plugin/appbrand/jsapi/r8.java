package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class r8 extends f {
    public static final int CTRL_INDEX = 62;
    public static final String NAME = "openAddress";

    /* renamed from: g, reason: collision with root package name */
    public final int f77980g = je.a.a(this);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.k6 k6Var;
        AppBrandInitConfigWC appBrandInitConfigWCA0;
        c0 c0Var = (c0) lVar;
        Intent intent = new Intent();
        C(intent, c0Var, jSONObject);
        intent.putExtra("req_app_id", c0Var.getAppId());
        intent.putExtra("launch_from_appbrand", true);
        intent.putExtra("KEY_ITEM_SHOW_EDIT", true);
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
        Activity activityU = runtime.U();
        if (activityU == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenAddress", "invoke appId:%s, callbackId:%d, context == null", c0Var.getAppId(), Integer.valueOf(i16));
            c0Var.a(i16, o("fail:internal error invalid android context"));
        } else {
            ue.h.a(activityU).f(new q8(this, c0Var, i16));
            intent.putExtra("enter_scene_address", 2);
            oq4.l.o(activityU, "address", ".ui.WalletSelectAddrUI", intent, this.f77980g, false);
        }
    }

    public void C(Intent intent, c0 c0Var, JSONObject jSONObject) {
    }
}
