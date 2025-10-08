package com.tencent.mm.plugin.appbrand.jsapi.storage;

import android.text.TextUtils;
import com.tencent.luggage.sdk.config.AppBrandSysConfigLU;
import com.tencent.mm.plugin.appbrand.appstorage.z1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import h21.o0;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class j0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 16;
    public static final String NAME = "setStorage";

    /* renamed from: g, reason: collision with root package name */
    public final i0 f78505g = new f0(this);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws Throwable {
        String str;
        String str2;
        String strOptString = jSONObject.optString("key");
        String strOptString2 = jSONObject.optString("data");
        String strOptString3 = jSONObject.optString("dataType");
        int iOptInt = jSONObject.optInt("storageId", 0);
        if (x8.K0(strOptString)) {
            str = TextUtils.isEmpty(null) ? "fail:invalid key" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 800003);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            lVar.a(i16, u(str2, jSONObject2));
            return;
        }
        if (z1.c(iOptInt)) {
            str = TextUtils.isEmpty(null) ? "fail:nonexistent storage space" : null;
            str2 = str != null ? str : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 800001);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            lVar.a(i16, u(str2, jSONObject3));
            return;
        }
        String strC = C(lVar);
        if (x8.K0(strC)) {
            lVar.a(i16, o("fail:appID is empty"));
            return;
        }
        o0 o0Var = (o0) lVar.b(o0.class);
        if (o0Var == null) {
            m2.e("MicroMsg.JsApiSetStorage", "invoke with appId[%s] callbackId[%d], NULL sysConfig", lVar.getAppId(), Integer.valueOf(i16));
            lVar.a(i16, o("fail:internal error"));
            return;
        }
        if (strOptString.length() + (strOptString2 != null ? strOptString2.length() : 0) > ((AppBrandSysConfigLU) o0Var).Y.f72785i) {
            lVar.a(i16, o("fail:entry size limit reached"));
            return;
        }
        int i17 = o0Var.f258278s;
        boolean zA = o0.a(i17);
        i0 i0Var = this.f78505g;
        if (zA) {
            E(lVar, i16, iOptInt, strOptString, strOptString2, strOptString3, strC, i0Var);
        } else if (i17 != 3) {
            D(lVar, i16, iOptInt, strOptString, strOptString2, strOptString3, strC, i0Var);
        } else {
            E(lVar, i16, iOptInt, strOptString, strOptString2, strOptString3, strC, i0Var);
            D(lVar, i16, iOptInt, strOptString, strOptString2, strOptString3, strC, null);
        }
    }

    public String C(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        return lVar.getAppId();
    }

    public final void D(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, int i17, String str, String str2, String str3, String str4, i0 i0Var) throws Throwable {
        o0 o0Var = (o0) lVar.b(o0.class);
        long jCurrentTimeMillis = System.currentTimeMillis();
        JsApiSetStorageTask jsApiSetStorageTask = new JsApiSetStorageTask();
        jsApiSetStorageTask.f78466f = str4;
        jsApiSetStorageTask.f78467g = i17;
        jsApiSetStorageTask.y(str, str2, str3);
        jsApiSetStorageTask.f78468h = new h0(this, i0Var, jsApiSetStorageTask, lVar, i16, str, str2, jCurrentTimeMillis, o0Var);
        jsApiSetStorageTask.d();
    }

    public final void E(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, int i17, String str, String str2, String str3, String str4, i0 i0Var) {
        lVar.u(new g0(this, lVar, str4, i17, str, str2, str3, i0Var, i16, System.currentTimeMillis()));
    }
}
