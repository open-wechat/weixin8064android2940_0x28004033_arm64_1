package com.tencent.mm.plugin.appbrand.jsapi.storage;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;

/* loaded from: classes8.dex */
public final class y extends com.tencent.mm.plugin.appbrand.jsapi.f {

    @Deprecated
    public static final int CTRL_INDEX = -2;

    @Deprecated
    public static final String NAME = "private_getBackgroundFetchData";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        int[] iArr;
        String str;
        String str2;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        if (c0Var == null) {
            return;
        }
        if (jSONObject == null) {
            str = TextUtils.isEmpty(null) ? "fail:empty request" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 1002);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            c0Var.a(i16, u(str2, jSONObject2));
            return;
        }
        int iOptInt = jSONObject.optInt("fetchType", -1);
        AppBrandSysConfigWC appBrandSysConfigWCI0 = c0Var.I0().i0();
        byte[] bArr = appBrandSysConfigWCI0.M;
        if ((bArr != null && ph5.z.C(bArr, (byte) iOptInt)) || ((iArr = appBrandSysConfigWCI0.N) != null && ph5.z.D(iArr, iOptInt))) {
            ((t0) t0.f344539d).p(new x(c0Var, iOptInt, i16, this));
            return;
        }
        m2.s("MicroMsg.JsApiPrivateGetBackgroundFetchData", "no matched type. prefetchType=" + iOptInt, null);
        str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
        str2 = str != null ? str : "";
        String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("errno", 101);
        } catch (Exception e17) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
        }
        c0Var.a(i16, u(str2, jSONObject3));
    }
}
