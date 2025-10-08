package js3;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import mx3.k1;
import mx3.z0;
import pw3.l0;

/* loaded from: classes4.dex */
public class o extends nx3.d0 {
    public String F;
    public nx3.g G;
    public String H;
    public String I;

    /* renamed from: J */
    public String f283979J;
    public String K;
    public String L;
    public String M;
    public String N;
    public float P;
    public final n[] Q = new n[4];

    @k1(resType = 2)
    public String hbImgUrl;

    @k1(resType = 2)
    public String shareThumbUrl;

    public static o b(Map map, String str, int i16, int i17, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHBCardCompInfo");
        try {
            o oVar = new o();
            String str2 = (String) map.get(str + ".hbImgUrl");
            boolean z16 = x8.f182599a;
            if (str2 == null) {
                str2 = "";
            }
            oVar.hbImgUrl = str2;
            nx3.d0 d0VarI = z0.i(map, str + ".componentItem", i16, i17, i18, i19);
            if (d0VarI instanceof nx3.g) {
                d0VarI.f315127g = 0.0f;
                d0VarI.f315126f = 0.0f;
                d0VarI.f315128h = 0.0f;
                d0VarI.f315129i = 0.0f;
                oVar.G = (nx3.g) d0VarI;
            }
            String str3 = (String) map.get(str + ".title");
            if (str3 == null) {
                str3 = "";
            }
            oVar.H = str3;
            String str4 = (String) map.get(str + ".shareTitle");
            if (str4 == null) {
                str4 = "";
            }
            oVar.L = str4;
            String str5 = (String) map.get(str + ".shareThumbUrl");
            if (str5 == null) {
                str5 = "";
            }
            oVar.shareThumbUrl = str5;
            String str6 = (String) map.get(str + ".jumpUrl");
            if (str6 == null) {
                str6 = "";
            }
            oVar.K = str6;
            String str7 = (String) map.get(str + ".inviteLinkTxt");
            if (str7 == null) {
                str7 = "";
            }
            oVar.I = str7;
            String str8 = (String) map.get(str + ".inviteLinkTxtColor");
            if (str8 == null) {
                str8 = "";
            }
            String str9 = (String) map.get(str + ".inviteLinkTxtColorAlpha");
            if (str9 == null) {
                str9 = "";
            }
            oVar.f283979J = l0.h0(str8, str9);
            String str10 = (String) map.get(str + ".btnTxtColor");
            if (str10 == null) {
                str10 = "";
            }
            String str11 = (String) map.get(str + ".btnTxtColorAlpha");
            if (str11 == null) {
                str11 = "";
            }
            String strH0 = l0.h0(str10, str11);
            oVar.M = strH0;
            if (TextUtils.isEmpty(strH0)) {
                oVar.M = "#FFFFFF";
            }
            String str12 = (String) map.get(str + ".btnBgColor");
            if (str12 == null) {
                str12 = "";
            }
            String str13 = (String) map.get(str + ".btnBgColorAlpha");
            if (str13 == null) {
                str13 = "";
            }
            String strH02 = l0.h0(str12, str13);
            oVar.N = strH02;
            if (TextUtils.isEmpty(strH02)) {
                oVar.N = "#FA5151";
            }
            int iD1 = x8.D1((String) map.get(str + ".btnCornerRadius"), 0);
            if (iD1 <= 0) {
                iD1 = 8;
            }
            oVar.P = z0.o(iD1, 1, i17, i18);
            int i26 = 0;
            while (true) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(str);
                sb6.append(".item");
                sb6.append(i26 == 0 ? "" : Integer.valueOf(i26));
                String string = sb6.toString();
                if (!map.containsKey(string)) {
                    SnsMethodCalculate.markEndTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHBCardCompInfo");
                    return oVar;
                }
                int iD12 = x8.D1((String) map.get(string + ".subType"), 0);
                if (iD12 >= 1 && iD12 <= 4) {
                    oVar.Q[iD12 - 1] = c(map, string);
                }
                i26++;
            }
        } catch (Throwable th6) {
            m2.e("MicroMsg.AdLandingPageComponentInfo", "parse, exp=" + th6.toString(), null);
            m2.e("MicroMsg.AdLandingPageComponentInfo", "parse, null", null);
            SnsMethodCalculate.markEndTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHBCardCompInfo");
            return null;
        }
    }

    public static n c(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parseHBCardInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHBCardCompInfo");
        try {
            n nVar = new n();
            if (x8.D1((String) map.get(str + ".subType"), 0) != 3) {
                String str2 = (String) map.get(str + ".headline");
                if (str2 == null) {
                    str2 = "";
                }
                nVar.f283970a = str2;
                String str3 = (String) map.get(str + ".desc");
                if (str3 == null) {
                    str3 = "";
                }
                nVar.f283971b = str3;
                String str4 = (String) map.get(str + ".decorationTitle");
                if (str4 == null) {
                    str4 = "";
                }
                nVar.f283972c = str4;
                String str5 = (String) map.get(str + ".btnTitle");
                if (str5 == null) {
                    str5 = "";
                }
                nVar.f283973d = str5;
                String str6 = (String) map.get(str + ".btnTitleExpired");
                if (str6 == null) {
                    str6 = "";
                }
                nVar.f283974e = str6;
                String str7 = (String) map.get(str + ".btnTitleGetByOther");
                if (str7 == null) {
                    str7 = "";
                }
                nVar.f283975f = str7;
                nVar.f283976g = x8.D1((String) map.get(str + ".expireTime"), 0);
            }
            int i16 = 0;
            while (true) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(str);
                sb6.append(".item");
                sb6.append(i16 == 0 ? "" : Integer.valueOf(i16));
                String string = sb6.toString();
                if (!map.containsKey(string)) {
                    SnsMethodCalculate.markEndTimeMs("parseHBCardInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHBCardCompInfo");
                    return nVar;
                }
                int iD1 = x8.D1((String) map.get(string + ".subType"), 0);
                if (iD1 == 1) {
                    nVar.f283977h = c(map, string);
                } else if (iD1 == 2) {
                    nVar.f283978i = c(map, string);
                }
                i16++;
            }
        } catch (Throwable th6) {
            m2.e("MicroMsg.AdLandingPageComponentInfo", "parseHBCardInfo, exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("parseHBCardInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHBCardCompInfo");
            return null;
        }
    }
}
