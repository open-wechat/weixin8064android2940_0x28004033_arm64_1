package qu3;

import android.text.TextUtils;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.net.URLDecoder;
import java.util.Map;

/* loaded from: classes4.dex */
public abstract class f2 {
    public static String a(String str, int i16) {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("checkDecodeUxInfoInAdInfoXml", "com.tencent.mm.plugin.sns.ad.timeline.helper.UxInfoHelper");
        try {
        } catch (Exception e16) {
            m2.e("UxInfoHelper", "checkDecodeUxInfoInAdInfoXml, exp=" + e16 + ", src=" + i16 + ", xml=" + str, null);
        }
        if (!c()) {
            SnsMethodCalculate.markEndTimeMs("checkDecodeUxInfoInAdInfoXml", "com.tencent.mm.plugin.sns.ad.timeline.helper.UxInfoHelper");
            return str;
        }
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("checkDecodeUxInfoInAdInfoXml", "com.tencent.mm.plugin.sns.ad.timeline.helper.UxInfoHelper");
            return str;
        }
        Map mapC = da.c(str, "ADInfo", null);
        if (mapC != null && mapC.size() != 0) {
            String str2 = (String) mapC.get(".ADInfo.uxInfo");
            boolean z17 = x8.f182599a;
            if (str2 == null) {
                str2 = "";
            }
            if (TextUtils.isEmpty(str2)) {
                SnsMethodCalculate.markEndTimeMs("checkDecodeUxInfoInAdInfoXml", "com.tencent.mm.plugin.sns.ad.timeline.helper.UxInfoHelper");
                return str;
            }
            String strE = e(str2);
            if (str2.equals(strE)) {
                z16 = false;
            } else {
                str = str.replaceAll("(?s)<uxInfo[^>]*>.*?</uxInfo>", "").replace("<ADInfo>", "<ADInfo><uxInfo>" + strE + "</uxInfo>");
                m2.j("UxInfoHelper", "srcUxInfo=".concat(str2), null);
                m2.j("UxInfoHelper", "decodedUxInfo=" + strE, null);
                m2.j("UxInfoHelper", "adInfoXml=" + str, null);
                z16 = true;
            }
            d(z16, i16);
            if (strE != null && strE.contains("%")) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1612, 137);
            }
            if (z16) {
                pw3.d0.b("ad_uxinfo_encode", strE, i16, 0, str2);
            }
            SnsMethodCalculate.markEndTimeMs("checkDecodeUxInfoInAdInfoXml", "com.tencent.mm.plugin.sns.ad.timeline.helper.UxInfoHelper");
            return str;
        }
        SnsMethodCalculate.markEndTimeMs("checkDecodeUxInfoInAdInfoXml", "com.tencent.mm.plugin.sns.ad.timeline.helper.UxInfoHelper");
        return str;
    }

    public static String b(String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("getParamAtIdx", "com.tencent.mm.plugin.sns.ad.timeline.helper.UxInfoHelper");
        if (TextUtils.isEmpty(str) || i16 < 0) {
            SnsMethodCalculate.markEndTimeMs("getParamAtIdx", "com.tencent.mm.plugin.sns.ad.timeline.helper.UxInfoHelper");
            return "";
        }
        try {
            String[] strArrSplit = str.split("\\|");
            if (strArrSplit != null && strArrSplit.length > i16) {
                String str2 = strArrSplit[i16];
                boolean z16 = x8.f182599a;
                String str3 = str2 != null ? str2 : "";
                SnsMethodCalculate.markEndTimeMs("getParamAtIdx", "com.tencent.mm.plugin.sns.ad.timeline.helper.UxInfoHelper");
                return str3;
            }
        } catch (Exception e16) {
            m2.e("UxInfoHelper", e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("getParamAtIdx", "com.tencent.mm.plugin.sns.ad.timeline.helper.UxInfoHelper");
        return "";
    }

    public static boolean c() {
        SnsMethodCalculate.markStartTimeMs("isExpDecodeUxInfo", "com.tencent.mm.plugin.sns.ad.timeline.helper.UxInfoHelper");
        try {
            boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_sns_ad_url_decode_uxinfo, 1) > 0;
            SnsMethodCalculate.markEndTimeMs("isExpDecodeUxInfo", "com.tencent.mm.plugin.sns.ad.timeline.helper.UxInfoHelper");
            return z16;
        } catch (Throwable th6) {
            m2.e("UxInfoHelper", "isExptFullCardAdEnableH265, exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("isExpDecodeUxInfo", "com.tencent.mm.plugin.sns.ad.timeline.helper.UxInfoHelper");
            return true;
        }
    }

    public static void d(boolean z16, int i16) {
        SnsMethodCalculate.markStartTimeMs("reportUxInfoDecode", "com.tencent.mm.plugin.sns.ad.timeline.helper.UxInfoHelper");
        if (i16 == 13) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1612, z16 ? 130 : 129);
        } else if (i16 == 24) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1612, z16 ? 126 : 125);
        } else if (i16 == 30) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1612, z16 ? 128 : 127);
        } else if (i16 == 27) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1612, z16 ? 132 : 131);
        } else if (i16 != 28) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1612, z16 ? 136 : 135);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1612, z16 ? 134 : 133);
        }
        SnsMethodCalculate.markEndTimeMs("reportUxInfoDecode", "com.tencent.mm.plugin.sns.ad.timeline.helper.UxInfoHelper");
    }

    public static String e(String str) {
        SnsMethodCalculate.markStartTimeMs("safeUrlDecode", "com.tencent.mm.plugin.sns.ad.timeline.helper.UxInfoHelper");
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("safeUrlDecode", "com.tencent.mm.plugin.sns.ad.timeline.helper.UxInfoHelper");
            return str;
        }
        try {
            if (!str.contains("|") && !str.contains("+") && str.contains("%")) {
                String strDecode = URLDecoder.decode(str, rv.f32703b);
                SnsMethodCalculate.markEndTimeMs("safeUrlDecode", "com.tencent.mm.plugin.sns.ad.timeline.helper.UxInfoHelper");
                return strDecode;
            }
        } catch (Exception e16) {
            m2.e("UxInfoHelper", "safeUrlDecode, exp=" + e16 + ", src=" + str, null);
        }
        SnsMethodCalculate.markEndTimeMs("safeUrlDecode", "com.tencent.mm.plugin.sns.ad.timeline.helper.UxInfoHelper");
        return str;
    }
}
