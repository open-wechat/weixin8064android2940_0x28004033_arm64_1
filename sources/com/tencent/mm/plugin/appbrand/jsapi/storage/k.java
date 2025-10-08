package com.tencent.mm.plugin.appbrand.jsapi.storage;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.backgroundfetch.AppBrandBackgroundFetchDataParcel;
import com.tencent.mm.plugin.appbrand.backgroundfetch.s1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class k extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 522;
    public static final String NAME = "getBackgroundFetchData";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) lVar;
        if (yVar == null) {
            m2.s("MicroMsg.JsApiGetBackgroundFetchData", "fail:component is null", null);
            return;
        }
        if (jSONObject == null) {
            m2.s("MicroMsg.JsApiGetBackgroundFetchData", "fail:data is null", null);
            yVar.a(i16, o("fail:invalid data"));
            return;
        }
        String strOptString = jSONObject.optString("fetchType");
        boolean zOptBoolean = jSONObject.optBoolean("cleanCache", false);
        m2.j("MicroMsg.JsApiGetBackgroundFetchData", "data:%s", jSONObject);
        if (x8.K0(strOptString)) {
            m2.s("MicroMsg.JsApiGetBackgroundFetchData", "fail:fetchType is null", null);
            yVar.a(i16, o("fail:invalid data"));
            return;
        }
        String appId = yVar.getAppId();
        AppBrandRuntime runtime = yVar.getRuntime();
        AppBrandInitConfigLU appBrandInitConfigLU = runtime == null ? null : (AppBrandInitConfigLU) runtime.a0();
        String str = appBrandInitConfigLU == null ? null : appBrandInitConfigLU.f28810x;
        if (x8.K0(appId)) {
            m2.s("MicroMsg.JsApiGetBackgroundFetchData", "fail:appid is null", null);
            yVar.a(i16, o("fail:appID is empty"));
            return;
        }
        if (x8.K0(str)) {
            m2.s("MicroMsg.JsApiGetBackgroundFetchData", "fail:username is null", null);
            String str2 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 4);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            yVar.a(i16, u(str2, jSONObject2));
            return;
        }
        boolean zEquals = strOptString.equals("periodic");
        if (n0.c(s1.class) == null) {
            m2.s("MicroMsg.JsApiGetBackgroundFetchData", "worker fail:IAppBrandBackgroundFetchDataStorage is null", null);
            yVar.a(i16, o("fail:internal error"));
            return;
        }
        AppBrandBackgroundFetchDataParcel appBrandBackgroundFetchDataParcelU3 = ((s1) n0.c(s1.class)).U3(str, zEquals ? 1 : 0);
        if (appBrandBackgroundFetchDataParcelU3 == null) {
            m2.s("MicroMsg.JsApiGetBackgroundFetchData", "worker fail:record is null", null);
            yVar.a(i16, o("fail:record is null"));
            return;
        }
        if (appBrandBackgroundFetchDataParcelU3.f72364h == null) {
            m2.s("MicroMsg.JsApiGetBackgroundFetchData", "worker fail:fetched data is null", null);
            yVar.a(i16, o("fail:fetched data is null"));
            return;
        }
        HashMap map = new HashMap();
        map.put("fetchedData", appBrandBackgroundFetchDataParcelU3.f72364h);
        map.put(ConstantsKinda.INTENT_LITEAPP_PATH, appBrandBackgroundFetchDataParcelU3.f72362f);
        map.put("query", appBrandBackgroundFetchDataParcelU3.f72363g);
        map.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(appBrandBackgroundFetchDataParcelU3.f72365i));
        map.put("timeStamp", Long.valueOf(appBrandBackgroundFetchDataParcelU3.f72366m));
        m2.j("MicroMsg.JsApiGetBackgroundFetchData", "JsApiGetBackgroundFetchData, app(%s_%d), timeStamp:%d", appId, Integer.valueOf(zEquals ? 1 : 0), Long.valueOf(appBrandBackgroundFetchDataParcelU3.f72366m));
        yVar.a(i16, r("ok", map));
        if (zOptBoolean) {
            m2.j("MicroMsg.JsApiGetBackgroundFetchData", "delete data , appId:%s, userName:%s, type:%d, delRet:%b", appId, str, Integer.valueOf(zEquals ? 1 : 0), Boolean.valueOf(((s1) n0.c(s1.class)).S5(str, zEquals ? 1 : 0)));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public boolean z() {
        return true;
    }
}
