package com.tencent.mm.plugin.websearch;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.eclipsesource.mmv8.Platform;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.repairer.config.search.RepairerConfigWebSearchDisableInstantPreload;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Map;
import mh4.d2;
import mh4.l2;
import org.json.JSONObject;
import sb0.e3;
import xb0.p3;
import yb0.n3;

@cv4.b
/* loaded from: classes9.dex */
public class d1 extends bv4.w implements mh4.w0 {
    public static String aa(d1 d1Var, int i16, String str) {
        d1Var.getClass();
        HashMap map = new HashMap();
        map.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, String.valueOf(i16));
        map.put("type", String.valueOf(64));
        map.put("lang", k2.f(a3.f181960a));
        map.put("platform", Platform.ANDROID);
        map.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, String.valueOf(o1.a(3)));
        map.put("isHomePage", "0");
        if (oj.C()) {
            map.put("isDarkMode", "1");
        }
        if (!TextUtils.isEmpty("")) {
            map.put("extParams", "");
        }
        map.put("isSug", "1");
        map.put("sessionId", str);
        StringBuffer stringBuffer = new StringBuffer("file://");
        stringBuffer.append(o1.f(3).l());
        stringBuffer.append("/app.html?");
        for (Map.Entry entry : map.entrySet()) {
            stringBuffer.append("&");
            stringBuffer.append((String) entry.getKey());
            stringBuffer.append("=");
            stringBuffer.append((String) entry.getValue());
        }
        if (!map.containsKey("sessionId")) {
            stringBuffer.append("&sessionId=");
            tb0.u0 u0Var = (tb0.u0) bv4.n0.c(tb0.u0.class);
            int iD1 = x8.D1((String) map.get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE), 0);
            ((e3) u0Var).getClass();
            stringBuffer.append(l2.f(iD1));
        }
        return stringBuffer.toString();
    }

    public static void da(d1 d1Var, int i16) {
        d1Var.getClass();
        if (qy1.d.g().c(new RepairerConfigWebSearchDisableInstantPreload()) == 1 && i16 == 3) {
            return;
        }
        l2.p(1000L, false, true, 0);
    }

    public void Ba(d2 d2Var) {
        ((r1) ((mh4.b1) bv4.n0.c(mh4.b1.class))).fa(d2Var.f305075a, new a1(this, d2Var));
    }

    public void Ca(Context context, JSONObject jSONObject) {
        boolean z16;
        String str;
        String strOptString;
        boolean z17;
        boolean z18;
        String strB;
        Intent intent;
        if (context == null || jSONObject == null) {
            m2.e("MicroMsg.WebSearch.StartWebSearchService", "startWebSearchByJsApi context or json null", null);
            return;
        }
        int iOptInt = jSONObject.optInt("actionType");
        String strOptString2 = jSONObject.optString("query");
        int iOptInt2 = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
        int iOptInt3 = jSONObject.optInt("type");
        String strOptString3 = jSONObject.optString("extReqParams");
        String strOptString4 = jSONObject.optString("sessionId");
        String strOptString5 = jSONObject.optString("subSessionId");
        String strOptString6 = jSONObject.optString("extParams");
        int iOptInt4 = jSONObject.optInt("isHomePage", 0);
        boolean zOptBoolean = jSONObject.optBoolean("needPreGet", false);
        yh4.g gVar = zOptBoolean ? new yh4.g(jSONObject) : null;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("customNavBarParams");
        yh4.g gVar2 = gVar;
        if (jSONObjectOptJSONObject != null) {
            str = "sessionId";
            z16 = zOptBoolean;
            boolean zOptBoolean2 = jSONObjectOptJSONObject.optBoolean("hideSearchBar", false);
            boolean zOptBoolean3 = jSONObjectOptJSONObject.optBoolean("hideNavBar", false);
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("nativeConfig");
            z17 = zOptBoolean3;
            z18 = zOptBoolean2;
            strOptString = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE) : "";
        } else {
            z16 = zOptBoolean;
            str = "sessionId";
            strOptString = "";
            z17 = false;
            z18 = false;
        }
        if (iOptInt == 6) {
            ((wa0.h0) ((xa0.g0) bv4.n0.c(xa0.g0.class))).ga(jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 53), jSONObject.optInt("subScene", 5), context);
        } else {
            if (iOptInt != 9) {
                boolean z19 = z18;
                boolean z26 = z17;
                String str2 = strOptString;
                m2.j("MicroMsg.WebSearch.StartWebSearchService", "startWebSearchJsApi start data=" + jSONObject, null);
                int iOptInt5 = jSONObject.optInt("ftsNeedHideKeyBoard", 0);
                String strOptString7 = jSONObject.optString("searchPlaceHolder");
                m2.j("MicroMsg.WebSearch.StartWebSearchService", " startWebSearch queryStr: " + strOptString2 + ", scene: " + iOptInt2 + ", type = " + iOptInt3 + ", ftsNeedKeyboard = " + iOptInt5, null);
                d2 d2Var = new d2();
                try {
                    d2Var.f305098x = URLDecoder.decode(strOptString6, rv.f32703b);
                } catch (Exception e16) {
                    m2.e("MicroMsg.WebSearch.StartWebSearchService", "startWebSearch extParams decode error", e16);
                }
                d2Var.f305075a = context;
                d2Var.f305076b = iOptInt2;
                d2Var.f305078d = strOptString2;
                d2Var.f305077c = iOptInt3;
                d2Var.f305079e = strOptString4;
                d2Var.f305080f = iOptInt4 == 1;
                d2Var.f305082h = true;
                d2Var.f305083i = z19;
                d2Var.f305084j = z26;
                d2Var.f305091q = str2;
                if (iOptInt5 == 1 || iOptInt5 == 2) {
                    d2Var.A = iOptInt5 == 1;
                }
                d2Var.f305095u = false;
                d2Var.f305089o = is4.a.d(context, R.color.aaw);
                d2Var.f305090p = false;
                d2Var.f305100z = strOptString7;
                d2Var.f305097w = z16;
                if (gVar2 != null) {
                    d2Var.f305093s = gVar2.f436970b;
                    d2Var.f305099y = gVar2.f436969a;
                } else {
                    d2Var.f305099y = strOptString3;
                }
                Ba(d2Var);
                return;
            }
            m2.j("MicroMsg.WebSearch.StartWebSearchService", "OPEN_HALF_SCREEN params:" + jSONObject, null);
            double dOptDouble = jSONObject.optDouble("webviewHeightRatio", 0.7d);
            boolean zOptBoolean4 = jSONObject.optBoolean("allowGestureClose");
            boolean zOptBoolean5 = jSONObject.optBoolean("halfScreenAdjustable");
            Intent intentA = l2.a();
            intentA.putExtra("key_load_js_without_delay", true);
            if (strOptString4.isEmpty()) {
                strOptString4 = l2.f(iOptInt2);
            }
            try {
                strB = eo.r0.b(strOptString2, ProtocolPackage.ServerEncoding);
            } catch (Throwable unused) {
                m2.e("MicroMsg.WebSearch.StartWebSearchService", "OPEN_HALF_SCREEN query encode error", null);
                strB = strOptString2;
            }
            String str3 = strOptString4;
            String str4 = strOptString;
            boolean z27 = z17;
            boolean z28 = z18;
            String str5 = str;
            Map mapD = l2.d(iOptInt2, iOptInt4 == 1, iOptInt3, strOptString6, "", str3, strB, "", strOptString5, "", "");
            HashMap map = (HashMap) mapD;
            map.put("isHalfScreen", "1");
            if (gVar2 != null) {
                intent = intentA;
                map.put("pRequestId", ((d0) ((t0) ((mh4.t0) bv4.n0.c(mh4.t0.class))).Ca()).f(mh4.p0.COMMON_SEARCH, iOptInt2, iOptInt3, str3, strOptString5, strOptString2, gVar2.f436970b, gVar2.f436969a));
            } else {
                intent = intentA;
            }
            intent.putExtra("ftsQuery", strOptString2);
            intent.putExtra(str5, str3);
            intent.putExtra("rawUrl", l2.e(mapD, 0));
            intent.putExtra("ftsbizscene", iOptInt2);
            intent.putExtra("key_search_icon_and_hint_fix_default", true);
            intent.putExtra("ftsInitToSearch", true);
            intent.putExtra("hideSearchCancel", z27);
            intent.putExtra("hideSearchInput", z27 || z28);
            intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, str4);
            intent.putExtra("customize_status_bar_color", is4.a.d(context, R.color.aaw));
            if (z27) {
                intent.putExtra("key_back_btn_type", 2);
                intent.putExtra("hideSearchTitle", true);
            }
            ((p3) ((yb0.a3) bv4.n0.c(yb0.a3.class))).da(new n3(context, intent, false, dOptDouble, (zOptBoolean4 && !z27) || zOptBoolean5, null, null, jSONObject.optBoolean("hideHalfScreenMask")));
        }
    }

    public void fa(Context context, d2 d2Var) {
        ((r1) ((mh4.b1) bv4.n0.c(mh4.b1.class))).fa(context, new b1(this, d2Var, context));
    }

    public void ga(Context context, int i16, String str, String str2, boolean z16, Map map, int i17, boolean z17, String str3) {
        ya(context, i16, str, str2, z16, map, false, Integer.MAX_VALUE, "", i17, z17, false, 0, false, str3);
    }

    public void ma(Context context, int i16, String str, String str2, boolean z16, Map map, String str3, int i17, boolean z17) {
        ya(context, i16, str, str2, z16, map, false, i17, str3, 0, z17, false, 0, false, "");
    }

    public void sa(Context context, int i16, String str, String str2, boolean z16, Map map, boolean z17, int i17, String str3, int i18) {
        ya(context, i16, str, str2, z16, map, z17, i17, str3, i18, false, false, 0, false, "");
    }

    public void ya(Context context, int i16, String str, String str2, boolean z16, Map map, boolean z17, int i17, String str3, int i18, boolean z18, boolean z19, int i19, boolean z26, String str4) {
        ((r1) ((mh4.b1) bv4.n0.c(mh4.b1.class))).fa(context, new c1(this, context, map, str, i16, z16, str4, str2, i18, str3, z18, z19, i19, z26, z17, i17));
    }
}
