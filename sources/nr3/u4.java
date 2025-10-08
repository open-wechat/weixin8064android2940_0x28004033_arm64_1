package nr3;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dz0.w6;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Map;
import org.json.JSONObject;
import pp2.r8;

/* loaded from: classes4.dex */
public abstract class u4 {
    public static boolean a(Context context, ADXml aDXml, ADInfo aDInfo, long j16, int i16) {
        SnsMethodCalculate.markStartTimeMs("checkJumpFinderFeedsDetailUI", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
        try {
            if (h(aDXml, aDInfo)) {
                com.tencent.mm.plugin.sns.storage.g gVar = aDXml.adFinderInfo;
                boolean zE = e(context, aDInfo.uxInfo, gVar.f156259b, gVar.f156258a, gVar.f156260c, j16, aDInfo.preloadFinderFeed, i16);
                SnsMethodCalculate.markEndTimeMs("checkJumpFinderFeedsDetailUI", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
                return zE;
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderAdJumpHelper", "checkJumpFinderFeedsDetailUI exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("checkJumpFinderFeedsDetailUI", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
        return false;
    }

    public static boolean b(Context context, ADXml aDXml, ADInfo aDInfo, long j16, int i16) {
        SnsMethodCalculate.markStartTimeMs("checkJumpFinderProfileUI", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
        try {
            if (h(aDXml, aDInfo)) {
                boolean zG = g(context, aDXml.adFinderInfo.f156259b, aDInfo.uxInfo, pw3.x0.t0(j16), i16);
                SnsMethodCalculate.markEndTimeMs("checkJumpFinderProfileUI", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
                return zG;
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderAdJumpHelper", "checkJumpFinderProfileUI exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("checkJumpFinderProfileUI", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
        return false;
    }

    public static int c(int i16) {
        SnsMethodCalculate.markStartTimeMs("convertActionBtnScene", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
        if (i16 == 1) {
            SnsMethodCalculate.markEndTimeMs("convertActionBtnScene", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
            return 4;
        }
        if (i16 == 2) {
            SnsMethodCalculate.markEndTimeMs("convertActionBtnScene", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
            return 6;
        }
        if (i16 == 3) {
            SnsMethodCalculate.markEndTimeMs("convertActionBtnScene", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
            return 3;
        }
        if (i16 == 4) {
            SnsMethodCalculate.markEndTimeMs("convertActionBtnScene", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
            return 4;
        }
        if (i16 != 10) {
            SnsMethodCalculate.markEndTimeMs("convertActionBtnScene", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
            return 0;
        }
        SnsMethodCalculate.markEndTimeMs("convertActionBtnScene", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
        return 2;
    }

    public static boolean d(Context context, String str, String str2, String str3, String str4, long j16, Long l16, int i16) {
        SnsMethodCalculate.markStartTimeMs("doJumpFinderFeedsDetailUI", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
        try {
            String strL = l(str, pw3.x0.t0(j16), i16);
            SnsMethodCalculate.markStartTimeMs("doJumpFinderFeedsDetailUI", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
            Intent intent = new Intent();
            if (l16 != null) {
                intent.putExtra("feed_object_id", l16);
            }
            f(intent, context, str2, str3, str4, strL, -1);
            SnsMethodCalculate.markEndTimeMs("doJumpFinderFeedsDetailUI", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
            SnsMethodCalculate.markEndTimeMs("doJumpFinderFeedsDetailUI", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
            return true;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderAdJumpHelper", "doJumpFinderFeedsDetailUI exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("doJumpFinderFeedsDetailUI", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
            return false;
        }
    }

    public static boolean e(Context context, String str, String str2, String str3, String str4, long j16, boolean z16, int i16) {
        Long l16;
        SnsMethodCalculate.markStartTimeMs("doJumpFinderFeedsDetailUI", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
        if (z16) {
            try {
                Map map = c5.f313583b;
                Long lValueOf = (Long) map.get(str4);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("ad_finder_feeds_preload_id_app_related", 0).getLong(str4, 0L));
                    map.put(str4, lValueOf);
                    com.tencent.mm.sdk.platformtools.m2.j("FinderAdJumpHelper", "doJumpFinderFeedsDetailUI, no memory objectId, should read sp and put objectId to map, and objectId is " + lValueOf, null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderAdJumpHelper", "doJumpFinderFeedsDetailUI, objectId is " + lValueOf, null);
                }
                SnsMethodCalculate.markStartTimeMs("getFinderPreloadVideoService", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
                r8 r8Var = c5.f313584c;
                SnsMethodCalculate.markEndTimeMs("getFinderPreloadVideoService", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
                if (r8Var != null) {
                    long jLongValue = lValueOf.longValue();
                    com.tencent.mm.plugin.finder.service.c2 c2Var = (com.tencent.mm.plugin.finder.service.c2) r8Var;
                    com.tencent.mm.sdk.platformtools.m2.j("FinderFeedDetailService", "[cancelFeed]... ".concat(ah0.v.t(jLongValue)), null);
                    String str5 = (String) c2Var.f118574c.get(Long.valueOf(jLongValue));
                    if (str5 != null) {
                        com.tencent.mm.plugin.finder.service.z1 z1Var = (com.tencent.mm.plugin.finder.service.z1) ((oh5.n) c2Var.f118572a).getValue();
                        z1Var.getClass();
                        z1Var.a(str5, true, "cancel");
                        z1Var.e();
                    }
                }
                l16 = lValueOf;
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("FinderAdJumpHelper", "doJumpFinderFeedsDetailUI exp=" + th6.toString(), null);
                SnsMethodCalculate.markEndTimeMs("doJumpFinderFeedsDetailUI", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
                return false;
            }
        } else {
            l16 = null;
        }
        boolean zD = d(context, str, str2, str3, str4, j16, l16, i16);
        SnsMethodCalculate.markEndTimeMs("doJumpFinderFeedsDetailUI", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
        return zD;
    }

    public static boolean f(Intent intent, Context context, String str, String str2, String str3, String str4, int i16) {
        Intent intent2;
        SnsMethodCalculate.markStartTimeMs("doJumpFinderFeedsDetailUI", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
        if (intent == null) {
            try {
                intent2 = new Intent();
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("FinderAdJumpHelper", "doJumpFinderFeedsDetailUI exp=" + th6.toString(), null);
                SnsMethodCalculate.markEndTimeMs("doJumpFinderFeedsDetailUI", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
                return false;
            }
        } else {
            intent2 = intent;
        }
        intent2.putExtra("report_scene", 3);
        intent2.putExtra("from_user", str);
        intent2.putExtra("feed_encrypted_object_id", str3);
        intent2.putExtra("feed_object_nonceId", str2);
        intent2.putExtra("key_from_user_name", str);
        intent2.putExtra("tab_type", 5);
        intent2.putExtra("key_detail_comment_scene", 42);
        intent2.putExtra("is_from_ad", true);
        intent2.putExtra("key_extra_info", str4);
        intent2.putExtra("key_from_comment_scene", 37);
        intent2.putExtra("key_enter_content_by_red_dot", i16 == 16);
        if (!intent2.hasExtra("key_context_id")) {
            ((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(4, 4, 42, intent2);
        }
        b32.a1 a1Var = b32.a1.f11528a;
        if (i16 >= 0) {
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            a1Var.v(context, intent2, i16, false);
        } else {
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            a1Var.w(context, intent2, false);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderAdJumpHelper", "doJumpFinderFeedsDetailUI, adInfoExtra=" + str4 + ", objectNonceId=" + str2 + ", finderUsername=" + str + ", exportId=" + str3, null);
        SnsMethodCalculate.markEndTimeMs("doJumpFinderFeedsDetailUI", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
        return true;
    }

    public static boolean g(Context context, String str, String str2, String str3, int i16) {
        SnsMethodCalculate.markStartTimeMs("doJumpToFinderProfileUI", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
        try {
            String strL = l(str2, str3, i16);
            com.tencent.mm.sdk.platformtools.m2.j("FinderAdJumpHelper", "doJumpToFinderProfileUI, finderUsername=" + str + ", adInfoExtra=" + strL + ", scene=" + i16, null);
            Intent intent = new Intent();
            intent.putExtra("report_scene", 3);
            intent.putExtra("key_enter_profile_type", 1);
            intent.putExtra("finder_username", str);
            intent.putExtra("key_from_comment_scene", 37);
            intent.putExtra("is_from_ad", true);
            intent.putExtra("key_extra_info", strL);
            ((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(4, 4, 32, intent);
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            b32.a1.f11528a.t(context, intent);
            SnsMethodCalculate.markEndTimeMs("doJumpToFinderProfileUI", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
            return true;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderAdJumpHelper", "doJumpToFinderProfileUI exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("doJumpToFinderProfileUI", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
            return false;
        }
    }

    public static boolean h(ADXml aDXml, ADInfo aDInfo) {
        SnsMethodCalculate.markStartTimeMs("isFinderAd", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
        boolean z16 = (aDXml == null || aDXml.adFinderInfo == null || aDInfo == null || aDInfo.adActionType != 9) ? false : true;
        SnsMethodCalculate.markEndTimeMs("isFinderAd", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
        return z16;
    }

    public static boolean i(AdClickActionInfo adClickActionInfo) {
        SnsMethodCalculate.markStartTimeMs("isFinderAdFeeds", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
        boolean z16 = (adClickActionInfo == null || adClickActionInfo.f152821b != 12 || x8.N0(adClickActionInfo.f152834h0, adClickActionInfo.finderUsername)) ? false : true;
        SnsMethodCalculate.markEndTimeMs("isFinderAdFeeds", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
        return z16;
    }

    public static boolean j(AdClickActionInfo adClickActionInfo) {
        int i16;
        SnsMethodCalculate.markStartTimeMs("isFinderAdLiveRoom", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
        boolean z16 = adClickActionInfo != null && ((i16 = adClickActionInfo.f152821b) == 10 || i16 == 24);
        SnsMethodCalculate.markEndTimeMs("isFinderAdLiveRoom", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
        return z16;
    }

    public static boolean k(ADXml aDXml) {
        AdClickActionInfo adClickActionInfo;
        SnsMethodCalculate.markStartTimeMs("isTagJumpToFinder", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
        boolean z16 = (aDXml == null || (adClickActionInfo = aDXml.adActionLinkClickInfo) == null || adClickActionInfo.f152821b != 14 || si.f.f(adClickActionInfo.finderUsername)) ? false : true;
        SnsMethodCalculate.markEndTimeMs("isTagJumpToFinder", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
        return z16;
    }

    public static String l(String str, String str2, int i16) {
        SnsMethodCalculate.markStartTimeMs("makeAdInfoExtra", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
        try {
            String strM = m(str);
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            boolean z16 = x8.f182599a;
            if (strM == null) {
                strM = "";
            }
            jSONObject2.put("uxinfo", strM);
            jSONObject2.put("snsid", str2);
            jSONObject2.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i16);
            jSONObject.put("sns_ad", jSONObject2);
            String string = jSONObject.toString();
            SnsMethodCalculate.markEndTimeMs("makeAdInfoExtra", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
            return string;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderAdJumpHelper", "makeAdInfoExtra, exp=" + e16.toString(), null);
            SnsMethodCalculate.markEndTimeMs("makeAdInfoExtra", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
            return "";
        }
    }

    public static String m(String str) throws UnsupportedEncodingException {
        SnsMethodCalculate.markStartTimeMs("urlEncode", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
        if (!TextUtils.isEmpty(str)) {
            try {
                str = URLEncoder.encode(str, rv.f32703b);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("FinderAdJumpHelper", "urlEncode exp=" + e16.toString(), null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("urlEncode", "com.tencent.mm.plugin.sns.ad.helper.FinderAdJumpHelper");
        return str;
    }
}
