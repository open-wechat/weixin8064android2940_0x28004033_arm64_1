package bv3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.ka;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.Html5Info;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import pp2.s6;

/* loaded from: classes4.dex */
public abstract class a0 {
    public static void a(Context context, String str, nx3.n0 n0Var, int i16, long j16, String str2) {
        SnsMethodCalculate.markStartTimeMs("adLandingJumpWebPageUI", "com.tencent.mm.plugin.sns.ad.utils.AdLandingPageH5Jumper");
        b(context, str, n0Var, i16, j16, str2, true);
        SnsMethodCalculate.markEndTimeMs("adLandingJumpWebPageUI", "com.tencent.mm.plugin.sns.ad.utils.AdLandingPageH5Jumper");
    }

    public static void b(Context context, String str, nx3.n0 n0Var, int i16, long j16, String str2, boolean z16) {
        String strB;
        SnsMethodCalculate.markStartTimeMs("adLandingJumpWebPageUI", "com.tencent.mm.plugin.sns.ad.utils.AdLandingPageH5Jumper");
        try {
            Intent intent = new Intent();
            if (TextUtils.isEmpty(n0Var.m()) || TextUtils.isEmpty(n0Var.c())) {
                strB = str;
            } else {
                strB = ka.b(str, "traceid=" + n0Var.m() + "&aid=" + n0Var.c());
            }
            String strN = n0Var.n();
            if (TextUtils.isEmpty(strN)) {
                strN = n0Var.o();
                m2.j("AdLandingPageH5Jumper", "adLandingJumpWebPageUI, use orig_UxInfo:" + strN, null);
            } else {
                m2.j("AdLandingPageH5Jumper", "adLandingJumpWebPageUI, use updated_UxInfo:" + strN, null);
            }
            if (z16) {
                strB = pw3.x0.b(strB, strN);
                pw3.x0.c(intent, strN);
            }
            String strE = hr3.a.e(strB);
            m2.j("AdLandingPageH5Jumper", "open url %s", strE);
            intent.putExtra("rawUrl", strE);
            intent.putExtra("useJs", true);
            intent.putExtra("type", -255);
            if (n0Var.d() == 0) {
                SnsAdClick snsAdClick = new SnsAdClick(i16, 7, j16, 0, 0, 0, 0, 0);
                Bundle bundle = new Bundle();
                bundle.putParcelable("KSnsAdTag", snsAdClick);
                if (!TextUtils.isEmpty(strN)) {
                    bundle.putString("KAnsUxInfo", strN);
                }
                intent.putExtra("jsapiargs", bundle);
            }
            if ((context instanceof Activity) && n0Var.d() == 2) {
                String stringExtra = ((Activity) context).getIntent().getStringExtra("sns_landing_pages_sessionId");
                String stringExtra2 = ((Activity) context).getIntent().getStringExtra("sns_landing_pages_ad_buffer");
                if (!x8.K0(stringExtra)) {
                    String strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
                    Object[] objArr = new Object[4];
                    if (x8.K0(stringExtra2)) {
                        stringExtra2 = "";
                    }
                    objArr[0] = stringExtra2;
                    objArr[1] = stringExtra;
                    objArr[2] = str2;
                    objArr[3] = strValueOf;
                    String str3 = String.format("official_mall_%s_%s_%s_%s", objArr);
                    intent.putExtra("prePublishId", str3);
                    intent.putExtra("KPublisherId", str3);
                    intent.putExtra("pay_channel", 47);
                }
            }
            pw3.x0.a(intent, 84);
            oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
        } catch (Throwable th6) {
            m2.e("AdLandingPageH5Jumper", "adLandingJumpWebPageUI exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("adLandingJumpWebPageUI", "com.tencent.mm.plugin.sns.ad.utils.AdLandingPageH5Jumper");
    }

    public static void c(Context context, String str, nx3.n0 n0Var, int i16, long j16) {
        String strB;
        SnsMethodCalculate.markStartTimeMs("jumpHalfStyleH5ForFinder", "com.tencent.mm.plugin.sns.ad.utils.AdLandingPageH5Jumper");
        if (TextUtils.isEmpty(n0Var.m()) || TextUtils.isEmpty(n0Var.c())) {
            strB = str;
        } else {
            strB = ka.b(str, "traceid=" + n0Var.m() + "&aid=" + n0Var.c());
        }
        String strN = n0Var.n();
        if (TextUtils.isEmpty(strN)) {
            strN = n0Var.o();
            m2.j("AdLandingPageH5Jumper", "jumpHalfEggCardH5, use orig_UxInfo:" + strN, null);
        } else {
            m2.j("AdLandingPageH5Jumper", "jumpHalfEggCardH5, use updated_UxInfo:" + strN, null);
        }
        String url = hr3.a.e(pw3.x0.b(strB, strN));
        m2.j("AdLandingPageH5Jumper", "jumpHalfStyleH5ForFinder, source=" + i16 + ", snsId=" + pw3.x0.t0(j16) + ", url=" + url, null);
        ((j00.p) ((s6) bv4.n0.c(s6.class))).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(url, "url");
        FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
        finderJumpInfo.setJumpinfo_type(2);
        Html5Info html5Info = new Html5Info();
        html5Info.setUrl(url);
        html5Info.setStyle(1);
        finderJumpInfo.setHtml5_info(html5Info);
        com.tencent.mm.plugin.finder.webview.t.a(context, url, new y42.l0(finderJumpInfo), null, new ep2.p(0, 0.75f, false, null, null, null, 61, null), 89, "", null);
        SnsMethodCalculate.markEndTimeMs("jumpHalfStyleH5ForFinder", "com.tencent.mm.plugin.sns.ad.utils.AdLandingPageH5Jumper");
    }
}
