package nr3;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.ka;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.net.URI;
import wq4.q84;

/* loaded from: classes4.dex */
public abstract class e0 {
    public static void a(nx3.z zVar, boolean z16) {
        boolean z17;
        SnsMethodCalculate.markStartTimeMs("checkAdLandingPageSightVideoForH265", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
        if (zVar == null) {
            SnsMethodCalculate.markEndTimeMs("checkAdLandingPageSightVideoForH265", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("isExptLandingPageSightVideoEnableH265", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
        try {
            z17 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_ad_landing_sight_video_h265, 0) > 0;
            SnsMethodCalculate.markEndTimeMs("isExptLandingPageSightVideoEnableH265", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdH265Helper", "isExptLandingPageSightVideoEnableH265, exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("isExptLandingPageSightVideoEnableH265", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
            z17 = false;
        }
        zVar.F = j(zVar.F, z17 && !zVar.S);
        com.tencent.mm.sdk.platformtools.m2.j("AdH265Helper", "checkAdLandingPageSightForH265, expt=" + z17 + ", forbidCdn=" + zVar.S + ", isPreload=" + z16 + ", ret url=" + zVar.F, null);
        SnsMethodCalculate.markEndTimeMs("checkAdLandingPageSightVideoForH265", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
    }

    public static void b(SnsInfo snsInfo, q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("checkAdSupportH265", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
        if (snsInfo != null && snsInfo.isAd()) {
            c(mt3.q.a(snsInfo), q84Var, pw3.x0.t0(snsInfo.field_snsId));
        }
        SnsMethodCalculate.markEndTimeMs("checkAdSupportH265", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
    }

    public static void c(mt3.q qVar, q84 q84Var, String str) {
        ADXml aDXml;
        String str2;
        SnsMethodCalculate.markStartTimeMs("checkAdSupportH265", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (qVar == null || (aDXml = qVar.f306790b) == null || q84Var == null || !q84Var.N) {
            StringBuilder sb6 = new StringBuilder("checkAdSupportH265, adDataModel==null?");
            sb6.append(qVar == null);
            sb6.append(", media==null?");
            sb6.append(q84Var == null);
            sb6.append(", isAd=");
            sb6.append(q84Var != null ? q84Var.N : false);
            com.tencent.mm.sdk.platformtools.m2.s("AdH265Helper", sb6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("checkAdSupportH265", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
            return;
        }
        boolean zB = bv3.p.b(150519, qVar.f306789a);
        if (aDXml.isFullCardAd()) {
            SnsMethodCalculate.markStartTimeMs("isExptFullCardAdEnableH265", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
            SnsMethodCalculate.markEndTimeMs("isExptFullCardAdEnableH265", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
            str2 = "fullcardAd enable h265";
        } else if (aDXml.isDynamicAD()) {
            str2 = "dynamicAd enable h265";
        } else if (aDXml.isCardAd()) {
            SnsMethodCalculate.markStartTimeMs("isExptCardAdEnableH265", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
            SnsMethodCalculate.markEndTimeMs("isExptCardAdEnableH265", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
            str2 = "cardAd enable h265";
        } else {
            SnsMethodCalculate.markStartTimeMs("isExptNormAdEnableH265", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
            SnsMethodCalculate.markEndTimeMs("isExptNormAdEnableH265", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
            str2 = "normalAd enable h265";
        }
        i(q84Var, true, zB);
        com.tencent.mm.sdk.platformtools.m2.j("AdH265Helper", "checkAdSupportH265, " + str2 + ", snsId=" + str + ", timeCost=" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        SnsMethodCalculate.markEndTimeMs("checkAdSupportH265", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
    }

    public static String d(String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("deleteUrlH265Flag", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
        try {
            if (TextUtils.isEmpty(str)) {
                SnsMethodCalculate.markEndTimeMs("deleteUrlH265Flag", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
                return str;
            }
            if (!str.contains("svpuseh265flag")) {
                SnsMethodCalculate.markEndTimeMs("deleteUrlH265Flag", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
                return str;
            }
            if (!z16 && !pw3.l0.o()) {
                URI uri = new URI(str);
                String query = uri.getQuery();
                if (!TextUtils.isEmpty(query)) {
                    if (query.contains("svpuseh265flag=0")) {
                        query = query.replace("&svpuseh265flag=0", "").replace("svpuseh265flag=0", "");
                    }
                    if (query.contains("svpuseh265flag=1")) {
                        query = query.replace("&svpuseh265flag=1", "").replace("svpuseh265flag=1", "");
                    }
                    if (query.startsWith("&")) {
                        query = query.replaceFirst("&", "");
                    }
                }
                if (TextUtils.isEmpty(query)) {
                    query = null;
                }
                String string = new URI(uri.getScheme(), uri.getAuthority(), uri.getPath(), query, uri.getFragment()).toString();
                SnsMethodCalculate.markEndTimeMs("deleteUrlH265Flag", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
                return string;
            }
            bv3.x0 x0Var = bv3.x0.f18359a;
            String strA = x0Var.a(x0Var.a(str, "svpuseh265flag=1"), "svpuseh265flag=0");
            SnsMethodCalculate.markEndTimeMs("deleteUrlH265Flag", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
            return strA;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("AdH265Helper", e16, "", new Object[0]);
            pw3.p.a("AdH265Helper", "deleteUrlH265Flag error", 7);
            SnsMethodCalculate.markEndTimeMs("deleteUrlH265Flag", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
            return str;
        }
    }

    public static boolean e() {
        SnsMethodCalculate.markStartTimeMs("isDebug", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
        SnsMethodCalculate.markEndTimeMs("isDebug", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
        return false;
    }

    public static void f(int i16, boolean z16, boolean z17) {
        SnsMethodCalculate.markStartTimeMs("reportAdVideoH265Req", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
        int i17 = i16 == 1 ? (z16 && z17) ? 13 : !z16 ? 14 : 15 : 0;
        if (i17 > 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1579, i17);
        }
        com.tencent.mm.sdk.platformtools.m2.j("AdH265Helper", "report, videoPlayerType = " + i16 + ", urlHasFlag = " + z16 + ", cdnHasFlag = " + z17 + ", key = " + i17, null);
        SnsMethodCalculate.markEndTimeMs("reportAdVideoH265Req", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
    }

    public static void g(boolean z16, boolean z17, boolean z18) {
        SnsMethodCalculate.markStartTimeMs("reportAdVideoH265Req", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
        int i16 = z16 ? (z17 && z18) ? 1 : !z17 ? 2 : 3 : (z17 && z18) ? 4 : !z17 ? 5 : 6;
        if (i16 > 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1579, i16);
        }
        com.tencent.mm.sdk.platformtools.m2.j("AdH265Helper", "report, isOnline=" + z16 + ", urlHasFlag=" + z17 + ", cdnHasFlag=" + z18 + ", key=" + i16, null);
        SnsMethodCalculate.markEndTimeMs("reportAdVideoH265Req", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
    }

    public static String h(String str, boolean z16) {
        String strReplace;
        SnsMethodCalculate.markStartTimeMs("setMediaIdForH265", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
        try {
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdH265Helper", "setMediaIdForH265, exp=" + th6.toString(), null);
        }
        if (!TextUtils.isEmpty(str)) {
            if (z16) {
                if (!str.contains("_hvec")) {
                    strReplace = str.concat("_hvec");
                }
            } else if (str.contains("_hvec")) {
                strReplace = str.replace("_hvec", "");
            }
            com.tencent.mm.sdk.platformtools.m2.j("AdH265Helper", "setMediaIdForH265, raw=" + str + ", ret=" + strReplace + ", enable=" + z16, null);
            SnsMethodCalculate.markEndTimeMs("setMediaIdForH265", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
            return strReplace;
        }
        com.tencent.mm.sdk.platformtools.m2.e("AdH265Helper", "setMediaIdForH265, mediaId==null", null);
        strReplace = str;
        com.tencent.mm.sdk.platformtools.m2.j("AdH265Helper", "setMediaIdForH265, raw=" + str + ", ret=" + strReplace + ", enable=" + z16, null);
        SnsMethodCalculate.markEndTimeMs("setMediaIdForH265", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
        return strReplace;
    }

    public static void i(q84 q84Var, boolean z16, boolean z17) {
        SnsMethodCalculate.markStartTimeMs("setMediaInfoForH265", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (q84Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("AdH265Helper", "setMediaInfoForH265, media==null", null);
            SnsMethodCalculate.markEndTimeMs("setMediaInfoForH265", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
            return;
        }
        if (!q84Var.N) {
            com.tencent.mm.sdk.platformtools.m2.e("AdH265Helper", "setMediaInfoForH265, !media.isAd", null);
            SnsMethodCalculate.markEndTimeMs("setMediaInfoForH265", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
            return;
        }
        q84Var.f408102g = k(q84Var.f408102g, z16, z17);
        q84Var.f408099d = h(q84Var.f408099d, z16);
        com.tencent.mm.sdk.platformtools.m2.j("AdH265Helper", "setMediaInfoForH265, media.hash=" + q84Var.hashCode() + ", enableH265=" + z16 + ", meida.enc=" + q84Var.D + ", cost=" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        SnsMethodCalculate.markEndTimeMs("setMediaInfoForH265", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
    }

    public static String j(String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setMediaUrlForH265", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
        String strK = k(str, z16, false);
        SnsMethodCalculate.markEndTimeMs("setMediaUrlForH265", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
        return strK;
    }

    public static String k(String str, boolean z16, boolean z17) {
        SnsMethodCalculate.markStartTimeMs("setMediaUrlForH265", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
        try {
            if (TextUtils.isEmpty(str)) {
                com.tencent.mm.sdk.platformtools.m2.e("AdH265Helper", "setMediaUrlForH265, media.Url==null", null);
            } else {
                str = z16 ? !str.contains("svpuseh265flag") ? ka.a(str, z17, "svpuseh265flag=1") : str.replace("svpuseh265flag=0", "svpuseh265flag=1") : d(str, z17);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdH265Helper", "setMediaUrlForH265, exp=" + th6.toString(), null);
            pw3.p.a("AdH265Helper", "setMediaUrlForH265 error", 7);
        }
        SnsMethodCalculate.markEndTimeMs("setMediaUrlForH265", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
        return str;
    }
}
