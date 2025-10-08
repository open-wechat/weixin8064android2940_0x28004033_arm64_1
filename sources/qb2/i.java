package qb2;

import android.graphics.Color;
import android.text.TextUtils;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONObject;
import wq4.wf1;

/* loaded from: classes9.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public static final i f334463a = new i();

    public final int a(String str, int i16) {
        if (TextUtils.isEmpty(str)) {
            return i16;
        }
        try {
            return Color.parseColor(str);
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderBannerUtil", "parse color fail " + str, null);
            return i16;
        }
    }

    public final wf1 b(String str) {
        String str2;
        JSONArray jSONArray;
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        String strOptString2;
        if (TextUtils.isEmpty(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderBannerUtil", "parseBannerExtInfo bannerExtInfo is empty", null);
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.toString();
            String strOptString3 = jSONObject.optString(gl.d4.COL_ID);
            int iOptInt = jSONObject.optInt("need_preload", 0);
            int iOptInt2 = jSONObject.optInt("background_source", 0);
            String strOptString4 = jSONObject.optString("background_color", "");
            String strOptString5 = jSONObject.optString("background_gradient_color", "");
            int iOptInt3 = jSONObject.optInt(ConstantsAPI.WXWebPage.KEY_ACTIVITY_ID, 0);
            String strOptString6 = jSONObject.optString("dynamic_wording");
            String strOptString7 = jSONObject.optString("wording_color");
            String strOptString8 = jSONObject.optString("button_color");
            int iOptInt4 = jSONObject.optInt("preload_interval");
            int iOptInt5 = jSONObject.optInt("report_new_cgi");
            int iOptInt6 = jSONObject.optInt("report_switch");
            str2 = "Finder.FinderBannerUtil";
            try {
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("sub_title_list");
                JSONArray jSONArrayPut = jSONObjectOptJSONObject2 != null ? new JSONArray().put(jSONObjectOptJSONObject2) : jSONObject.optJSONArray("sub_title_list");
                int iOptInt7 = jSONObject.optInt("need_cache", 0);
                int iOptInt8 = jSONObject.optInt("preload_delay_ms", 2000);
                String strOptString9 = jSONObject.optString("sub_icon_url", "");
                int iOptInt9 = jSONObject.optInt("display_interval_ms", 5000);
                boolean zOptBoolean = jSONObject.optBoolean("is_show_sub_icon_pag", false);
                int iOptInt10 = jSONObject.optInt(ProviderConstants.API_COLNAME_FEATURE_VERSION, 0);
                boolean zOptBoolean2 = jSONObject.optBoolean("need_reload_preload_cache", false);
                wf1 wf1Var = new wf1();
                wf1Var.set(0, strOptString3);
                wf1Var.set(1, Integer.valueOf(iOptInt));
                wf1Var.set(2, Integer.valueOf(iOptInt2));
                wf1Var.set(3, strOptString4);
                wf1Var.set(4, Integer.valueOf(iOptInt3));
                wf1Var.set(5, strOptString6);
                wf1Var.set(6, strOptString7);
                wf1Var.set(7, strOptString8);
                wf1Var.set(9, strOptString5);
                wf1Var.set(10, Integer.valueOf(iOptInt4));
                wf1Var.set(11, Integer.valueOf(iOptInt5));
                wf1Var.set(12, Integer.valueOf(iOptInt6));
                wf1Var.set(15, Integer.valueOf(iOptInt7));
                wf1Var.set(16, Integer.valueOf(iOptInt8));
                wf1Var.set(14, strOptString9);
                if (iOptInt9 == 0) {
                    iOptInt9 = 5000;
                }
                wf1Var.set(17, Integer.valueOf(iOptInt9));
                wf1Var.set(19, Integer.valueOf(iOptInt10));
                wf1Var.set(20, Boolean.valueOf(zOptBoolean2));
                wf1Var.set(21, jSONObject.optString("jump_navlive_buffer_encode", ""));
                int length = jSONArrayPut != null ? jSONArrayPut.length() : 0;
                LinkedList linkedList = new LinkedList();
                int i16 = 0;
                while (i16 < length) {
                    wq4.vc vcVar = new wq4.vc();
                    if (jSONArrayPut != null) {
                        jSONArray = jSONArrayPut;
                        jSONObjectOptJSONObject = jSONArray.optJSONObject(i16);
                    } else {
                        jSONArray = jSONArrayPut;
                        jSONObjectOptJSONObject = null;
                    }
                    if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("icon_url")) == null) {
                        strOptString = "";
                    }
                    vcVar.set(0, strOptString);
                    if (jSONObjectOptJSONObject == null || (strOptString2 = jSONObjectOptJSONObject.optString("wording")) == null) {
                        strOptString2 = "";
                    }
                    vcVar.set(1, strOptString2);
                    linkedList.add(vcVar);
                    i16++;
                    jSONArrayPut = jSONArray;
                }
                wf1Var.set(13, linkedList);
                wf1Var.set(18, Boolean.valueOf(zOptBoolean));
                return wf1Var;
            } catch (Exception e16) {
                e = e16;
                com.tencent.mm.sdk.platformtools.m2.n(str2, e, "parseBannerExtInfo fail", new Object[0]);
                return null;
            }
        } catch (Exception e17) {
            e = e17;
            str2 = "Finder.FinderBannerUtil";
        }
    }
}
