package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class y4 extends f {
    public static final int CTRL_INDEX = 627;
    public static final String NAME = "chooseShareGroup";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        String[] strArr;
        String[] strArr2;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        if (jSONObject == null) {
            c0Var.a(i16, o("fail:invalid data"));
            return;
        }
        Activity activityU = c0Var.I0().U();
        if (activityU == null) {
            c0Var.a(i16, o("fail:internal error invalid android context"));
            return;
        }
        try {
            String string = jSONObject.getString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            boolean zOptBoolean = jSONObject.has("public") ? jSONObject.optBoolean("public") : true;
            boolean zOptBoolean2 = jSONObject.has("private") ? jSONObject.optBoolean("private") : true;
            boolean zOptBoolean3 = jSONObject.has("visible") ? jSONObject.optBoolean("visible") : true;
            boolean zOptBoolean4 = jSONObject.has("invisible") ? jSONObject.optBoolean("invisible") : true;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("labelList");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                strArr = null;
            } else {
                strArr = new String[jSONArrayOptJSONArray.length()];
                for (int i17 = 0; i17 < jSONArrayOptJSONArray.length(); i17++) {
                    strArr[i17] = jSONArrayOptJSONArray.getString(i17);
                }
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("userList");
            if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0) {
                str = "fail:invalid data";
                strArr2 = null;
            } else {
                strArr2 = new String[jSONArrayOptJSONArray2.length()];
                str = "fail:invalid data";
                for (int i18 = 0; i18 < jSONArrayOptJSONArray2.length(); i18++) {
                    try {
                        strArr2[i18] = jSONArrayOptJSONArray2.getString(i18);
                    } catch (JSONException e16) {
                        e = e16;
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseShareGroup", "parse data failed by %s, appId:%s, callbackId:%d", e, c0Var.getAppId(), Integer.valueOf(i16));
                        c0Var.a(i16, o(str));
                        return;
                    }
                }
            }
            String strOptString = jSONObject.optString("group");
            Intent intent = new Intent();
            intent.putExtra("k_select_group", strOptString);
            intent.putExtra("k_title", string);
            intent.putExtra("k_show_public", zOptBoolean);
            intent.putExtra("k_show_private", zOptBoolean2);
            intent.putExtra("k_show_include", zOptBoolean3);
            intent.putExtra("k_show_exclude", zOptBoolean4);
            if (strArr != null) {
                intent.putExtra("Klabel_name_list", com.tencent.mm.sdk.platformtools.x8.c1(Arrays.asList(strArr), ","));
            }
            if (strArr2 != null) {
                intent.putExtra("Kother_user_name_list", com.tencent.mm.sdk.platformtools.x8.c1(Arrays.asList(strArr2), ","));
            }
            intent.setClassName(com.tencent.mm.sdk.platformtools.a3.f181961b, "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
            try {
                ue.h.a(activityU).j(intent, new x4(this, c0Var, i16));
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiChooseShareGroup", e17, "", new Object[0]);
                c0Var.a(i16, o("fail"));
            }
        } catch (JSONException e18) {
            e = e18;
            str = "fail:invalid data";
        }
    }
}
