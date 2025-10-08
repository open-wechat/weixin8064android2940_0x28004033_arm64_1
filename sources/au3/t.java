package au3;

import android.content.Context;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import js3.b0;
import nt0.kc;
import tw4.u7;

/* loaded from: classes4.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public static final t f9361a = new t();

    /* JADX WARN: Removed duplicated region for block: B:19:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void b(android.content.Context r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, au3.o r26) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: au3.t.b(android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, au3.o):void");
    }

    public static final void c(Context context, b0 b0Var, o oVar) {
        SnsMethodCalculate.markStartTimeMs("jumpToTextStatus", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdJumpTextStatusUIHelper");
        if (b0Var == null || context == null || oVar == null) {
            m2.e("AdJumpTextStatusUIHelper", "jump() called with: textStatusBtnInfo is " + b0Var + ", context is " + context, null);
            SnsMethodCalculate.markEndTimeMs("jumpToTextStatus", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdJumpTextStatusUIHelper");
            return;
        }
        t tVar = f9361a;
        SnsMethodCalculate.markStartTimeMs("getExpiredTime", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingPageJumpTextStatusBtnInfo");
        SnsMethodCalculate.markEndTimeMs("getExpiredTime", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingPageJumpTextStatusBtnInfo");
        SnsMethodCalculate.markStartTimeMs("getExpiredToast", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingPageJumpTextStatusBtnInfo");
        SnsMethodCalculate.markEndTimeMs("getExpiredToast", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingPageJumpTextStatusBtnInfo");
        long j16 = b0Var.B1;
        String str = b0Var.C1;
        if (tVar.a(j16, str)) {
            SnsMethodCalculate.markStartTimeMs("getExpiredToast", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingPageJumpTextStatusBtnInfo");
            SnsMethodCalculate.markEndTimeMs("getExpiredToast", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingPageJumpTextStatusBtnInfo");
            u7.g(context, str);
            g0.INSTANCE.y(1612, 175);
            SnsMethodCalculate.markEndTimeMs("jumpToTextStatus", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdJumpTextStatusUIHelper");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("getSourceFooterData", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingPageJumpTextStatusBtnInfo");
        SnsMethodCalculate.markEndTimeMs("getSourceFooterData", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingPageJumpTextStatusBtnInfo");
        String str2 = b0Var.f283928x1;
        SnsMethodCalculate.markStartTimeMs("getIconId", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingPageJumpTextStatusBtnInfo");
        SnsMethodCalculate.markEndTimeMs("getIconId", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingPageJumpTextStatusBtnInfo");
        String str3 = b0Var.f283925u1;
        SnsMethodCalculate.markStartTimeMs("getCustomIconDescription", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingPageJumpTextStatusBtnInfo");
        SnsMethodCalculate.markEndTimeMs("getCustomIconDescription", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingPageJumpTextStatusBtnInfo");
        String str4 = b0Var.f283926v1;
        SnsMethodCalculate.markStartTimeMs("getDesc", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingPageJumpTextStatusBtnInfo");
        SnsMethodCalculate.markEndTimeMs("getDesc", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingPageJumpTextStatusBtnInfo");
        String str5 = b0Var.f283927w1;
        SnsMethodCalculate.markStartTimeMs("getSourceVerifyInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingPageJumpTextStatusBtnInfo");
        SnsMethodCalculate.markEndTimeMs("getSourceVerifyInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingPageJumpTextStatusBtnInfo");
        String str6 = b0Var.f283929y1;
        SnsMethodCalculate.markStartTimeMs("getEmoticonMd5", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingPageJumpTextStatusBtnInfo");
        SnsMethodCalculate.markEndTimeMs("getEmoticonMd5", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingPageJumpTextStatusBtnInfo");
        String str7 = b0Var.A1;
        SnsMethodCalculate.markStartTimeMs("getVideoUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingPageJumpTextStatusBtnInfo");
        SnsMethodCalculate.markEndTimeMs("getVideoUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingPageJumpTextStatusBtnInfo");
        String str8 = b0Var.f283924t1;
        SnsMethodCalculate.markStartTimeMs("getImageUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingPageJumpTextStatusBtnInfo");
        SnsMethodCalculate.markEndTimeMs("getImageUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingPageJumpTextStatusBtnInfo");
        String str9 = b0Var.f283923s1;
        SnsMethodCalculate.markStartTimeMs("getEmoticonUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingPageJumpTextStatusBtnInfo");
        SnsMethodCalculate.markEndTimeMs("getEmoticonUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingPageJumpTextStatusBtnInfo");
        b(context, str2, str3, str4, str5, str6, str7, str8, str9, b0Var.f283930z1, oVar);
        SnsMethodCalculate.markEndTimeMs("jumpToTextStatus", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdJumpTextStatusUIHelper");
    }

    public static final void d(Context context, uq3.d dVar, o oVar) {
        SnsMethodCalculate.markStartTimeMs("jumpToTextStatus", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdJumpTextStatusUIHelper");
        if (dVar == null || context == null || oVar == null) {
            m2.e("AdJumpTextStatusUIHelper", "jump() called with: info is " + dVar + ", context is " + context, null);
            SnsMethodCalculate.markEndTimeMs("jumpToTextStatus", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdJumpTextStatusUIHelper");
            return;
        }
        t tVar = f9361a;
        SnsMethodCalculate.markStartTimeMs("getExpiredTime", "com.tencent.mm.plugin.sns.ad.adxml.AdClickToTextStatusUIInfo");
        SnsMethodCalculate.markEndTimeMs("getExpiredTime", "com.tencent.mm.plugin.sns.ad.adxml.AdClickToTextStatusUIInfo");
        SnsMethodCalculate.markStartTimeMs("getExpiredToast", "com.tencent.mm.plugin.sns.ad.adxml.AdClickToTextStatusUIInfo");
        SnsMethodCalculate.markEndTimeMs("getExpiredToast", "com.tencent.mm.plugin.sns.ad.adxml.AdClickToTextStatusUIInfo");
        long j16 = dVar.f374876j;
        String str = dVar.f374877k;
        if (tVar.a(j16, str)) {
            SnsMethodCalculate.markStartTimeMs("getExpiredToast", "com.tencent.mm.plugin.sns.ad.adxml.AdClickToTextStatusUIInfo");
            SnsMethodCalculate.markEndTimeMs("getExpiredToast", "com.tencent.mm.plugin.sns.ad.adxml.AdClickToTextStatusUIInfo");
            u7.g(context, str);
            g0.INSTANCE.y(1612, 175);
            SnsMethodCalculate.markEndTimeMs("jumpToTextStatus", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdJumpTextStatusUIHelper");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("getSourceFooterData", "com.tencent.mm.plugin.sns.ad.adxml.AdClickToTextStatusUIInfo");
        SnsMethodCalculate.markEndTimeMs("getSourceFooterData", "com.tencent.mm.plugin.sns.ad.adxml.AdClickToTextStatusUIInfo");
        String str2 = dVar.f374870d;
        SnsMethodCalculate.markStartTimeMs("getIconId", "com.tencent.mm.plugin.sns.ad.adxml.AdClickToTextStatusUIInfo");
        SnsMethodCalculate.markEndTimeMs("getIconId", "com.tencent.mm.plugin.sns.ad.adxml.AdClickToTextStatusUIInfo");
        String str3 = dVar.f374868b;
        SnsMethodCalculate.markStartTimeMs("getCustomIconDescription", "com.tencent.mm.plugin.sns.ad.adxml.AdClickToTextStatusUIInfo");
        SnsMethodCalculate.markEndTimeMs("getCustomIconDescription", "com.tencent.mm.plugin.sns.ad.adxml.AdClickToTextStatusUIInfo");
        String str4 = dVar.f374869c;
        SnsMethodCalculate.markStartTimeMs("getDesc", "com.tencent.mm.plugin.sns.ad.adxml.AdClickToTextStatusUIInfo");
        SnsMethodCalculate.markEndTimeMs("getDesc", "com.tencent.mm.plugin.sns.ad.adxml.AdClickToTextStatusUIInfo");
        String str5 = dVar.f374872f;
        SnsMethodCalculate.markStartTimeMs("getSourceVerifyInfo", "com.tencent.mm.plugin.sns.ad.adxml.AdClickToTextStatusUIInfo");
        SnsMethodCalculate.markEndTimeMs("getSourceVerifyInfo", "com.tencent.mm.plugin.sns.ad.adxml.AdClickToTextStatusUIInfo");
        String str6 = dVar.f374871e;
        SnsMethodCalculate.markStartTimeMs("getEmoticonMd5", "com.tencent.mm.plugin.sns.ad.adxml.AdClickToTextStatusUIInfo");
        SnsMethodCalculate.markEndTimeMs("getEmoticonMd5", "com.tencent.mm.plugin.sns.ad.adxml.AdClickToTextStatusUIInfo");
        String str7 = dVar.f374874h;
        SnsMethodCalculate.markStartTimeMs("getVideoUrl", "com.tencent.mm.plugin.sns.ad.adxml.AdClickToTextStatusUIInfo");
        SnsMethodCalculate.markEndTimeMs("getVideoUrl", "com.tencent.mm.plugin.sns.ad.adxml.AdClickToTextStatusUIInfo");
        String str8 = dVar.f374875i;
        SnsMethodCalculate.markStartTimeMs("getImageUrl", "com.tencent.mm.plugin.sns.ad.adxml.AdClickToTextStatusUIInfo");
        SnsMethodCalculate.markEndTimeMs("getImageUrl", "com.tencent.mm.plugin.sns.ad.adxml.AdClickToTextStatusUIInfo");
        String str9 = dVar.f374867a;
        SnsMethodCalculate.markStartTimeMs("getEmoticonUrl", "com.tencent.mm.plugin.sns.ad.adxml.AdClickToTextStatusUIInfo");
        SnsMethodCalculate.markEndTimeMs("getEmoticonUrl", "com.tencent.mm.plugin.sns.ad.adxml.AdClickToTextStatusUIInfo");
        b(context, str2, str3, str4, str5, str6, str7, str8, str9, dVar.f374873g, oVar);
        SnsMethodCalculate.markEndTimeMs("jumpToTextStatus", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdJumpTextStatusUIHelper");
    }

    public static final void e(String str, String str2, String str3) {
        SnsMethodCalculate.markStartTimeMs("preloadTextStatusResource", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdJumpTextStatusUIHelper");
        m2.j("AdJumpTextStatusUIHelper", "preloadTextStatusResource, emojiUrl is " + str + ", imageUrl is " + str2 + ", videoUrl is " + str3, null);
        if (!(str == null || str.length() == 0)) {
            bv3.m.d(str, new q(str));
        }
        if (!(str2 == null || str2.length() == 0)) {
            bv3.m.d(str2, new r(str2));
        }
        if (!(str3 == null || str3.length() == 0)) {
            qu3.r.f340370a.b(str3, true, new s(str3));
        }
        SnsMethodCalculate.markEndTimeMs("preloadTextStatusResource", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdJumpTextStatusUIHelper");
    }

    public final boolean a(long j16, String str) {
        SnsMethodCalculate.markStartTimeMs("checkExpireStatue", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdJumpTextStatusUIHelper");
        if (j16 > 0) {
            if (!(str == null || str.length() == 0)) {
                long jA = kc.a() / 1000;
                if (jA > j16) {
                    m2.j("AdJumpTextStatusUIHelper", "currentServerTime is " + jA + ", expiredTime is " + j16, null);
                    SnsMethodCalculate.markEndTimeMs("checkExpireStatue", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdJumpTextStatusUIHelper");
                    return true;
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkExpireStatue", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdJumpTextStatusUIHelper");
        return false;
    }
}
