package com.tencent.mm.plugin.appbrand;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.WxaExposedParams;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Locale;

/* loaded from: classes8.dex */
public enum l9 {
    ;


    /* renamed from: d, reason: collision with root package name */
    public static final String f79361d = "https://" + com.tencent.mm.sdk.platformtools.w9.a(R.string.fy9) + "/wxawap/wapreportwxadevlog?action=complain_feedback&appid=%s&embeddedappid=%s&hostappid=%s&pageid=%s&from=%d&version_type=%d&version_code=%d&screenshot_localId=%s&sessionid=%s&business_appid=%s&msgid=%s&public_lib_version=%s&public_lib_version_str=%s&template_id=%s#wechat_redirect";

    /* renamed from: e, reason: collision with root package name */
    public static final String f79362e = "https://" + com.tencent.mm.sdk.platformtools.w9.a(R.string.fy9) + "/mp/wacomplain?action=show&appid=%s&pageid=%s&from=%d&version_type=%d&version_code=%d#wechat_redirect";

    /* renamed from: f, reason: collision with root package name */
    public static final String f79363f;

    static {
        com.tencent.mm.sdk.platformtools.w9.a(R.string.fy9);
        f79363f = "https://" + com.tencent.mm.sdk.platformtools.w9.a(R.string.fy9) + "/mp/waerrpage?appid=%s&type=upgrade&upgradetype=%d#wechat_redirect";
    }

    public static String a(WxaExposedParams wxaExposedParams) {
        if (wxaExposedParams != null) {
            String str = wxaExposedParams.f73056d;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                try {
                    String str2 = f79361d;
                    Object[] objArr = new Object[14];
                    objArr[0] = str;
                    objArr[1] = wxaExposedParams.f73057e;
                    objArr[2] = wxaExposedParams.f73058f;
                    String str3 = wxaExposedParams.f73066q;
                    if (str3 == null) {
                        str3 = "";
                    }
                    objArr[3] = URLEncoder.encode(str3, rv.f32703b);
                    objArr[4] = Integer.valueOf(wxaExposedParams.f73065p);
                    objArr[5] = Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.o1(Integer.valueOf(wxaExposedParams.f73062m), -1));
                    objArr[6] = Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.o1(Integer.valueOf(wxaExposedParams.f73063n), -1));
                    String str4 = wxaExposedParams.f73068s;
                    if (str4 == null) {
                        str4 = "";
                    }
                    objArr[7] = URLEncoder.encode(str4, rv.f32703b);
                    String str5 = wxaExposedParams.f73069t;
                    if (str5 == null) {
                        str5 = "";
                    }
                    objArr[8] = str5;
                    String str6 = wxaExposedParams.f73070u;
                    if (str6 == null) {
                        str6 = "";
                    }
                    objArr[9] = URLEncoder.encode(str6, rv.f32703b);
                    String str7 = wxaExposedParams.f73071v;
                    if (str7 == null) {
                        str7 = "";
                    }
                    objArr[10] = URLEncoder.encode(str7, rv.f32703b);
                    String str8 = wxaExposedParams.f73072w;
                    if (str8 == null) {
                        str8 = "";
                    }
                    objArr[11] = str8;
                    String str9 = wxaExposedParams.f73073x;
                    if (str9 == null) {
                        str9 = "";
                    }
                    objArr[12] = URLEncoder.encode(str9, rv.f32703b);
                    String str10 = wxaExposedParams.f73074y;
                    if (str10 == null) {
                        str10 = "";
                    }
                    objArr[13] = URLEncoder.encode(str10, rv.f32703b);
                    return String.format(str2, objArr);
                } catch (UnsupportedEncodingException unused) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandUrlBuilders", "buildFeedbackUrl encode fail, invalid arguments", null);
                    return "";
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandUrlBuilders", "buildFeedbackUrl fail, null or nil appId", null);
        return "";
    }

    public static String b(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandUrlBuilders", "buildLowVersionUrl fail, invalid arguments", null);
            return "";
        }
        return String.format(Locale.US, f79363f, str, 3);
    }

    public static l9 valueOf(String str) {
        s.e.a(Enum.valueOf(l9.class, str));
        return null;
    }
}
