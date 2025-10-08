package com.tencent.mm.plugin.sns.ad.landingpage.helper.anim;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;

/* loaded from: classes4.dex */
public abstract class j0 {
    public static String a(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("getBaseCardIdKey", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageHalfEggCardUtils");
        String str3 = b(str) + "_" + str2;
        SnsMethodCalculate.markEndTimeMs("getBaseCardIdKey", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageHalfEggCardUtils");
        return str3;
    }

    public static String b(String str) {
        SnsMethodCalculate.markStartTimeMs("getBasePageIdKey", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageHalfEggCardUtils");
        try {
            if (a3.q()) {
                str = j1.b().j() + "_" + str;
            } else {
                str = AdLandingPagesProxy.getInstance().getUin() + "_" + str;
            }
        } catch (Throwable th6) {
            m2.e("AdLandingPageHalfEggCardUtils", "getBasePageIdKey exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("getBasePageIdKey", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageHalfEggCardUtils");
        return str;
    }

    public static String c(String str, String str2, String str3) {
        SnsMethodCalculate.markStartTimeMs("getHalfEggBulletCommentCacheKey", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageHalfEggCardUtils");
        String str4 = a(str, str2) + "_" + str3 + "_comment";
        SnsMethodCalculate.markEndTimeMs("getHalfEggBulletCommentCacheKey", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageHalfEggCardUtils");
        return str4;
    }

    public static String d(String str) {
        SnsMethodCalculate.markStartTimeMs("getHalfEggCardExposedId", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageHalfEggCardUtils");
        if (TextUtils.isEmpty(str)) {
            m2.e("AdLandingPageHalfEggCardUtils", "getHalfEggCardExposedId, pageId empty", null);
            SnsMethodCalculate.markEndTimeMs("getHalfEggCardExposedId", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageHalfEggCardUtils");
            return "";
        }
        if (g()) {
            m2.s("AdLandingPageHalfEggCardUtils", "getHalfEggCardExposedId debug switch open", null);
            j(str, "");
            SnsMethodCalculate.markEndTimeMs("getHalfEggCardExposedId", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageHalfEggCardUtils");
            return "";
        }
        r4 r4VarH = r4.H("finder_cny_ad");
        String strE = e(str);
        String string = r4VarH.getString(strE, "");
        m2.j("AdLandingPageHalfEggCardUtils", "getHalfEggCardExposedId, cacheKey=" + strE + ", cardId=" + string, null);
        SnsMethodCalculate.markEndTimeMs("getHalfEggCardExposedId", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageHalfEggCardUtils");
        return string;
    }

    public static String e(String str) {
        SnsMethodCalculate.markStartTimeMs("getHalfEggCardIdCacheKey", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageHalfEggCardUtils");
        String str2 = b(str) + "_lastCardId";
        SnsMethodCalculate.markEndTimeMs("getHalfEggCardIdCacheKey", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageHalfEggCardUtils");
        return str2;
    }

    public static String f(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("getHalfEggHbCoverUrlCacheKey", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageHalfEggCardUtils");
        String str3 = a(str, str2) + "_hbUrl";
        SnsMethodCalculate.markEndTimeMs("getHalfEggHbCoverUrlCacheKey", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageHalfEggCardUtils");
        return str3;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean g() {
        /*
            java.lang.String r0 = "isDebugHalfEggCardSwitchOpen"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageHalfEggCardUtils"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            boolean r2 = pw3.l0.V()
            if (r2 == 0) goto L1c
            v55.c1 r2 = v55.c1.f378898a
            com.tencent.mm.repairer.config.ad.RepairerConfigFinderHalfEggCard r3 = new com.tencent.mm.repairer.config.ad.RepairerConfigFinderHalfEggCard
            r3.<init>()
            int r2 = r2.g(r3)
            r3 = 1
            if (r2 != r3) goto L1c
            goto L1d
        L1c:
            r3 = 0
        L1d:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.j0.g():boolean");
    }

    public static void h(nx3.n0 n0Var, String str, int i16) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("reportGetHalfEggCardIdResult", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageHalfEggCardUtils");
        if (n0Var == null) {
            m2.e("AdLandingPageHalfEggCardUtils", "reportGetHalfEggCardIdResult, landingPageData==null", null);
            SnsMethodCalculate.markEndTimeMs("reportGetHalfEggCardIdResult", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageHalfEggCardUtils");
            return;
        }
        String strO = n0Var.o();
        int iL = n0Var.l();
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z16 = x8.f182599a;
            if (strO == null) {
                strO = "";
            }
            jSONObject.put("uxinfo", strO);
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, iL);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("result", i16);
            String strE = n0Var.e();
            if (strE == null) {
                strE = "";
            }
            jSONObject2.put("canvasId", strE);
            String strI = n0Var.i();
            if (strI == null) {
                strI = "";
            }
            jSONObject2.put("pageId", strI);
            if (str == null) {
                str = "";
            }
            jSONObject2.put("cardId", str);
            jSONObject.put("extInfo", jSONObject2);
            String string = jSONObject.toString();
            pw3.l0.a("finder_cny_get_cardId_result", string);
            m2.j("AdLandingPageHalfEggCardUtils", "reportGetHalfEggCardIdResult, content=" + string, null);
        } catch (Exception e16) {
            m2.e("AdLandingPageHalfEggCardUtils", "reportGetHalfEggCardIdResult exp:" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("reportGetHalfEggCardIdResult", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageHalfEggCardUtils");
    }

    public static void i(String str, String str2, String str3, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setHalfEggCardBulletCommentState", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageHalfEggCardUtils");
        if (TextUtils.isEmpty(str)) {
            m2.e("AdLandingPageHalfEggCardUtils", "setHalfEggCardBulletCommentState pageId empty", null);
            SnsMethodCalculate.markEndTimeMs("setHalfEggCardBulletCommentState", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageHalfEggCardUtils");
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            m2.e("AdLandingPageHalfEggCardUtils", "setHalfEggCardBulletCommentState, cardId empty", null);
            SnsMethodCalculate.markEndTimeMs("setHalfEggCardBulletCommentState", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageHalfEggCardUtils");
            return;
        }
        if (TextUtils.isEmpty(str3)) {
            m2.e("AdLandingPageHalfEggCardUtils", "setHalfEggCardBulletCommentState, comment empty", null);
            SnsMethodCalculate.markEndTimeMs("setHalfEggCardBulletCommentState", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageHalfEggCardUtils");
            return;
        }
        r4 r4VarH = r4.H("finder_cny_ad");
        String strC = c(str, str2, str3);
        if (z16) {
            r4VarH.getClass();
            r4VarH.putBoolean(strC, true).commit();
        } else {
            r4VarH.getClass();
            r4VarH.remove(strC);
        }
        m2.j("AdLandingPageHalfEggCardUtils", "setHalfEggCardBulletCommentState, cacheKey=" + strC + ", clicked=" + z16, null);
        SnsMethodCalculate.markEndTimeMs("setHalfEggCardBulletCommentState", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageHalfEggCardUtils");
    }

    public static void j(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("setHalfEggCardExposedId", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageHalfEggCardUtils");
        if (TextUtils.isEmpty(str)) {
            m2.e("AdLandingPageHalfEggCardUtils", "setHalfEggCardExposedId, pageId empty, pageId=" + str, null);
            SnsMethodCalculate.markEndTimeMs("setHalfEggCardExposedId", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageHalfEggCardUtils");
            return;
        }
        r4 r4VarH = r4.H("finder_cny_ad");
        String strE = e(str);
        r4VarH.getClass();
        r4VarH.putString(strE, str2 == null ? "" : str2).commit();
        m2.j("AdLandingPageHalfEggCardUtils", "setHalfEggCardExposedId, cacheKey=" + strE + ", cardId=" + str2, null);
        SnsMethodCalculate.markEndTimeMs("setHalfEggCardExposedId", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageHalfEggCardUtils");
    }
}
