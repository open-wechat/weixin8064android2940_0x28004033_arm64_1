package com.tencent.mm.plugin.appbrand.jsapi.wccoin;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class u extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1140;
    public static final String NAME = "enterWCCoinHomePage";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var = (com.tencent.mm.plugin.appbrand.jsapi.c0) lVar;
        if (c0Var == null || jSONObject == null) {
            return;
        }
        EnterWCCoinHomePageRequest enterWCCoinHomePageRequest = new EnterWCCoinHomePageRequest();
        String strOptString = jSONObject.optString("businessId");
        kotlin.jvm.internal.o.f(strOptString, "optString(...)");
        enterWCCoinHomePageRequest.b(strOptString);
        t tVar = new t(c0Var, i16, this);
        Context context = c0Var.getContext();
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        AppBrandProcessProxyUI.N6(context, AppBrandProcessProxyUI.class, enterWCCoinHomePageRequest, tVar, null);
    }
}
