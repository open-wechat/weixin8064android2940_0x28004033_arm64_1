package com.tencent.mm.plugin.game.model;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.ui.LiteAppGameTabUI;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class q2 {
    public void a(Context context, JSONObject jSONObject) {
        if (context instanceof LiteAppGameTabUI) {
            if (jSONObject.has("isShowTab")) {
                int iOptInt = jSONObject.optInt("isShowTab", -1);
                com.tencent.mm.sdk.platformtools.m2.j("LiteGameHomeTabService", "isShowTab:%d", Integer.valueOf(iOptInt));
                if (iOptInt == 0) {
                    ((LiteAppGameTabUI) context).runOnUiThread(new j2(this, context));
                } else if (iOptInt == 1) {
                    ((LiteAppGameTabUI) context).runOnUiThread(new k2(this, context));
                }
            }
            if (jSONObject.has("isSwitchEnable")) {
                int iOptInt2 = jSONObject.optInt("isSwitchEnable", -1);
                com.tencent.mm.sdk.platformtools.m2.j("LiteGameHomeTabService", "isSwitchEnable:%d", Integer.valueOf(iOptInt2));
                ((LiteAppGameTabUI) context).runOnUiThread(new l2(this, iOptInt2, context));
            }
        }
    }

    public void b(Context context, JSONObject jSONObject) {
        String strOptString = jSONObject.optString("left");
        String strOptString2 = jSONObject.optString("right");
        if (x8.K0(strOptString) && x8.K0(strOptString2)) {
            return;
        }
        Bundle bundle = new Bundle();
        try {
            JSONObject jSONObject2 = new JSONObject(strOptString);
            String strE = z8.e(jSONObject2.optString("wxcolor", ""));
            if (x8.K0(strE)) {
                strE = jSONObject2.optString("color", "");
            }
            if (!x8.K0(strE)) {
                bundle.putString("set_navigation_bar_buttons_left_text_color", strE);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("LiteGameHomeTabService", e16, "setNavigationBarButtons opt left ", new Object[0]);
        }
        try {
            JSONObject jSONObject3 = new JSONObject(strOptString2);
            boolean zOptBoolean = jSONObject3.optBoolean("hidden", false);
            String strOptString3 = jSONObject3.optString(MimeTypes.BASE_TYPE_TEXT, "");
            String strK = z8.k(jSONObject3.optString("iconData", ""));
            if (strK == null) {
                strK = "";
            }
            String strE2 = z8.e(jSONObject3.optString("wxcolor", ""));
            if (x8.K0(strE2)) {
                strE2 = jSONObject3.optString("color", "");
            }
            boolean zOptBoolean2 = jSONObject3.optBoolean("needClickEvent", false);
            if (zOptBoolean) {
                bundle.putBoolean("set_navigation_bar_buttons_hide_right_button", true);
            } else {
                bundle.putString("set_navigation_bar_buttons_text", strOptString3);
                bundle.putString("set_navigation_bar_buttons_icon_data", strK);
                bundle.putString("set_navigation_bar_buttons_text_color", strE2);
                bundle.putBoolean("set_navigation_bar_buttons_need_click_event", zOptBoolean2);
            }
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.n("LiteGameHomeTabService", e17, "setNavigationBarButtons opt right ", new Object[0]);
        }
        if (bundle.size() >= 0 && (context instanceof LiteAppGameTabUI)) {
            ((LiteAppGameTabUI) context).runOnUiThread(new p2(this, context, bundle));
        }
    }

    public void c(Context context, JSONObject jSONObject) {
        String strOptString;
        float fOptDouble;
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("wxcolor");
            strOptString = jSONObjectOptJSONObject != null ? oj.C() ? jSONObjectOptJSONObject.optString("dark") : jSONObjectOptJSONObject.optString("light") : jSONObject.optString("color");
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("LiteGameHomeTabService", e16.getMessage(), null);
            strOptString = "";
        }
        String str = strOptString;
        try {
            fOptDouble = (float) jSONObject.optDouble("alpha", -1.0d);
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("LiteGameHomeTabService", e17.getMessage(), null);
            fOptDouble = -1.0f;
        }
        float f16 = fOptDouble;
        int iOptInt = jSONObject.optInt("iconDark", -1);
        if (context instanceof LiteAppGameTabUI) {
            ((LiteAppGameTabUI) context).runOnUiThread(new m2(this, context, str, f16, iOptInt));
        }
    }

    public void d(Context context, JSONObject jSONObject) {
        if (context instanceof LiteAppGameTabUI) {
            String strOptString = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            if (x8.K0(jSONObject.optString("color"))) {
                ((LiteAppGameTabUI) context).runOnUiThread(new o2(this, context, strOptString));
            } else {
                ((LiteAppGameTabUI) context).runOnUiThread(new n2(this, context, strOptString, com.tencent.mm.plugin.webview.ui.tools.z0.c(jSONObject.optString("color"), context.getResources().getColor(R.color.f35427bl))));
            }
        }
    }
}
