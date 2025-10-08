package com.tencent.mm.plugin.appbrand.jsapi.finder;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;

/* loaded from: classes.dex */
public class g0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "openFinderProfile";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        if (!(lVar.getF139119d() instanceof Activity)) {
            lVar.a(i16, "fail");
            return;
        }
        if (jSONObject == null) {
            lVar.a(i16, "fail:data is null");
            return;
        }
        String strOptString = jSONObject.optString(d4.COL_USERNAME, "");
        if (x8.K0(strOptString)) {
            lVar.a(i16, "fail:username is null");
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("finder_username", strOptString);
        Context f139119d = lVar.getF139119d();
        if (a3.q()) {
            ((f5) bv4.n0.c(f5.class)).getClass();
            b32.a1 a1Var = b32.a1.f11528a;
            if (f139119d == null) {
                f139119d = a3.f181960a;
            }
            kotlin.jvm.internal.o.d(f139119d);
            a1Var.t(f139119d, intent);
        } else {
            if (f139119d == null) {
                f139119d = a3.f181960a;
            }
            OpenFinderProfileProxy$FinderProfileRequest openFinderProfileProxy$FinderProfileRequest = new OpenFinderProfileProxy$FinderProfileRequest(intent);
            Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
            AppBrandProcessProxyUI.N6(f139119d, AppBrandProcessProxyUI.class, openFinderProfileProxy$FinderProfileRequest, null, null);
        }
        String str = TextUtils.isEmpty(null) ? "ok" : null;
        String str2 = str != null ? str : "";
        String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 0);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        lVar.a(i16, u(str2, jSONObject2));
    }
}
