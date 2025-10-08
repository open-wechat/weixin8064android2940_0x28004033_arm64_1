package js3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import pw3.l0;

/* loaded from: classes4.dex */
public final class u extends nx3.d0 {
    public static final r P = new r(null);
    public final t F = new t();
    public final s G = new s();
    public final List H = new ArrayList();
    public String I = "";

    /* renamed from: J */
    public int f283998J;
    public int K;
    public String L;
    public List M;
    public List N;

    public static final u e(Map map, String str, int i16, int i17, int i18, int i19) {
        String str2;
        String str3;
        String str4;
        t tVarB;
        String str5;
        SnsMethodCalculate.markStartTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo");
        r rVar = P;
        SnsMethodCalculate.markStartTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$Companion");
        u uVar = new u();
        if (map == null || str == null) {
            SnsMethodCalculate.markEndTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$Companion");
            str4 = "parseFromXml";
            str3 = "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo";
            SnsMethodCalculate.markEndTimeMs(str4, str3);
            return uVar;
        }
        try {
            tVarB = uVar.b();
            str5 = (String) map.get(str.concat(".rotateAnimInfo.animationImg"));
            boolean z16 = x8.f182599a;
            if (str5 == null) {
                str5 = "";
            }
            tVarB.getClass();
            str2 = "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$Companion";
        } catch (Exception e16) {
            e = e16;
            str2 = "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$Companion";
        }
        try {
            SnsMethodCalculate.markStartTimeMs("setAnimImgUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$RotateAnimInfo");
            tVarB.f283994a = str5;
            SnsMethodCalculate.markEndTimeMs("setAnimImgUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$RotateAnimInfo");
            String str6 = (String) map.get(str.concat(".rotateAnimInfo.animationColor"));
            if (str6 == null) {
                str6 = "";
            }
            String str7 = (String) map.get(str.concat(".rotateAnimInfo.animationColorAlpha"));
            if (str7 == null) {
                str7 = "";
            }
            t tVarB2 = uVar.b();
            String strH0 = l0.h0(str6, str7);
            kotlin.jvm.internal.o.f(strH0, "parseColor(...)");
            tVarB2.getClass();
            SnsMethodCalculate.markStartTimeMs("setBgColor", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$RotateAnimInfo");
            tVarB2.f283995b = strH0;
            SnsMethodCalculate.markEndTimeMs("setBgColor", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$RotateAnimInfo");
            t tVarB3 = uVar.b();
            int iD1 = x8.D1((String) map.get(str.concat(".rotateAnimInfo.imgWidth")), 0);
            tVarB3.getClass();
            SnsMethodCalculate.markStartTimeMs("setImgWidth", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$RotateAnimInfo");
            tVarB3.f283996c = iD1;
            SnsMethodCalculate.markEndTimeMs("setImgWidth", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$RotateAnimInfo");
            t tVarB4 = uVar.b();
            int iD12 = x8.D1((String) map.get(str.concat(".rotateAnimInfo.imgHeight")), 0);
            tVarB4.getClass();
            SnsMethodCalculate.markStartTimeMs("setImgHeight", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$RotateAnimInfo");
            tVarB4.f283997d = iD12;
            SnsMethodCalculate.markEndTimeMs("setImgHeight", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$RotateAnimInfo");
            s sVarD = uVar.d();
            String str8 = (String) map.get(str.concat(".preAnimInfo.cardImg"));
            if (str8 == null) {
                str8 = "";
            }
            sVarD.getClass();
            SnsMethodCalculate.markStartTimeMs("setCardImgUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$PreAnimInfo");
            sVarD.f283991a = str8;
            SnsMethodCalculate.markEndTimeMs("setCardImgUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$PreAnimInfo");
            s sVarD2 = uVar.d();
            String str9 = (String) map.get(str.concat(".preAnimInfo.title"));
            if (str9 == null) {
                str9 = "";
            }
            sVarD2.getClass();
            SnsMethodCalculate.markStartTimeMs("setTitle", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$PreAnimInfo");
            sVarD2.f283992b = str9;
            SnsMethodCalculate.markEndTimeMs("setTitle", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$PreAnimInfo");
            s sVarD3 = uVar.d();
            String str10 = (String) map.get(str.concat(".preAnimInfo.subTitle"));
            if (str10 == null) {
                str10 = "";
            }
            sVarD3.getClass();
            SnsMethodCalculate.markStartTimeMs("setSubTitle", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$PreAnimInfo");
            sVarD3.f283993c = str10;
            SnsMethodCalculate.markEndTimeMs("setSubTitle", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$PreAnimInfo");
            String str11 = (String) map.get(str.concat(".backgroundImg"));
            if (str11 == null) {
                str11 = "";
            }
            str3 = "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo";
            try {
                SnsMethodCalculate.markStartTimeMs("setBackgroundImgUrl", str3);
                uVar.I = str11;
                SnsMethodCalculate.markEndTimeMs("setBackgroundImgUrl", str3);
                int iD13 = x8.D1((String) map.get(str.concat(".backgroundImgWidth")), 0);
                SnsMethodCalculate.markStartTimeMs("setBackgroundImgW", str3);
                uVar.f283998J = iD13;
                SnsMethodCalculate.markEndTimeMs("setBackgroundImgW", str3);
                int iD14 = x8.D1((String) map.get(str.concat(".backgroundImgHeight")), 0);
                SnsMethodCalculate.markStartTimeMs("setBackgroundImgH", str3);
                uVar.K = iD14;
                SnsMethodCalculate.markEndTimeMs("setBackgroundImgH", str3);
                String str12 = (String) map.get(str.concat(".bulletCommentsTitle"));
                if (str12 == null) {
                    str12 = "";
                }
                SnsMethodCalculate.markStartTimeMs("setBulletCommentsTitle", str3);
                uVar.L = str12;
                SnsMethodCalculate.markEndTimeMs("setBulletCommentsTitle", str3);
                List listA = rVar.a(map, str.concat(".positiveBulletComments"));
                SnsMethodCalculate.markStartTimeMs("setPositiveBulletCommentList", str3);
                uVar.M = listA;
                SnsMethodCalculate.markEndTimeMs("setPositiveBulletCommentList", str3);
                List listA2 = rVar.a(map, str.concat(".negativeBulletComments"));
                SnsMethodCalculate.markStartTimeMs("setNegativeBulletCommentList", str3);
                uVar.N = listA2;
                SnsMethodCalculate.markEndTimeMs("setNegativeBulletCommentList", str3);
                int i26 = 0;
                while (true) {
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(str);
                    sb6.append(".items.item");
                    sb6.append(i26 == 0 ? "" : Integer.valueOf(i26));
                    q qVarA = q.f283980k.a(map, sb6.toString(), i16, i17, i18, i19);
                    if (qVarA == null) {
                        break;
                    }
                    ((ArrayList) uVar.c()).add(qVarA);
                    i26++;
                }
            } catch (Exception e17) {
                e = e17;
                m2.e("AdLandingHalfEggCardContainerInfo", "parseFromXml exp=" + e, null);
                str4 = "parseFromXml";
                SnsMethodCalculate.markEndTimeMs(str4, str2);
                SnsMethodCalculate.markEndTimeMs(str4, str3);
                return uVar;
            }
        } catch (Exception e18) {
            e = e18;
            str3 = "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo";
            m2.e("AdLandingHalfEggCardContainerInfo", "parseFromXml exp=" + e, null);
            str4 = "parseFromXml";
            SnsMethodCalculate.markEndTimeMs(str4, str2);
            SnsMethodCalculate.markEndTimeMs(str4, str3);
            return uVar;
        }
        str4 = "parseFromXml";
        SnsMethodCalculate.markEndTimeMs(str4, str2);
        SnsMethodCalculate.markEndTimeMs(str4, str3);
        return uVar;
    }

    public final t b() {
        SnsMethodCalculate.markStartTimeMs("getAnimInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo");
        SnsMethodCalculate.markEndTimeMs("getAnimInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo");
        return this.F;
    }

    public final List c() {
        SnsMethodCalculate.markStartTimeMs("getCardInfoList", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo");
        List list = this.H;
        SnsMethodCalculate.markEndTimeMs("getCardInfoList", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo");
        return list;
    }

    public final s d() {
        SnsMethodCalculate.markStartTimeMs("getPreAnimInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo");
        SnsMethodCalculate.markEndTimeMs("getPreAnimInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo");
        return this.G;
    }
}
