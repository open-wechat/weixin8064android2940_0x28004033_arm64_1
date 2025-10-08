package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class t8 extends f {
    public static final int CTRL_INDEX = 1260;
    public static final String NAME = "openAddressEditor";

    /* renamed from: g, reason: collision with root package name */
    public final int f78561g = je.a.a(this);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        Activity activityU;
        c0 c0Var = (c0) lVar;
        if (c0Var == null) {
            return;
        }
        AppBrandRuntime runtime = c0Var.getRuntime();
        if (runtime != null && (activityU = runtime.U()) != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiOpenAddressEditor", "invoke", null);
            ue.h.a(activityU).f(new s8(this, c0Var, i16));
            oq4.l.o(activityU, "address", ".ui.WalletAddAddressUI", null, this.f78561g, false);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.JsApiOpenAddressEditor", "invoke, activity is null", null);
        String str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
        if (str == null) {
            str = "";
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 4);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        c0Var.a(i16, u(str, jSONObject2));
    }
}
