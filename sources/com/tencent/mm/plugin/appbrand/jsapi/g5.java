package com.tencent.mm.plugin.appbrand.jsapi;

import android.text.TextUtils;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class g5 extends f {
    private static final int CTRL_INDEX = 763;
    private static final String NAME = "downloadPageDataForFastLoad";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        JSONArray jSONArrayOptJSONArray = jSONObject != null ? jSONObject.optJSONArray("itemList") : null;
        if (jSONArrayOptJSONArray == null) {
            if (lVar != null) {
                lVar.a(i16, o(NAME + ":fail itemList invalid"));
                return;
            }
            return;
        }
        int length = jSONArrayOptJSONArray.length();
        boolean z16 = false;
        for (int i17 = 0; i17 < length; i17++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i17);
            if (jSONObjectOptJSONObject == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiDownloadPageDataForFastLoad", "downloadPageDataForFastLoad invalid item index: " + i17, null);
            } else {
                String strOptString = jSONObjectOptJSONObject.optString("url");
                int iOptInt = jSONObjectOptJSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, -1);
                int iOptInt2 = jSONObjectOptJSONObject.optInt("item_show_type", -1);
                String strOptString2 = jSONObjectOptJSONObject.optString("brand_user_name");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiDownloadPageDataForFastLoad", "downloadPageDataForFastLoad itemShowType: " + iOptInt2 + ", openScene: " + iOptInt + ", url: %s", strOptString);
                ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).getClass();
                if (com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1.e(iOptInt)) {
                    kotlin.jvm.internal.o.d(strOptString);
                    if (strOptString.length() > 0) {
                        ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).c(strOptString, iOptInt2, iOptInt, strOptString2, new Object[0]);
                        z16 = true;
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiDownloadPageDataForFastLoad", "downloadPageDataForFastLoad can not preload openScene: %d", Integer.valueOf(iOptInt));
                }
            }
        }
        if (!z16) {
            if (lVar != null) {
                lVar.a(i16, o(NAME + ":fail not valid url"));
                return;
            }
            return;
        }
        if (lVar != null) {
            String str = TextUtils.isEmpty(null) ? "ok" : null;
            if (str == null) {
                str = "";
            }
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 0);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            lVar.a(i16, u(str, jSONObject2));
        }
    }
}
