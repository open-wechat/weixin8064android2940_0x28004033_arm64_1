package qu3;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public abstract class x0 {

    /* renamed from: a */
    public static volatile String f340396a = "";

    public static void a() {
        SnsMethodCalculate.markStartTimeMs("clearWuid", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWuidHelper");
        m2.j("AdWuidHelper", "clearWuid, old=" + f340396a, null);
        f340396a = "";
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1940, 6);
        SnsMethodCalculate.markEndTimeMs("clearWuid", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWuidHelper");
    }

    public static String b(boolean z16) {
        String strC;
        SnsMethodCalculate.markStartTimeMs("doGetWuid", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWuidHelper");
        String str = f340396a;
        if (!TextUtils.isEmpty(str)) {
            m2.j("AdWuidHelper", "doGetWuid, hit mem cache=" + str + ", isPreload=" + z16, null);
            SnsMethodCalculate.markEndTimeMs("doGetWuid", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWuidHelper");
            return str;
        }
        SnsMethodCalculate.markStartTimeMs("getWuidFromLocalCache", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWuidHelper");
        String strD = d();
        if (TextUtils.isEmpty(strD)) {
            SnsMethodCalculate.markEndTimeMs("getWuidFromLocalCache", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWuidHelper");
            strC = "";
        } else {
            strC = rq3.o.c(strD);
            boolean z17 = x8.f182599a;
            SnsMethodCalculate.markEndTimeMs("getWuidFromLocalCache", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWuidHelper");
        }
        if (!TextUtils.isEmpty(strC)) {
            m2.j("AdWuidHelper", "doGetWuid, hit local cache=" + strC + ", isPreload=" + z16, null);
            f340396a = strC;
            SnsMethodCalculate.markEndTimeMs("doGetWuid", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWuidHelper");
            return strC;
        }
        m2.j("AdWuidHelper", "doGetWuid, empty, isPreload=" + z16, null);
        if (z16 && a3.q()) {
            ((rd5.t0) rd5.t0.f344539d).g(new w0());
        }
        String str2 = f340396a;
        SnsMethodCalculate.markEndTimeMs("doGetWuid", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWuidHelper");
        return str2;
    }

    public static String c() {
        SnsMethodCalculate.markStartTimeMs("getWuid", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWuidHelper");
        System.currentTimeMillis();
        String strB = b(false);
        System.currentTimeMillis();
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.y(1940, 1);
        if (TextUtils.isEmpty(strB)) {
            g0Var.y(1940, 2);
        }
        SnsMethodCalculate.markEndTimeMs("getWuid", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWuidHelper");
        return strB;
    }

    public static String d() {
        SnsMethodCalculate.markStartTimeMs("getWuidCacheKey", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWuidHelper");
        String str = "";
        try {
            String strJ = rg0.j1.b().j();
            if (!TextUtils.isEmpty(strJ)) {
                str = "ad_wuid_" + strJ;
            }
        } catch (Throwable th6) {
            m2.e("AdWuidHelper", "getWuidCacheKey, exp=" + th6.toString(), null);
        }
        m2.j("AdWuidHelper", "getWuidCacheKey, key=" + str, null);
        if (TextUtils.isEmpty(str)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1940, 5);
        }
        SnsMethodCalculate.markEndTimeMs("getWuidCacheKey", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWuidHelper");
        return str;
    }

    public static String e(String str) {
        SnsMethodCalculate.markStartTimeMs("updateWuid", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWuidHelper");
        SnsMethodCalculate.markStartTimeMs("getWuid", "com.tencent.mm.plugin.sns.ad.timeline.helper.UxInfoHelper");
        String strB = f2.b(str, 13);
        SnsMethodCalculate.markEndTimeMs("getWuid", "com.tencent.mm.plugin.sns.ad.timeline.helper.UxInfoHelper");
        if (TextUtils.isEmpty(strB)) {
            m2.s("AdWuidHelper", "updateWuid, empty wuid, uxInfo=" + str, null);
            SnsMethodCalculate.markEndTimeMs("updateWuid", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWuidHelper");
            return "";
        }
        m2.j("AdWuidHelper", "updateWuid:" + strB + ", uxInfo=" + str, null);
        f340396a = strB;
        String strD = d();
        if (TextUtils.isEmpty(strD)) {
            m2.e("AdWuidHelper", "updateWuid, cacheKey is empty", null);
        } else {
            rq3.o.g(strD, strB);
        }
        SnsMethodCalculate.markEndTimeMs("updateWuid", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWuidHelper");
        return strB;
    }
}
