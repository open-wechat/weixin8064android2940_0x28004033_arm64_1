package pw3;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.ArrayMap;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import b32.h1;
import com.tencent.mm.R;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppMarketHalfScreenHelper;
import com.tencent.mm.plugin.sns.ad.halfscreen.xml.AdGalleryOpenAppMarketHalfScreenHelper;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.ka;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.q2;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c2;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.v2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import nr3.q5;
import nr3.u4;
import qu3.f2;
import r53.i3;
import rg0.j1;
import wq4.mv5;
import wq4.q84;
import wq4.r50;
import wq4.s84;

/* loaded from: classes4.dex */
public abstract class l0 {
    public static HashSet A(SnsObject snsObject) {
        SnsMethodCalculate.markStartTimeMs("getCommentUsers", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        HashSet hashSet = new HashSet();
        if (snsObject == null) {
            SnsMethodCalculate.markEndTimeMs("getCommentUsers", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return hashSet;
        }
        Iterator<mv5> it = snsObject.CommentUserList.iterator();
        if (it != null) {
            while (it.hasNext()) {
                String str = it.next().f405204d;
                boolean z16 = x8.f182599a;
                if (str == null) {
                    str = "";
                }
                hashSet.add(str);
            }
        }
        SnsMethodCalculate.markEndTimeMs("getCommentUsers", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return hashSet;
    }

    public static HashSet B(HashSet hashSet, HashSet hashSet2) {
        SnsMethodCalculate.markStartTimeMs("getLikeCommentUsersUnion", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        HashSet hashSet3 = new HashSet();
        if (!bv3.b0.b(hashSet)) {
            hashSet3.addAll(hashSet);
        }
        if (!bv3.b0.b(hashSet2)) {
            hashSet3.addAll(hashSet2);
        }
        SnsMethodCalculate.markEndTimeMs("getLikeCommentUsersUnion", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return hashSet3;
    }

    public static HashSet C(SnsObject snsObject) {
        SnsMethodCalculate.markStartTimeMs("getLikeUsers", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        HashSet hashSet = new HashSet();
        if (snsObject == null) {
            SnsMethodCalculate.markEndTimeMs("getLikeUsers", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return hashSet;
        }
        Iterator<mv5> it = snsObject.LikeUserList.iterator();
        if (it != null) {
            while (it.hasNext()) {
                String str = it.next().f405204d;
                boolean z16 = x8.f182599a;
                if (str == null) {
                    str = "";
                }
                hashSet.add(str);
            }
        }
        SnsMethodCalculate.markEndTimeMs("getLikeUsers", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return hashSet;
    }

    public static float D(int i16) {
        SnsMethodCalculate.markStartTimeMs("getLimitedScaleFontSize", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        Context context = a3.f181960a;
        float f16 = is4.a.f(context, i16);
        SnsMethodCalculate.markStartTimeMs("getLimitedScaleSize", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        float f17 = is4.a.E(context) ? is4.a.l(context) ? 1.12f : 1.1f : 1.0f;
        SnsMethodCalculate.markEndTimeMs("getLimitedScaleSize", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        float f18 = f16 * f17;
        SnsMethodCalculate.markEndTimeMs("getLimitedScaleFontSize", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return f18;
    }

    public static int E(AdClickActionInfo adClickActionInfo) {
        SnsMethodCalculate.markStartTimeMs("getLogoType", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        if (adClickActionInfo == null) {
            SnsMethodCalculate.markEndTimeMs("getLogoType", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return 0;
        }
        int i16 = adClickActionInfo.f152821b;
        if (i16 == 4 || i16 == 28) {
            SnsMethodCalculate.markEndTimeMs("getLogoType", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return 1;
        }
        if (qu3.i0.a(adClickActionInfo)) {
            SnsMethodCalculate.markEndTimeMs("getLogoType", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return 2;
        }
        int i17 = adClickActionInfo.f152821b;
        if (i17 == 10 || i17 == 24 || i17 == 12) {
            SnsMethodCalculate.markEndTimeMs("getLogoType", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return 3;
        }
        SnsMethodCalculate.markEndTimeMs("getLogoType", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return 0;
    }

    public static String F(View view) {
        SnsMethodCalculate.markStartTimeMs("getPaddingStr", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        String str = "[" + view.getPaddingLeft() + "," + view.getPaddingTop() + "," + view.getPaddingRight() + "," + view.getPaddingBottom() + "]";
        SnsMethodCalculate.markEndTimeMs("getPaddingStr", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return str;
    }

    public static String G(String str) {
        SnsMethodCalculate.markStartTimeMs("getPid", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        if (x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("getPid", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return "";
        }
        try {
            String[] strArrSplit = str.split("\\|");
            if (strArrSplit.length >= 8) {
                String str2 = strArrSplit[7];
                String str3 = str2 != null ? str2 : "";
                SnsMethodCalculate.markEndTimeMs("getPid", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
                return str3;
            }
        } catch (Throwable th6) {
            m2.e("SnsAdUtil", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("getPid", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return "";
    }

    public static String H() {
        SnsMethodCalculate.markStartTimeMs("getTimelineSessionId", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        try {
            boolean z16 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            String strSa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).sa();
            m2.j("SnsAdUtil", "getTimelineSessionId=" + strSa + ", timeCost=" + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
            SnsMethodCalculate.markEndTimeMs("getTimelineSessionId", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return strSa;
        } catch (Throwable th6) {
            m2.e("SnsAdUtil", "getTimelineSessionId exp=" + th6, null);
            SnsMethodCalculate.markEndTimeMs("getTimelineSessionId", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return "";
        }
    }

    public static String I(String str) {
        SnsMethodCalculate.markStartTimeMs("getTraceId", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        if (x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("getTraceId", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return "";
        }
        try {
            String[] strArrSplit = str.split("\\|");
            if (strArrSplit.length >= 2) {
                String str2 = strArrSplit[1];
                String str3 = str2 != null ? str2 : "";
                SnsMethodCalculate.markEndTimeMs("getTraceId", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
                return str3;
            }
        } catch (Throwable th6) {
            m2.e("SnsAdUtil", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("getTraceId", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return "";
    }

    public static String J(String str) {
        SnsMethodCalculate.markStartTimeMs("getUxInfoFromAdInfoXml", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("getUxInfoFromAdInfoXml", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return "";
        }
        try {
            m2.j("SnsAdUtil", "getUxinfoFromAdInfoXml, xml=" + str, null);
            Map mapC = da.c(str, "ADInfo", null);
            if (mapC != null) {
                String str2 = (String) mapC.get(".ADInfo.uxInfo");
                boolean z16 = x8.f182599a;
                String str3 = str2 != null ? str2 : "";
                SnsMethodCalculate.markEndTimeMs("getUxInfoFromAdInfoXml", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
                return str3;
            }
        } catch (Throwable th6) {
            m2.e("SnsAdUtil", "getUxinfoFromAdInfoXml, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("getUxInfoFromAdInfoXml", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return "";
    }

    public static boolean K(Context context, SnsInfo snsInfo, ADInfo aDInfo, int i16, mt3.a1 a1Var, int i17, int i18) {
        SnsAdClick snsAdClick;
        SnsMethodCalculate.markStartTimeMs("handleAdClickDownloadAction", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        if (snsInfo == null || aDInfo == null) {
            SnsMethodCalculate.markEndTimeMs("handleAdClickDownloadAction", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return false;
        }
        try {
            snsAdClick = new SnsAdClick(i16, i16 == 0 ? 1 : 2, snsInfo.field_snsId, i17, 0);
            f(snsAdClick, a1Var, snsInfo, i17, i18);
        } catch (Throwable th6) {
            m2.e("SnsAdUtil", "handleAdClickDownloadAction, exp=" + th6.toString(), null);
        }
        if (g(context, snsInfo, aDInfo, i16, a1Var)) {
            m2.j("SnsAdUtil", "handleAdClickDownloadAction, checkOpenApp success", null);
            snsAdClick.f67324h = 34;
            x0.x0(snsAdClick);
            SnsMethodCalculate.markEndTimeMs("handleAdClickDownloadAction", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return true;
        }
        if (!t0(context, snsInfo, aDInfo, i16, 2)) {
            nr3.z.q(false, snsInfo, i16);
            SnsMethodCalculate.markEndTimeMs("handleAdClickDownloadAction", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return false;
        }
        m2.j("SnsAdUtil", "handleAdClickDownloadAction, tryProcessAdAppMarket success", null);
        snsAdClick.f67324h = 36;
        x0.x0(snsAdClick);
        SnsMethodCalculate.markEndTimeMs("handleAdClickDownloadAction", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return true;
    }

    public static boolean L(Context context, SnsInfo snsInfo, ADInfo aDInfo, int i16, mt3.a1 a1Var) {
        boolean z16;
        com.tencent.mm.plugin.sns.storage.h hVar;
        SnsMethodCalculate.markStartTimeMs("handleCardAdClickAction", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        if (snsInfo == null || aDInfo == null) {
            SnsMethodCalculate.markEndTimeMs("handleCardAdClickAction", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return false;
        }
        try {
        } catch (Throwable th6) {
            m2.e("SnsAdUtil", "handleAdClickAction, exp=" + th6.toString(), null);
        }
        if (g(context, snsInfo, aDInfo, i16, a1Var)) {
            m2.j("SnsAdUtil", "handleAdClickAction, checkOpenApp succ", null);
            SnsAdClick snsAdClick = new SnsAdClick(i16, i16 == 0 ? 1 : 2, snsInfo.field_snsId, 22, 34);
            e(snsAdClick, a1Var, snsInfo, 22);
            x0.x0(snsAdClick);
            SnsMethodCalculate.markEndTimeMs("handleCardAdClickAction", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return true;
        }
        if (t0(context, snsInfo, aDInfo, i16, 2)) {
            m2.j("SnsAdUtil", "handleAdClickAction, tryProcessAdAppMarket succ", null);
            SnsAdClick snsAdClick2 = new SnsAdClick(i16, i16 == 0 ? 1 : 2, snsInfo.field_snsId, 22, 36);
            e(snsAdClick2, a1Var, snsInfo, 22);
            x0.x0(snsAdClick2);
            SnsMethodCalculate.markEndTimeMs("handleCardAdClickAction", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return true;
        }
        nr3.z.q(false, snsInfo, i16);
        ADXml adXml = snsInfo.getAdXml();
        SnsMethodCalculate.markStartTimeMs("checkJumpScan", "com.tencent.mm.plugin.sns.ad.helper.ScanJumpHelper");
        if (adXml == null || (hVar = adXml.adScanJumpInfo) == null || aDInfo.adActionType != 8) {
            SnsMethodCalculate.markEndTimeMs("checkJumpScan", "com.tencent.mm.plugin.sns.ad.helper.ScanJumpHelper");
            z16 = false;
        } else {
            q5.a(context, hVar, aDInfo.uxInfo, 7);
            SnsMethodCalculate.markEndTimeMs("checkJumpScan", "com.tencent.mm.plugin.sns.ad.helper.ScanJumpHelper");
            z16 = true;
        }
        if (z16) {
            m2.j("SnsAdUtil", "handleAdClickAction, checkJumpScan succ", null);
            SnsAdClick snsAdClick3 = new SnsAdClick(i16, i16 == 0 ? 1 : 2, snsInfo.field_snsId, 22, 35);
            e(snsAdClick3, a1Var, snsInfo, 22);
            x0.x0(snsAdClick3);
            SnsMethodCalculate.markEndTimeMs("handleCardAdClickAction", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return true;
        }
        if (u4.a(context, snsInfo.getAdXml(), aDInfo, snsInfo.field_snsId, 3)) {
            SnsAdClick snsAdClick4 = new SnsAdClick(i16, i16 == 0 ? 1 : 2, snsInfo.field_snsId, 22, 37);
            e(snsAdClick4, a1Var, snsInfo, 22);
            x0.x0(snsAdClick4);
            SnsMethodCalculate.markEndTimeMs("handleCardAdClickAction", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("handleCardAdClickAction", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return false;
    }

    public static boolean M(SnsInfo snsInfo, mv5 mv5Var) {
        SnsMethodCalculate.markStartTimeMs("isAdBossFirstLike", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        boolean z16 = false;
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("isAdBossFirstLike", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return false;
        }
        if (mv5Var == null) {
            SnsMethodCalculate.markEndTimeMs("isAdBossFirstLike", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return false;
        }
        if (x8.K0(mv5Var.f405204d)) {
            SnsMethodCalculate.markEndTimeMs("isAdBossFirstLike", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return false;
        }
        if (snsInfo.isAd() && q2.g(mv5Var.f405217t, 128) && x8.D0(mv5Var.f405204d, snsInfo.getUserName())) {
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("isAdBossFirstLike", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return z16;
    }

    public static boolean N(SnsObject snsObject, String str) {
        boolean z16;
        boolean z17;
        SnsMethodCalculate.markStartTimeMs("isAdCommentOrLikedBySelf", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        try {
            Iterator<mv5> it = snsObject.CommentUserList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z16 = false;
                    break;
                }
                mv5 next = it.next();
                if (next != null && !x8.K0(next.f405204d) && next.f405204d.equals(str)) {
                    z16 = true;
                    break;
                }
            }
            Iterator<mv5> it5 = snsObject.LikeUserList.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    z17 = false;
                    break;
                }
                mv5 next2 = it5.next();
                if (next2 != null && !x8.K0(next2.f405204d) && next2.f405204d.equals(str)) {
                    z17 = true;
                    break;
                }
            }
            m2.j("SnsAdUtil", "isAdCommentOrLikedBySelf, snsId=" + x0.t0(snsObject.Id) + ", hasComment=" + z16 + ", hasLiked=" + z17, null);
            boolean z18 = z16 || z17;
            SnsMethodCalculate.markEndTimeMs("isAdCommentOrLikedBySelf", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return z18;
        } catch (Exception e16) {
            m2.e("SnsAdUtil", "isAdCommentOrLikedBySelf, exp=" + e16.toString(), null);
            SnsMethodCalculate.markEndTimeMs("isAdCommentOrLikedBySelf", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return false;
        }
    }

    public static boolean O(SnsInfo snsInfo, SnsInfo snsInfo2) {
        SnsMethodCalculate.markStartTimeMs("isAdEquals", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        if (snsInfo == snsInfo2) {
            SnsMethodCalculate.markEndTimeMs("isAdEquals", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return true;
        }
        boolean z16 = (snsInfo != null ? snsInfo.field_snsId : 0L) == (snsInfo2 != null ? snsInfo2.field_snsId : 0L);
        SnsMethodCalculate.markEndTimeMs("isAdEquals", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return z16;
    }

    public static boolean P(String str) {
        SnsMethodCalculate.markStartTimeMs("isAdUsePreferedInfo", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        boolean z16 = !TextUtils.isEmpty(str) && str.contains("<usePreferedInfo>1</usePreferedInfo>");
        SnsMethodCalculate.markEndTimeMs("isAdUsePreferedInfo", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return z16;
    }

    public static boolean Q(int i16) {
        SnsMethodCalculate.markStartTimeMs("isAdVideo", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        boolean z16 = i16 == 5 || i16 == 15;
        SnsMethodCalculate.markEndTimeMs("isAdVideo", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return z16;
    }

    public static boolean R(SnsInfo snsInfo) {
        r50 r50Var;
        SnsMethodCalculate.markStartTimeMs("isAdVideo", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("isAdVideo", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return false;
        }
        TimeLineObject timeLine = snsInfo.getTimeLine();
        if (timeLine == null || (r50Var = timeLine.ContentObj) == null) {
            SnsMethodCalculate.markEndTimeMs("isAdVideo", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return false;
        }
        boolean zQ = Q(r50Var.f408747e);
        SnsMethodCalculate.markEndTimeMs("isAdVideo", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return zQ;
    }

    public static boolean S(Context context) {
        SnsMethodCalculate.markStartTimeMs("isAdapterElder", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        if (context != null) {
            boolean z16 = is4.a.q(context) > 1.1f;
            SnsMethodCalculate.markEndTimeMs("isAdapterElder", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return z16;
        }
        m2.s("SnsAdUtil", "isAdapterElder() called with: context = [" + context + "]", null);
        SnsMethodCalculate.markEndTimeMs("isAdapterElder", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return false;
    }

    public static boolean T(Context context) {
        SnsMethodCalculate.markStartTimeMs("isAdapterElderSuper", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        if (context != null) {
            boolean z16 = is4.a.q(context) > 1.12f;
            SnsMethodCalculate.markEndTimeMs("isAdapterElderSuper", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return z16;
        }
        m2.s("SnsAdUtil", "isAdapterElderSuper() called with: context = [" + context + "]", null);
        SnsMethodCalculate.markEndTimeMs("isAdapterElderSuper", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return false;
    }

    public static boolean U(Activity activity) {
        SnsMethodCalculate.markStartTimeMs("isDarkStatusBar", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        try {
            if (activity == null) {
                boolean zC = oj.C();
                SnsMethodCalculate.markEndTimeMs("isDarkStatusBar", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
                return zC;
            }
            if ((activity.getWindow().getDecorView().getSystemUiVisibility() & 8192) != 0) {
                SnsMethodCalculate.markEndTimeMs("isDarkStatusBar", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
                return false;
            }
            SnsMethodCalculate.markEndTimeMs("isDarkStatusBar", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return true;
        } catch (Exception e16) {
            m2.e("SnsAdUtil", "isDarkStatusBar, exp=" + e16, null);
            SnsMethodCalculate.markEndTimeMs("isDarkStatusBar", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return false;
        }
    }

    public static boolean V() {
        SnsMethodCalculate.markStartTimeMs("isDebugEnv", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        boolean z16 = vs4.c.a();
        SnsMethodCalculate.markEndTimeMs("isDebugEnv", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return z16;
    }

    public static boolean W() {
        SnsMethodCalculate.markStartTimeMs("isDebugerEnv", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        boolean z16 = v9.f182561c || vs4.c.a();
        SnsMethodCalculate.markEndTimeMs("isDebugerEnv", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return z16;
    }

    public static boolean X(String str) {
        SnsMethodCalculate.markStartTimeMs("isForbidUpdateContact", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        boolean z16 = !TextUtils.isEmpty(str) && str.contains("<forbidUpdateContact>1</forbidUpdateContact>");
        SnsMethodCalculate.markEndTimeMs("isForbidUpdateContact", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return z16;
    }

    public static boolean Y(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("isPreviewAd", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        SnsMethodCalculate.markStartTimeMs("isAd", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        boolean z16 = snsInfo != null && snsInfo.isAd();
        SnsMethodCalculate.markEndTimeMs("isAd", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        if (!z16) {
            SnsMethodCalculate.markEndTimeMs("isPreviewAd", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return false;
        }
        ADXml adXml = snsInfo.getAdXml();
        if (adXml == null) {
            SnsMethodCalculate.markEndTimeMs("isPreviewAd", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return false;
        }
        boolean z17 = adXml.previewFlag == 1;
        SnsMethodCalculate.markEndTimeMs("isPreviewAd", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return z17;
    }

    public static boolean Z() {
        SnsMethodCalculate.markStartTimeMs("isReportAppInstallStatus", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        try {
            boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_ad_report_app_install_status, 1) > 0;
            SnsMethodCalculate.markEndTimeMs("isReportAppInstallStatus", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return z16;
        } catch (Throwable th6) {
            m2.e("SnsAdUtil", "isReportAppInstallStatus, exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("isReportAppInstallStatus", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return true;
        }
    }

    public static void a(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("adChannelCgiReport", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        try {
            if (a3.q()) {
                vx3.i iVar = new vx3.i(str, str2);
                j1.i();
                j1.n().f345592b.g(iVar);
                m2.j("SnsAdUtil", "adChannelCgiReport, main, channel=" + str + ", content=" + str2, null);
            } else if (a3.v()) {
                AdLandingPagesProxy.getInstance().onAdLandingPageClick(str, str2);
                m2.j("SnsAdUtil", "adChannelCgiReport, tools, channel=" + str + ", content=" + str2, null);
            } else {
                AdLandingPagesProxy.getInstance().onAdLandingPageClick(str, str2);
                m2.j("SnsAdUtil", "adChannelCgiReport, other process, channel=" + str + ", content=" + str2, null);
            }
        } catch (Throwable th6) {
            m2.e("SnsAdUtil", "adChannelCgiReport, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("adChannelCgiReport", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
    }

    public static boolean a0() {
        SnsMethodCalculate.markStartTimeMs("isStrictDebugEnv", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        SnsMethodCalculate.markEndTimeMs("isStrictDebugEnv", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return false;
    }

    public static float b(Context context, TextView textView, float f16, float f17) {
        SnsMethodCalculate.markStartTimeMs("adjustAutoTextSize", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        if (context == null || textView == null) {
            m2.e("SnsAdUtil", "adjustAutoTextSize, but context or textView is null", null);
            SnsMethodCalculate.markEndTimeMs("adjustAutoTextSize", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return 0.0f;
        }
        m2.j("SnsAdUtil", "adjustAutoTextSize, tryMaxSizePx is " + f16 + ", availableWidth is " + f17, null);
        if (f16 <= 0.0f || f17 <= 0.0f) {
            SnsMethodCalculate.markEndTimeMs("adjustAutoTextSize", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return 0.0f;
        }
        Paint paint = new Paint();
        paint.set(textView.getPaint());
        paint.setTextSize(f16);
        int iB = is4.a.b(context, 1);
        String string = textView.getText().toString();
        if (x8.K0(string)) {
            m2.s("SnsAdUtil", "adjustAutoTextSize, text is null or empty", null);
            SnsMethodCalculate.markEndTimeMs("adjustAutoTextSize", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return 0.0f;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (true) {
            float f18 = iB;
            if (f16 <= f18 || paint.measureText(string) <= f17) {
                break;
            }
            f16 -= 1.0f;
            if (f16 <= f18) {
                paint.setTextSize(f18);
                f16 = f18;
                break;
            }
            paint.setTextSize(f16);
        }
        m2.j("SnsAdUtil", "adjustAutoTextSize, costTime is " + (System.currentTimeMillis() - jCurrentTimeMillis) + ", trySize is " + f16, null);
        textView.setTextSize(0, f16);
        float fMeasureText = paint.measureText(string);
        SnsMethodCalculate.markEndTimeMs("adjustAutoTextSize", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return fMeasureText;
    }

    public static boolean b0(TimeLineObject timeLineObject) {
        r50 r50Var;
        LinkedList linkedList;
        q84 q84Var;
        s84 s84Var;
        SnsMethodCalculate.markStartTimeMs("isVerticalVideo", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        if (timeLineObject != null && (r50Var = timeLineObject.ContentObj) != null && (linkedList = r50Var.f408750h) != null && linkedList.size() > 0 && (q84Var = (q84) timeLineObject.ContentObj.f408750h.get(0)) != null && (s84Var = q84Var.f408109p) != null) {
            float f16 = s84Var.f409681d;
            if (f16 > 0.0f) {
                float f17 = s84Var.f409682e;
                if (f17 > 0.0f) {
                    boolean z16 = ((int) f17) > ((int) f16);
                    SnsMethodCalculate.markEndTimeMs("isVerticalVideo", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
                    return z16;
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("isVerticalVideo", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return false;
    }

    public static String c(String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("appendClickTimeToWeAppPath", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        try {
            if (!x8.K0(str) && z16) {
                str = mx3.z0.c(str, String.format("gdt_clicktime=%s", Long.valueOf(System.currentTimeMillis())));
            }
        } catch (Throwable th6) {
            m2.e("SnsAdUtil", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("appendClickTimeToWeAppPath", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return str;
    }

    public static void c0(TextView textView, float f16) {
        float f17;
        int i16;
        int i17;
        SnsMethodCalculate.markStartTimeMs("justifyString", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        ColorDrawable colorDrawable = new ColorDrawable(16777215);
        ColorDrawable colorDrawable2 = new ColorDrawable(16777215);
        SpannableString spannableString = new SpannableString(" ");
        SpannableString spannableString2 = new SpannableString(" ");
        String string = textView.getText().toString();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (TextUtils.isEmpty(string)) {
            SnsMethodCalculate.markEndTimeMs("justifyString", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("getRealTextSize", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        if (TextUtils.isEmpty(string)) {
            SnsMethodCalculate.markEndTimeMs("getRealTextSize", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            f17 = 0.0f;
        } else {
            float fMeasureText = textView.getPaint().measureText(string.trim());
            SnsMethodCalculate.markEndTimeMs("getRealTextSize", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            f17 = fMeasureText;
        }
        if (f17 >= f16) {
            SnsMethodCalculate.markEndTimeMs("justifyString", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return;
        }
        char[] charArray = string.trim().toCharArray();
        int length = charArray.length;
        int i18 = 1;
        if (length <= 1) {
            SnsMethodCalculate.markEndTimeMs("justifyString", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return;
        }
        int i19 = length - 1;
        int i26 = (int) ((f16 - f17) / i19);
        int i27 = ((int) f16) - ((i26 * i19) + ((int) f17));
        int i28 = 0;
        while (i28 < length) {
            spannableStringBuilder.append(charArray[i28]);
            if (i28 == i19) {
                i16 = i27;
                i17 = i18;
            } else if (i28 == 0) {
                colorDrawable2.setBounds(0, 0, i27 + i26, 0);
                i16 = i27;
                i17 = 1;
                spannableString2.setSpan(new ImageSpan(colorDrawable2), 0, 1, 17);
                spannableStringBuilder.append((CharSequence) spannableString2);
            } else {
                i16 = i27;
                i17 = i18;
                colorDrawable.setBounds(0, 0, i26, 0);
                spannableString.setSpan(new ImageSpan(colorDrawable), 0, i17, 17);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            i28++;
            i18 = i17;
            i27 = i16;
        }
        textView.setText(spannableStringBuilder);
        SnsMethodCalculate.markEndTimeMs("justifyString", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
    }

    public static String d(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("appendParamsToLocalId", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        if (x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("appendParamsToLocalId", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return "";
        }
        if (x8.K0(str2)) {
            SnsMethodCalculate.markEndTimeMs("appendParamsToLocalId", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return str;
        }
        String str3 = str2 + str;
        SnsMethodCalculate.markEndTimeMs("appendParamsToLocalId", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return str3;
    }

    public static void d0(long j16, String str, String str2, int i16) {
        SnsMethodCalculate.markStartTimeMs("openAdCanvasById", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        SnsMethodCalculate.markStartTimeMs("openAdCanvasById", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        cw3.p0 p0Var = new cw3.p0();
        p0Var.f206605f = str2;
        p0Var.f206604e = i16;
        e0(null, j16, str, p0Var);
        SnsMethodCalculate.markEndTimeMs("openAdCanvasById", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        SnsMethodCalculate.markEndTimeMs("openAdCanvasById", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
    }

    public static void e(SnsAdClick snsAdClick, mt3.a1 a1Var, SnsInfo snsInfo, int i16) {
        SnsMethodCalculate.markStartTimeMs("appendSnsAdClickParams", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        f(snsAdClick, a1Var, snsInfo, i16, 0);
        SnsMethodCalculate.markEndTimeMs("appendSnsAdClickParams", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
    }

    public static void e0(Context context, long j16, String str, cw3.p0 p0Var) {
        Context context2;
        SnsMethodCalculate.markStartTimeMs("openAdCanvasById", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        if (context == null) {
            try {
                m2.j("SnsAdUtil", "openAdCanvasById, use MMApplicationContext", null);
                context2 = a3.f181960a;
            } catch (Throwable th6) {
                m2.e("SnsAdUtil", "openAdCanvasById, canvasId=" + j16 + ", exp=" + th6.toString(), null);
            }
        } else {
            context2 = context;
        }
        Intent intent = new Intent();
        intent.putExtra("sns_landing_pages_pageid", j16);
        intent.putExtra("sns_landing_pages_need_enter_and_exit_animation", false);
        int i16 = p0Var != null ? p0Var.f206604e : 0;
        intent.putExtra("sns_landing_pages_ad_info", f2.a(str, i16));
        intent.putExtra("sns_landig_pages_from_source", i16);
        if (p0Var != null) {
            intent.putExtra("sns_landing_page_half_screen_mode", p0Var.f206600a);
            intent.putExtra("sns_landing_page_is_preview_page_fullscreen", p0Var.f206613n);
            if (p0Var.f206600a) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1898, 6);
                rs3.i.d(true);
                intent.putExtra("sns_landing_page_half_screen_height", p0Var.f206602c);
                intent.putExtra("sns_landing_page_half_screen_forbid_slide_top", p0Var.f206603d);
                intent.putExtra("sns_landing_page_open_from_half_screen_mode", p0Var.f206601b);
            }
            if (!TextUtils.isEmpty(p0Var.f206605f)) {
                intent.putExtra("sns_landing_pages_extra_param", p0Var.f206605f);
            }
            if (!TextUtils.isEmpty(p0Var.f206606g)) {
                intent.putExtra("sns_landing_page_canvas_dynamicinfo", p0Var.f206606g);
            }
            if (p0Var.f206607h) {
                intent.putExtra("sns_landing_is_native_sight_ad", true);
            }
            int i17 = p0Var.f206608i;
            if (i17 > 0) {
                intent.putExtra("sns_landing_pages_no_store", i17);
            }
            int i18 = p0Var.f206609j;
            if (i18 > 0) {
                intent.putExtra("sns_landing_pages_from_outer_index", i18);
            }
            long j17 = p0Var.f206611l;
            if (j17 > 0) {
                intent.putExtra("sns_landing_page_sight_video_seek_time", j17);
            }
            int i19 = p0Var.f206612m;
            if (i19 > 0) {
                intent.putExtra("sns_landing_page_is_direct_download", i19);
            }
            if (pt3.a.c(i16)) {
                intent.putExtra("sns_landing_pages_forbid_back_to_biz_app", p0Var.f206610k);
            }
        } else {
            m2.e("SnsAdUtil", "openAdCanvasById, bundle==null", null);
        }
        m2.j("SnsAdUtil", "openAdCanvasById, canvasId=" + j16 + ", bundle=" + p0Var, null);
        oq4.l.j(context2, "sns", ".ui.SnsAdNativeLandingPagesPreviewUI", intent, null);
        SnsMethodCalculate.markEndTimeMs("openAdCanvasById", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
    }

    public static void f(SnsAdClick snsAdClick, mt3.a1 a1Var, SnsInfo snsInfo, int i16, int i17) {
        long j16;
        SnsMethodCalculate.markStartTimeMs("appendSnsAdClickParams", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        long jI = 0;
        if (a1Var == null) {
            j16 = 0;
        } else {
            try {
                j16 = a1Var.j(snsInfo.getLocalid(), i16);
            } catch (Exception e16) {
                m2.e("SnsAdUtil", "appendSnsAdClickParams exp=" + e16.toString() + ", clockPos=" + i16, null);
            }
        }
        snsAdClick.f67331r = j16;
        if (a1Var != null) {
            jI = a1Var.i(snsInfo.field_snsId);
        }
        snsAdClick.f67332s = jI;
        snsAdClick.f67333t = i17;
        SnsMethodCalculate.markEndTimeMs("appendSnsAdClickParams", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean f0(android.content.Context r29, java.lang.String r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, int r34, mt3.o0 r35) {
        /*
            Method dump skipped, instructions count: 533
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pw3.l0.f0(android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, mt3.o0):boolean");
    }

    public static boolean g(Context context, SnsInfo snsInfo, ADInfo aDInfo, int i16, mt3.a1 a1Var) {
        SnsMethodCalculate.markStartTimeMs("checkOpenApp", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        if (snsInfo != null && aDInfo != null) {
            try {
                com.tencent.mm.plugin.sns.storage.a aVar = aDInfo.actionExtAppJump;
                if (aVar != null) {
                    if (zc1.b.b(context, aVar.f156191b)) {
                        m2.j("SnsAdUtil", "checkOpenApp isInstalled=true, " + aDInfo.actionExtAppJump.toString(), null);
                        mt3.o0 o0Var = new mt3.o0(String.valueOf(snsInfo.field_snsId), aDInfo.uxInfo, snsInfo.getAdXml() != null ? snsInfo.getAdXml().adExtInfo : "", 2, aDInfo.aid, aDInfo.traceid, aDInfo.pId);
                        nr3.z.q(true, snsInfo, i16);
                        com.tencent.mm.plugin.sns.storage.a aVar2 = aDInfo.actionExtAppJump;
                        if (f0(context, aVar2.f156190a, aVar2.f156191b, aVar2.f156193d, aVar2.f156192c, 0, o0Var)) {
                            SnsMethodCalculate.markEndTimeMs("checkOpenApp", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
                            return true;
                        }
                        m2.e("SnsAdUtil", "checkOpenApp failed, " + aDInfo.actionExtAppJump.toString(), null);
                        com.tencent.mm.plugin.sns.storage.a aVar3 = aDInfo.actionExtAppJump;
                        nr3.k.b(aVar3.f156191b, aVar3.f156192c);
                    } else {
                        m2.e("SnsAdUtil", "checkOpenApp isInstalled=false, " + aDInfo.actionExtAppJump.toString(), null);
                        com.tencent.mm.plugin.sns.storage.a aVar4 = aDInfo.actionExtAppJump;
                        nr3.k.b(aVar4.f156191b, aVar4.f156192c);
                    }
                }
            } catch (Throwable th6) {
                m2.e("SnsAdUtil", "checkOpenApp exp=" + th6.toString(), null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkOpenApp", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return false;
    }

    public static void g0(Context context, View view, SnsInfo snsInfo, int i16, Intent intent) {
        int height;
        int width;
        SnsMethodCalculate.markStartTimeMs("openEggLandingPage", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        try {
            m2.j("SnsAdUtil", "openGestureLandingPage, source=" + i16 + ", snsId=" + snsInfo.field_snsId, null);
            int[] iArr = new int[2];
            if (view != null) {
                view.getLocationInWindow(iArr);
                width = view.getWidth();
                height = view.getHeight();
            } else {
                height = 0;
                width = 0;
            }
            Intent intent2 = new Intent();
            intent2.putExtra("img_gallery_left", iArr[0]);
            intent2.putExtra("img_gallery_top", iArr[1]);
            intent2.putExtra("img_gallery_width", width);
            intent2.putExtra("img_gallery_height", height);
            intent2.putExtra("sns_landing_pages_share_sns_id", snsInfo.getSnsId());
            intent2.putExtra("sns_landing_pages_rawSnsId", snsInfo.getTimeLine().Id);
            intent2.putExtra("sns_landing_pages_ux_info", snsInfo.getUxinfo());
            if (intent != null) {
                intent2.putExtras(intent);
            }
            String gestureCanvasInfo = snsInfo.getAdXml().getGestureCanvasInfo();
            if (!mx3.z0.v(gestureCanvasInfo, "adCanvasInfo")) {
                m2.e("SnsAdUtil", "openEggLandingPage, invalid adFullCardGestureCanvasInfo", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1612, 118);
                if (!snsInfo.getAdXml().isLandingPagesAd()) {
                    m2.e("SnsAdUtil", "openEggLandingPage, is not landingpageAd", null);
                    SnsMethodCalculate.markEndTimeMs("openEggLandingPage", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
                    return;
                } else {
                    gestureCanvasInfo = snsInfo.getAdXml().xml.replaceAll("(?s)<adFullCardGestureCanvasInfo[^>]*>.*?</adFullCardGestureCanvasInfo>", "");
                    if (!mx3.z0.v(gestureCanvasInfo, "adCanvasInfo")) {
                        m2.e("SnsAdUtil", "openEggLandingPage, invalid adCanvasInfo too", null);
                        SnsMethodCalculate.markEndTimeMs("openEggLandingPage", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
                        return;
                    }
                }
            }
            intent2.putExtra("sns_landing_page_is_interactive_canvas", true);
            intent2.putExtra("sns_landing_pages_xml", gestureCanvasInfo);
            fs3.g.b(context, intent2, gestureCanvasInfo);
            intent2.putExtra("sns_landig_pages_from_source", i16);
            intent2.putExtra("sns_landing_pages_xml_prefix", gl.m.COL_ADXML);
            if (!snsInfo.getAdXml().forbiddenCustomAnimation) {
                intent2.putExtra("sns_landing_pages_need_enter_and_exit_animation", true);
            }
            intent2.putExtra("sns_landing_is_native_sight_ad", true);
            intent2.putExtra("sns_landing_page_start_time", System.currentTimeMillis());
            if (snsInfo.isTwistAd()) {
                intent2.putExtra("sns_landing_page_is_gesture_twist_ad", true);
            } else if (snsInfo.isShakeAd()) {
                intent2.putExtra("sns_landing_page_is_gesture_shake_ad", true);
            } else if (snsInfo.isLongPressGestureAd()) {
                if (snsInfo.getAdXml().adFullCardInfo.gestureClickActionInfo != null) {
                    intent2.putExtra("sns_landing_page_is_longpress_ad", false);
                } else {
                    intent2.putExtra("sns_landing_page_is_longpress_ad", true);
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent2);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/sns/data/SnsAdUtil", "openEggLandingPage", "(Landroid/content/Context;Landroid/view/View;Lcom/tencent/mm/plugin/sns/storage/SnsInfo;ILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/sns/data/SnsAdUtil", "openEggLandingPage", "(Landroid/content/Context;Landroid/view/View;Lcom/tencent/mm/plugin/sns/storage/SnsInfo;ILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            if (context instanceof Activity) {
                ((Activity) context).overridePendingTransition(0, 0);
            }
        } catch (Exception e16) {
            m2.e("SnsAdUtil", "openGestureLandingPage, exp=" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("openEggLandingPage", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
    }

    public static boolean h(SnsInfo snsInfo, ADInfo aDInfo, AdClickActionInfo adClickActionInfo, int i16) {
        SnsMethodCalculate.markStartTimeMs("checkTryProcessAdAppMarket", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        if (snsInfo == null || aDInfo == null || adClickActionInfo == null) {
            m2.e("SnsAdUtil", "checkTryProcessAdAppMarket, input param is wrong", null);
            SnsMethodCalculate.markEndTimeMs("checkTryProcessAdAppMarket", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return false;
        }
        com.tencent.mm.plugin.sns.storage.a aVar = aDInfo.actionExtAppJump;
        String strL = aVar != null ? aVar.f156191b : "";
        if (TextUtils.isEmpty(strL)) {
            strL = adClickActionInfo.B;
        }
        ADXml adXml = snsInfo.getAdXml();
        if (adXml == null || adXml.toAdMarket != 1) {
            SnsMethodCalculate.markEndTimeMs("checkTryProcessAdAppMarket", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return false;
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.y(1958, 8);
        String str = adXml.adExtInfo;
        Intent intent = adXml.appMarketIntent;
        if (TextUtils.isEmpty(strL) && intent != null) {
            strL = c2.l(intent, "target_app_id");
        }
        if (strL == null) {
            m2.e("SnsAdUtil", "checkTryProcessAdAppMarket, the target package is empty!", null);
            SnsMethodCalculate.markEndTimeMs("checkTryProcessAdAppMarket", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return false;
        }
        if (qw3.a.f(intent)) {
            s0(String.valueOf(snsInfo.field_snsId), aDInfo.uxInfo, str, 4, "0");
        } else {
            s0(String.valueOf(snsInfo.field_snsId), aDInfo.uxInfo, str, 4, "1");
        }
        if (!qw3.a.e(intent)) {
            s0(String.valueOf(snsInfo.field_snsId), aDInfo.uxInfo, str, 1, "1");
            SnsMethodCalculate.markEndTimeMs("checkTryProcessAdAppMarket", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return false;
        }
        s0(String.valueOf(snsInfo.field_snsId), aDInfo.uxInfo, str, 1, "0");
        nr3.z.q(false, snsInfo, i16);
        g0Var.y(1958, 9);
        SnsMethodCalculate.markEndTimeMs("checkTryProcessAdAppMarket", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return true;
    }

    public static String h0(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("parseColor", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                str = String.format("#%02x%s", Integer.valueOf((int) (x8.A1(str2) * 255.0d)), str.substring(1));
            }
        } catch (Exception e16) {
            m2.e("SnsAdUtil", "parseColor exp=" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("parseColor", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return str;
    }

    public static boolean i(String str, Intent intent, String str2, String str3) {
        SnsMethodCalculate.markStartTimeMs("checkTryProcessAdAppMarket", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        if (intent == null) {
            m2.e("SnsAdUtil", "checkTryProcessAdAppMarket, intent is null", null);
            SnsMethodCalculate.markEndTimeMs("checkTryProcessAdAppMarket", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            str = c2.l(intent, "target_app_id");
        }
        if (str == null) {
            m2.e("SnsAdUtil", "checkTryProcessAdAppMarket, the target package is empty!", null);
            SnsMethodCalculate.markEndTimeMs("checkTryProcessAdAppMarket", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return false;
        }
        if (qw3.a.f(intent)) {
            s0("", str2, str3, 4, "0");
        } else {
            s0("", str2, str3, 4, "1");
        }
        if (qw3.a.e(intent)) {
            s0("", str2, str3, 1, "0");
            SnsMethodCalculate.markEndTimeMs("checkTryProcessAdAppMarket", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return true;
        }
        s0("", str2, str3, 1, "1");
        SnsMethodCalculate.markEndTimeMs("checkTryProcessAdAppMarket", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return false;
    }

    public static boolean i0(Context context, SnsInfo snsInfo, ADInfo aDInfo, AdClickActionInfo adClickActionInfo, int i16, int i17, mt3.o0 o0Var) {
        SnsMethodCalculate.markStartTimeMs("processAdAppMarket", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        try {
            boolean zH = h(snsInfo, aDInfo, adClickActionInfo, i16);
            if (zH) {
                String str = snsInfo.getAdXml().adExtInfo;
                Intent intent = snsInfo.getAdXml().appMarketIntent;
                com.tencent.mm.plugin.sns.storage.a aVar = aDInfo.actionExtAppJump;
                String strL = aVar != null ? aVar.f156191b : "";
                if (TextUtils.isEmpty(strL)) {
                    strL = adClickActionInfo.B;
                }
                if (TextUtils.isEmpty(strL) && intent != null) {
                    strL = c2.l(intent, "target_app_id");
                }
                String str2 = strL;
                mr3.i iVar = adClickActionInfo.I;
                if (iVar == null || x8.N0(iVar.a(), adClickActionInfo.I.b(), adClickActionInfo.I.c())) {
                    nr3.z.g(new c(aDInfo.uxInfo, str, aDInfo.aid, aDInfo.traceid, aDInfo.pId), 1);
                    q0(context, intent, str2, String.valueOf(snsInfo.field_snsId), aDInfo.uxInfo, str, i17 == 1 ? 2 : 0, snsInfo, i16, o0Var);
                } else {
                    jr3.b bVarA = jr3.b.a(adClickActionInfo);
                    if (bVarA != null) {
                        if (o0Var != null) {
                            o0Var.f306774j = 106;
                        }
                        SnsMethodCalculate.markStartTimeMs("setExtraParams", "com.tencent.mm.plugin.sns.ad.halfscreen.params.AdOpenAppParams");
                        bVarA.f283248f = o0Var;
                        SnsMethodCalculate.markEndTimeMs("setExtraParams", "com.tencent.mm.plugin.sns.ad.halfscreen.params.AdOpenAppParams");
                        AdGalleryOpenAppMarketHalfScreenHelper adGalleryOpenAppMarketHalfScreenHelper = new AdGalleryOpenAppMarketHalfScreenHelper(context);
                        i0 i0Var = new i0(context, intent, str2, snsInfo, aDInfo, str, i16, o0Var);
                        SnsMethodCalculate.markStartTimeMs("showBottomSheet", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.AdGalleryOpenAppMarketHalfScreenHelper");
                        adGalleryOpenAppMarketHalfScreenHelper.f152939x = i0Var;
                        adGalleryOpenAppMarketHalfScreenHelper.f152940y = false;
                        adGalleryOpenAppMarketHalfScreenHelper.u(bVarA);
                        SnsMethodCalculate.markEndTimeMs("showBottomSheet", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.AdGalleryOpenAppMarketHalfScreenHelper");
                    }
                }
            }
            SnsMethodCalculate.markEndTimeMs("processAdAppMarket", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return zH;
        } catch (Throwable unused) {
            m2.s("SnsAdUtil", "processAdAppMarket has something wrong", null);
            SnsMethodCalculate.markEndTimeMs("processAdAppMarket", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return false;
        }
    }

    public static String j(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("clearParamsToLocalId", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        m2.j("ParamsToLocalId", "clearParamsToLocalId, localIdAppendParams = " + str, null);
        if (x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("clearParamsToLocalId", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return "";
        }
        if (x8.K0(str2) || !str.contains(str2)) {
            SnsMethodCalculate.markEndTimeMs("clearParamsToLocalId", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return str;
        }
        int iIndexOf = str.indexOf(str2);
        if (iIndexOf <= -1) {
            SnsMethodCalculate.markEndTimeMs("clearParamsToLocalId", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return str;
        }
        try {
            str = str.substring(0, iIndexOf) + str.substring(iIndexOf + str2.length());
        } catch (Exception e16) {
            m2.e("ParamsToLocalId", "clearParamsToLocalId, " + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("clearParamsToLocalId", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return str;
    }

    public static void j0(Context context, Intent intent, int i16, jr3.b bVar, h1 h1Var) {
        String str;
        String str2;
        mt3.o0 o0Var;
        String str3;
        SnsMethodCalculate.markStartTimeMs("processFinderHalfScreenAdAppMarket", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        try {
        } catch (Throwable unused) {
            m2.s("SnsAdUtil", "processAdAppMarket has something wrong", null);
        }
        if (context == null || intent == null || h1Var == null) {
            m2.j("SnsAdUtil", "context or intent or halfScreenListener is null", null);
            SnsMethodCalculate.markEndTimeMs("processFinderHalfScreenAdAppMarket", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return;
        }
        String strL = "";
        if (bVar != null) {
            SnsMethodCalculate.markStartTimeMs("getPackageName", "com.tencent.mm.plugin.sns.ad.halfscreen.params.AdOpenAppParams");
            String str4 = bVar.f283245c;
            SnsMethodCalculate.markEndTimeMs("getPackageName", "com.tencent.mm.plugin.sns.ad.halfscreen.params.AdOpenAppParams");
            mt3.o0 o0VarD = bVar.d();
            if (o0VarD != null) {
                o0VarD.f306774j = 106;
                strL = o0VarD.f306766b;
                str3 = o0VarD.f306767c;
            } else {
                str3 = "";
            }
            o0Var = o0VarD;
            String str5 = str3;
            str = strL;
            strL = str4;
            str2 = str5;
        } else {
            str = "";
            str2 = str;
            o0Var = null;
        }
        if (TextUtils.isEmpty(strL)) {
            strL = c2.l(intent, "target_app_id");
        }
        AdFinderOpenAppMarketHalfScreenHelper adFinderOpenAppMarketHalfScreenHelper = new AdFinderOpenAppMarketHalfScreenHelper(context);
        j0 j0Var = new j0(context, intent, strL, str, str2, i16, o0Var);
        SnsMethodCalculate.markStartTimeMs("showOpenAppHalfScreen", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppMarketHalfScreenHelper");
        adFinderOpenAppMarketHalfScreenHelper.f152911s = j0Var;
        adFinderOpenAppMarketHalfScreenHelper.f152912t = false;
        adFinderOpenAppMarketHalfScreenHelper.r(bVar, h1Var);
        SnsMethodCalculate.markEndTimeMs("showOpenAppHalfScreen", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppMarketHalfScreenHelper");
        SnsMethodCalculate.markEndTimeMs("processFinderHalfScreenAdAppMarket", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
    }

    public static void k(Activity activity) {
        SnsMethodCalculate.markStartTimeMs("convertActivityToTranslucent", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        try {
            m2.j("SnsAdUtil", "convertActivityToTranslucent:" + activity, null);
            if (activity != null) {
                tw4.f.c(activity, null);
            }
        } catch (Throwable th6) {
            m2.e("SnsAdUtil", "convertActivityToTranslucent, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("convertActivityToTranslucent", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x000e A[PHI: r3
  0x000e: PHI (r3v2 int) = (r3v1 int), (r3v0 int) binds: [B:31:0x0013, B:27:0x000c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void k0(int r4, int r5) {
        /*
            java.lang.String r0 = "reportAdFinderTopicImageDownload"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.data.SnsAdUtil"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            r2 = 2
            r3 = 1
            if (r4 != r3) goto L10
            if (r5 != 0) goto L21
        Le:
            r2 = r3
            goto L21
        L10:
            r3 = 3
            if (r4 != r2) goto L18
            if (r5 != 0) goto L16
            goto Le
        L16:
            r2 = 4
            goto L21
        L18:
            if (r4 != r3) goto L20
            if (r5 != 0) goto L1e
            r2 = 5
            goto L21
        L1e:
            r2 = 6
            goto L21
        L20:
            r2 = 0
        L21:
            if (r2 == 0) goto L2a
            com.tencent.mm.plugin.report.service.g0 r4 = com.tencent.mm.plugin.report.service.g0.INSTANCE     // Catch: java.lang.Throwable -> L2a
            r5 = 1606(0x646, float:2.25E-42)
            r4.y(r5, r2)     // Catch: java.lang.Throwable -> L2a
        L2a:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: pw3.l0.k0(int, int):void");
    }

    public static String l(String str) {
        SnsMethodCalculate.markStartTimeMs("convertSnsId", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        try {
            String strT0 = x0.t0(u0(str));
            SnsMethodCalculate.markEndTimeMs("convertSnsId", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return strT0;
        } catch (Throwable unused) {
            SnsMethodCalculate.markEndTimeMs("convertSnsId", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return "";
        }
    }

    public static int l0(iw1.b0 b0Var, int i16) {
        SnsMethodCalculate.markStartTimeMs("safeGetExptValue", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        try {
            int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(b0Var, i16);
            SnsMethodCalculate.markEndTimeMs("safeGetExptValue", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return iSa;
        } catch (Exception e16) {
            m2.e("SnsAdUtil", "safeGetExptValue, exp=" + e16, null);
            p.c("safeGetExptValue", new RuntimeException());
            SnsMethodCalculate.markEndTimeMs("safeGetExptValue", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return i16;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m() {
        /*
            java.lang.String r0 = "SnsAdUtil"
            java.lang.String r1 = "disableAllViewHeightInFloatWeb called"
            java.lang.String r2 = "disableAllViewHeightInFloatWeb"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.data.SnsAdUtil"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            r4 = 0
            r5 = 0
            java.lang.Class<iw1.e0> r6 = iw1.e0.class
            bv4.m r6 = bv4.n0.c(r6)     // Catch: java.lang.Throwable -> L2f
            iw1.e0 r6 = (iw1.e0) r6     // Catch: java.lang.Throwable -> L2f
            iw1.d0 r7 = iw1.d0.clicfg_ad_disable_landing_page_all_top_view_height_android     // Catch: java.lang.Throwable -> L2f
            oy1.e r6 = (oy1.e) r6     // Catch: java.lang.Throwable -> L2f
            int r6 = r6.sa(r7, r5)     // Catch: java.lang.Throwable -> L2f
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2d
            r7.<init>(r1)     // Catch: java.lang.Throwable -> L2d
            r7.append(r6)     // Catch: java.lang.Throwable -> L2d
            java.lang.String r1 = r7.toString()     // Catch: java.lang.Throwable -> L2d
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r4)     // Catch: java.lang.Throwable -> L2d
            goto L42
        L2d:
            r1 = move-exception
            goto L31
        L2f:
            r1 = move-exception
            r6 = r5
        L31:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "disableAllViewHeightInFloatWeb, exp="
            r7.<init>(r8)
            r7.append(r1)
            java.lang.String r1 = r7.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r4)
        L42:
            if (r6 <= 0) goto L45
            r5 = 1
        L45:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: pw3.l0.m():boolean");
    }

    public static void m0() {
        int iSa;
        SnsMethodCalculate.markStartTimeMs("setClickHapticFeedbackForClickLike", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        try {
            try {
                iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_ad_social_like_haptic_feedback_level_android, 0);
            } catch (Throwable th6) {
                m2.e("SnsAdUtil", "clicfg_ad_social_like_haptic_feedback_level_android, exp=" + th6, null);
                iSa = 0;
            }
            m2.j("SnsAdUtil", "setClickHapticFeedbackForClickLike, gray is " + iSa, null);
            long j16 = iSa == 1 ? 50L : iSa == 2 ? 80L : iSa == 3 ? 100L : 0L;
            if (j16 > 0) {
                x0.H0(new long[]{0, j16});
            }
        } catch (Throwable th7) {
            m2.e("SnsAdUtil", "setClickHapticFeedbackForClickLike, exp is " + th7, null);
        }
        SnsMethodCalculate.markEndTimeMs("setClickHapticFeedbackForClickLike", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean n() {
        /*
            java.lang.String r0 = "SnsAdUtil"
            java.lang.String r1 = "disableIpInteractHaptic called"
            java.lang.String r2 = "disableIpInteractHaptic"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.data.SnsAdUtil"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            r4 = 0
            r5 = 0
            java.lang.Class<iw1.e0> r6 = iw1.e0.class
            bv4.m r6 = bv4.n0.c(r6)     // Catch: java.lang.Throwable -> L2f
            iw1.e0 r6 = (iw1.e0) r6     // Catch: java.lang.Throwable -> L2f
            iw1.d0 r7 = iw1.d0.clicfg_ad_ip_interact_comment_haptic_feedback_android     // Catch: java.lang.Throwable -> L2f
            oy1.e r6 = (oy1.e) r6     // Catch: java.lang.Throwable -> L2f
            int r6 = r6.sa(r7, r5)     // Catch: java.lang.Throwable -> L2f
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2d
            r7.<init>(r1)     // Catch: java.lang.Throwable -> L2d
            r7.append(r6)     // Catch: java.lang.Throwable -> L2d
            java.lang.String r1 = r7.toString()     // Catch: java.lang.Throwable -> L2d
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r4)     // Catch: java.lang.Throwable -> L2d
            goto L42
        L2d:
            r1 = move-exception
            goto L31
        L2f:
            r1 = move-exception
            r6 = r5
        L31:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "disableIpInteractHaptic, exp="
            r7.<init>(r8)
            r7.append(r1)
            java.lang.String r1 = r7.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r4)
        L42:
            if (r6 <= 0) goto L45
            r5 = 1
        L45:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: pw3.l0.n():boolean");
    }

    public static void n0() {
        int iSa;
        SnsMethodCalculate.markStartTimeMs("setClickHapticFeedbackForIpComment", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        try {
            try {
                iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_ad_ip_comment_haptic_feedback_level_android, 0);
            } catch (Throwable th6) {
                m2.e("SnsAdUtil", "clicfg_ad_ip_comment_haptic_feedback_level_android, exp=" + th6, null);
                iSa = 0;
            }
            m2.j("SnsAdUtil", "setClickHapticFeedbackForIpComment, gray is " + iSa, null);
            long j16 = iSa == 1 ? 50L : iSa == 2 ? 80L : iSa == 3 ? 100L : 0L;
            if (j16 > 0) {
                x0.H0(new long[]{0, j16});
            }
        } catch (Throwable th7) {
            m2.e("SnsAdUtil", "setClickHapticFeedbackForIpComment, exp is " + th7, null);
        }
        SnsMethodCalculate.markEndTimeMs("setClickHapticFeedbackForIpComment", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
    }

    public static boolean o() {
        SnsMethodCalculate.markStartTimeMs("enableFixAppendUri", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_sns_ad_enable_fix_append_uri_android, 0);
        m2.j("SnsAdUtil", "enableFixAppendUri called" + iSa, null);
        boolean z16 = iSa > 0;
        SnsMethodCalculate.markEndTimeMs("enableFixAppendUri", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return z16;
    }

    public static void o0(TextView textView, int i16) {
        SnsMethodCalculate.markStartTimeMs("setFixedFontSize", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        if (textView == null) {
            SnsMethodCalculate.markEndTimeMs("setFixedFontSize", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return;
        }
        try {
            textView.setTextSize(0, is4.a.f(textView.getContext(), i16));
        } catch (Throwable th6) {
            m2.e("SnsAdUtil", "setFixedFontSize, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("setFixedFontSize", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean p() {
        /*
            java.lang.String r0 = "SnsAdUtil"
            java.lang.String r1 = "enablePreloadWebView called"
            java.lang.String r2 = "enablePreloadWebView"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.data.SnsAdUtil"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            r4 = 0
            r5 = 0
            java.lang.Class<iw1.e0> r6 = iw1.e0.class
            bv4.m r6 = bv4.n0.c(r6)     // Catch: java.lang.Throwable -> L2f
            iw1.e0 r6 = (iw1.e0) r6     // Catch: java.lang.Throwable -> L2f
            iw1.d0 r7 = iw1.d0.clicfg_sns_ad_enable_ad_preload_webview_android     // Catch: java.lang.Throwable -> L2f
            oy1.e r6 = (oy1.e) r6     // Catch: java.lang.Throwable -> L2f
            int r6 = r6.sa(r7, r5)     // Catch: java.lang.Throwable -> L2f
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2d
            r7.<init>(r1)     // Catch: java.lang.Throwable -> L2d
            r7.append(r6)     // Catch: java.lang.Throwable -> L2d
            java.lang.String r1 = r7.toString()     // Catch: java.lang.Throwable -> L2d
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r4)     // Catch: java.lang.Throwable -> L2d
            goto L42
        L2d:
            r1 = move-exception
            goto L31
        L2f:
            r1 = move-exception
            r6 = r5
        L31:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "enablePreloadWebView, exp="
            r7.<init>(r8)
            r7.append(r1)
            java.lang.String r1 = r7.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r4)
        L42:
            if (r6 <= 0) goto L45
            r5 = 1
        L45:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: pw3.l0.p():boolean");
    }

    public static void p0(TextView textView, int i16) {
        SnsMethodCalculate.markStartTimeMs("setLimitedScaleFontSize", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        if (textView == null) {
            SnsMethodCalculate.markEndTimeMs("setLimitedScaleFontSize", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return;
        }
        try {
            textView.setTextSize(0, D(i16));
        } catch (Throwable th6) {
            m2.e("SnsAdUtil", "setLimitedScaleFontSize, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("setLimitedScaleFontSize", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
    }

    public static int q(SnsInfo snsInfo, int i16, int i17) {
        boolean z16;
        ADXml adXml;
        int i18;
        AdClickActionInfo adClickActionInfo;
        SnsMethodCalculate.markStartTimeMs("fetchAdLogo", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        if (snsInfo == null || !snsInfo.isAd()) {
            SnsMethodCalculate.markEndTimeMs("fetchAdLogo", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return 0;
        }
        ADInfo atAdInfo = i16 == 2 ? snsInfo.getAtAdInfo() : snsInfo.getAdInfo();
        if (atAdInfo != null && atAdInfo.checkCurIndexCanJump(i17) && (adClickActionInfo = atAdInfo.adClickActionInfoList.get(i17)) != null) {
            int iE = E(adClickActionInfo);
            SnsMethodCalculate.markEndTimeMs("fetchAdLogo", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return iE;
        }
        SnsMethodCalculate.markStartTimeMs("checkCanJumpCanvas", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        try {
            adXml = snsInfo.getAdXml();
            i18 = adXml.isValidJumpCanvas;
        } catch (Throwable th6) {
            m2.e("SnsAdUtil", th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("checkCanJumpCanvas", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        }
        if (i18 == 1) {
            SnsMethodCalculate.markEndTimeMs("checkCanJumpCanvas", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            z16 = true;
        } else if (i18 == 0) {
            SnsMethodCalculate.markEndTimeMs("checkCanJumpCanvas", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            z16 = false;
        } else {
            z16 = adXml.isLandingPagesAd() && mx3.z0.u(snsInfo.getAdSnsInfo().field_adxml);
            if (z16) {
                adXml.isValidJumpCanvas = 1;
            } else {
                adXml.isValidJumpCanvas = 0;
            }
            SnsMethodCalculate.markEndTimeMs("checkCanJumpCanvas", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        }
        if (z16) {
            SnsMethodCalculate.markEndTimeMs("fetchAdLogo", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return 0;
        }
        if (atAdInfo != null) {
            int i19 = atAdInfo.adActionType;
            if (i19 == 4) {
                SnsMethodCalculate.markEndTimeMs("fetchAdLogo", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
                return 1;
            }
            if (i19 == 9 || i19 == 10) {
                SnsMethodCalculate.markEndTimeMs("fetchAdLogo", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
                return 3;
            }
        }
        SnsMethodCalculate.markEndTimeMs("fetchAdLogo", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return 0;
    }

    public static void q0(Context context, Intent intent, String str, String str2, String str3, String str4, int i16, SnsInfo snsInfo, int i17, mt3.o0 o0Var) {
        String strG;
        String strI;
        ADInfo adInfo;
        SnsMethodCalculate.markStartTimeMs("startMarketActivity", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        if (context == null || intent == null) {
            m2.e("SnsAdUtil", "startMarketActivity input param is error", null);
            SnsMethodCalculate.markEndTimeMs("startMarketActivity", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return;
        }
        try {
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            String strL = c2.l(intent, "market_app_name");
            boolean z16 = x8.f182599a;
            String strY = "";
            String str5 = strL == null ? "" : strL;
            if (snsInfo == null || (adInfo = snsInfo.getAdInfo(i17)) == null) {
                strG = "";
                strI = strG;
            } else {
                strY = adInfo.aid;
                strI = adInfo.traceid;
                strG = adInfo.pId;
            }
            if (x8.K0(strY)) {
                strY = y(str3);
            }
            String str6 = strY;
            if (x8.K0(strI)) {
                strI = I(str3);
            }
            String str7 = strI;
            if (x8.K0(strG)) {
                strG = G(str3);
            }
            c cVar = new c(str3, str4, str6, str7, strG);
            if (o0Var != null) {
                cVar.c(o0Var.f306774j);
            }
            if (i16 != 2) {
                nr3.z.d(cVar);
            }
            ka.d(context, intent.getPackage(), "", intent, str5, new k0(i16, str2, str3, str4, cVar, str, snsInfo, i17), i16);
        } catch (Throwable unused) {
            s0(str2, str3, str4, 2, "1");
        }
        SnsMethodCalculate.markEndTimeMs("startMarketActivity", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
    }

    public static int r(int i16) {
        SnsMethodCalculate.markStartTimeMs("fromDPToPixOrigin", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        int iRound = Math.round(js4.e.f() * i16);
        SnsMethodCalculate.markEndTimeMs("fromDPToPixOrigin", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return iRound;
    }

    public static void r0() {
        SnsMethodCalculate.markStartTimeMs("startToolsProcess", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        if (fs3.g.a()) {
            m2.s("SnsAdUtil", "startToolsProcess, break", null);
            SnsMethodCalculate.markEndTimeMs("startToolsProcess", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return;
        }
        m2.j("SnsAdUtil", "startToolsProcess", null);
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(v2.f197718a, "com.tencent.mm.booter.MMReceivers$ToolsProcessReceiver"));
        intent.putExtra("tools_process_action_code_key", "com.tencent.mm.intent.ACTION_START_TOOLS_PROCESS");
        a3.f181960a.sendBroadcast(intent);
        SnsMethodCalculate.markEndTimeMs("startToolsProcess", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
    }

    public static int s(SnsInfo snsInfo) {
        ADXml adXml;
        SnsMethodCalculate.markStartTimeMs("getAdAppInstallStatus", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        int i16 = 0;
        if (snsInfo != null) {
            try {
                if (snsInfo.isAd() && (adXml = snsInfo.getAdXml()) != null && !TextUtils.isEmpty(adXml.firstDownloadApkPkgName)) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    i16 = zc1.b.b(a3.f181960a, adXml.firstDownloadApkPkgName) ? 2 : 1;
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1893, 12);
                    m2.j("SnsAdUtil", "getAdAppInstallStatus, pkg=" + adXml.firstDownloadApkPkgName + ", installState=" + i16 + ", timeCost=" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
                }
            } catch (Throwable th6) {
                m2.e("SnsAdUtil", "appInstalled exp=" + th6.toString(), null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("getAdAppInstallStatus", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return i16;
    }

    public static void s0(String str, String str2, String str3, int i16, String str4) {
        SnsMethodCalculate.markStartTimeMs("timelineReport19790", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("outSns", 1);
        qw3.a.h(str, str2, str3, i16, str4, arrayMap);
        SnsMethodCalculate.markEndTimeMs("timelineReport19790", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
    }

    public static b t(String str) {
        SnsMethodCalculate.markStartTimeMs("getAdCommonData", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        b bVar = new b();
        if (x8.K0(str)) {
            m2.e("SnsAdUtil", "getAdCommonData: uxInfo is null or nil", null);
            SnsMethodCalculate.markEndTimeMs("getAdCommonData", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return bVar;
        }
        try {
            String[] strArrSplit = str.split("\\|");
            String str2 = "";
            if (strArrSplit.length >= 1) {
                String str3 = strArrSplit[0];
                if (str3 == null) {
                    str3 = "";
                }
                bVar.f331381d = str3;
            }
            if (strArrSplit.length >= 2) {
                String str4 = strArrSplit[1];
                if (str4 == null) {
                    str4 = "";
                }
                bVar.f331382e = str4;
            }
            if (strArrSplit.length >= 8) {
                String str5 = strArrSplit[7];
                if (str5 != null) {
                    str2 = str5;
                }
                bVar.f331383f = str2;
            }
        } catch (Throwable th6) {
            m2.e("SnsAdUtil", "getAdCommonData: exp is " + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("getAdCommonData", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return bVar;
    }

    public static boolean t0(Context context, SnsInfo snsInfo, ADInfo aDInfo, int i16, int i17) {
        String strL;
        String str;
        String str2;
        String str3;
        String str4;
        boolean z16;
        String str5;
        String str6;
        CharSequence applicationLabel;
        SnsMethodCalculate.markStartTimeMs("tryProcessAdAppMarket", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        if (context == null || snsInfo == null || aDInfo == null) {
            m2.e("SnsAdUtil", "tryProcessAdAppMarket input param is wrong", null);
            SnsMethodCalculate.markEndTimeMs("tryProcessAdAppMarket", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return false;
        }
        com.tencent.mm.plugin.sns.storage.a aVar = aDInfo.actionExtAppJump;
        String string = "";
        if (aVar != null) {
            str = aVar.f156193d;
            str2 = aVar.f156190a;
            str3 = aVar.f156192c;
            strL = aVar.f156191b;
        } else {
            strL = "";
            str = strL;
            str2 = str;
            str3 = str2;
        }
        ADXml adXml = snsInfo.getAdXml();
        if (adXml == null || adXml.toAdMarket != 1) {
            SnsMethodCalculate.markEndTimeMs("tryProcessAdAppMarket", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return false;
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.y(1958, 8);
        String str7 = adXml.adExtInfo;
        Intent intent = adXml.appMarketIntent;
        if (TextUtils.isEmpty(strL) && intent != null) {
            strL = c2.l(adXml.appMarketIntent, "target_app_id");
        }
        if (strL == null) {
            m2.e("SnsAdUtil", "the target package is empty!", null);
            SnsMethodCalculate.markEndTimeMs("tryProcessAdAppMarket", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return false;
        }
        int i18 = i17 == 1 ? 2 : 0;
        if (zc1.b.b(context, strL)) {
            if (TextUtils.isEmpty(str)) {
                SnsMethodCalculate.markStartTimeMs("getApplicationName", "com.tencent.mm.plugin.sns.adutils.AdUtils$System");
                if (TextUtils.isEmpty(strL)) {
                    SnsMethodCalculate.markEndTimeMs("getApplicationName", "com.tencent.mm.plugin.sns.adutils.AdUtils$System");
                } else {
                    try {
                        PackageManager packageManager = context.getPackageManager();
                        applicationLabel = packageManager.getApplicationLabel(packageManager.getApplicationInfo(strL, 128));
                    } catch (Throwable unused) {
                    }
                    if (applicationLabel != null) {
                        string = applicationLabel.toString();
                        SnsMethodCalculate.markEndTimeMs("getApplicationName", "com.tencent.mm.plugin.sns.adutils.AdUtils$System");
                    } else {
                        SnsMethodCalculate.markEndTimeMs("getApplicationName", "com.tencent.mm.plugin.sns.adutils.AdUtils$System");
                    }
                }
            } else {
                string = str;
            }
            nr3.z.q(true, snsInfo, i16);
            str4 = "tryProcessAdAppMarket";
            z16 = true;
            f0(context, str2, strL, string, str3, i18, new mt3.o0(String.valueOf(snsInfo.field_snsId), aDInfo.uxInfo, str7, i17, aDInfo.aid, aDInfo.traceid, aDInfo.pId));
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1958, 10);
            str6 = "com.tencent.mm.plugin.sns.data.SnsAdUtil";
        } else {
            str4 = "tryProcessAdAppMarket";
            z16 = true;
            if (qw3.a.f(intent)) {
                str5 = "com.tencent.mm.plugin.sns.data.SnsAdUtil";
                s0(String.valueOf(snsInfo.field_snsId), aDInfo.uxInfo, str7, 4, "0");
            } else {
                str5 = "com.tencent.mm.plugin.sns.data.SnsAdUtil";
                s0(String.valueOf(snsInfo.field_snsId), aDInfo.uxInfo, str7, 4, "1");
            }
            if (!qw3.a.e(intent)) {
                s0(String.valueOf(snsInfo.field_snsId), aDInfo.uxInfo, str7, 1, "1");
                SnsMethodCalculate.markEndTimeMs(str4, str5);
                return false;
            }
            s0(String.valueOf(snsInfo.field_snsId), aDInfo.uxInfo, str7, 1, "0");
            nr3.z.q(false, snsInfo, i16);
            nr3.z.g(new c(aDInfo.uxInfo, str7, aDInfo.aid, aDInfo.traceid, aDInfo.pId), 1);
            q0(context, intent, strL, String.valueOf(snsInfo.field_snsId), aDInfo.uxInfo, str7, i18, snsInfo, i16, new mt3.o0());
            g0Var.y(1958, 9);
            str6 = str5;
        }
        SnsMethodCalculate.markEndTimeMs(str4, str6);
        return z16;
    }

    public static int u(String str, Context context, int i16, boolean z16) throws Resources.NotFoundException {
        int dimensionPixelSize;
        int dimensionPixelSize2;
        int iE;
        SnsMethodCalculate.markStartTimeMs("getAdDisplayWidth", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        if (context == null) {
            m2.e(str, "getAdDisplayWidth but context is null", null);
            SnsMethodCalculate.markEndTimeMs("getAdDisplayWidth", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return 0;
        }
        if (z16) {
            iE = lk.e(a3.f181960a, R.dimen.aav);
        } else {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            int iMin = Math.min(windowManager.getDefaultDisplay().getWidth(), windowManager.getDefaultDisplay().getHeight());
            int iB = is4.a.b(context, 56);
            if (i16 == 0) {
                dimensionPixelSize = is4.a.b(context, 14);
                dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.i_);
            } else {
                dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.i_);
                dimensionPixelSize2 = dimensionPixelSize;
            }
            iE = ((iMin - iB) - dimensionPixelSize) - dimensionPixelSize2;
        }
        m2.j(str, "getAdDisplayWidth, remainSpace is " + iE + ", and inLargeWindow is " + z16, null);
        int iMax = Math.max(iE, 0);
        SnsMethodCalculate.markEndTimeMs("getAdDisplayWidth", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return iMax;
    }

    public static long u0(String str) {
        SnsMethodCalculate.markStartTimeMs("unPackSnsId", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        try {
            if (x8.K0(str)) {
                SnsMethodCalculate.markEndTimeMs("unPackSnsId", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
                return 0L;
            }
            if (str.startsWith("ad_table_")) {
                long jE1 = x8.E1(str.substring(9));
                SnsMethodCalculate.markEndTimeMs("unPackSnsId", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
                return jE1;
            }
            if (str.startsWith("sns_table_")) {
                long jE12 = x8.E1(str.substring(10));
                SnsMethodCalculate.markEndTimeMs("unPackSnsId", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
                return jE12;
            }
            long jE0 = x0.E0(str);
            SnsMethodCalculate.markEndTimeMs("unPackSnsId", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return jE0;
        } catch (Throwable th6) {
            m2.e("SnsAdUtil", th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("unPackSnsId", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return 0L;
        }
    }

    public static String v(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("getAdExtraInfo", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        StringBuilder sb6 = new StringBuilder("isChatRoom=");
        if (str2 == null || !(str2.endsWith("@chatroom") || str2.endsWith("@im.chatroom"))) {
            sb6.append("0");
        } else {
            sb6.append("1");
        }
        sb6.append("&fromUsername=");
        sb6.append(str);
        sb6.append("&chatName=");
        sb6.append(str2);
        String string = sb6.toString();
        SnsMethodCalculate.markEndTimeMs("getAdExtraInfo", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return string;
    }

    public static String w(String str) {
        SnsMethodCalculate.markStartTimeMs("getAdInfoXml", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        if (x8.K0(str)) {
            m2.e("SnsAdUtil", "uxInfo is null", null);
            SnsMethodCalculate.markEndTimeMs("getAdInfoXml", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return "";
        }
        String str2 = "<ADInfo><uxInfo>" + str + "</uxInfo></ADInfo>";
        SnsMethodCalculate.markEndTimeMs("getAdInfoXml", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return str2;
    }

    public static int x(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("getAdUserFollowStatus", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        int i16 = 1;
        try {
            String strK2 = "";
            String userName = snsInfo.getUserName();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (snsInfo.isAd() && !TextUtils.isEmpty(userName)) {
                j1.i();
                d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(userName, true);
                if (d3VarN != null) {
                    if (((int) d3VarN.f61774x2) > 0 && d3VarN.u2()) {
                        i16 = 2;
                    }
                    strK2 = d3VarN.k2();
                }
            }
            m2.j("SnsAdUtil", "getAdUserFollowStatus, userName=" + userName + ", followStatus=" + i16 + ", displayName=" + strK2 + ", timeCost=" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        } catch (Throwable th6) {
            m2.e("SnsAdUtil", "isContact exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("getAdUserFollowStatus", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return i16;
    }

    public static String y(String str) {
        SnsMethodCalculate.markStartTimeMs("getAid", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        if (x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("getAid", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return "";
        }
        try {
            String[] strArrSplit = str.split("\\|");
            if (strArrSplit.length >= 1) {
                String str2 = strArrSplit[0];
                String str3 = str2 != null ? str2 : "";
                SnsMethodCalculate.markEndTimeMs("getAid", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
                return str3;
            }
        } catch (Throwable th6) {
            m2.e("SnsAdUtil", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("getAid", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return "";
    }

    public static String z(String str) {
        SnsMethodCalculate.markStartTimeMs("getAidFromUxInfo", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("getAidFromUxInfo", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return "";
        }
        String[] strArrSplit = str.split("\\|");
        if (strArrSplit == null || strArrSplit.length <= 0) {
            SnsMethodCalculate.markEndTimeMs("getAidFromUxInfo", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            return "";
        }
        String str2 = strArrSplit[0];
        SnsMethodCalculate.markEndTimeMs("getAidFromUxInfo", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        return str2;
    }
}
