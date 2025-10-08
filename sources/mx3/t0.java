package mx3;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.w6;

/* loaded from: classes4.dex */
public abstract class t0 {
    public static void a(String str, boolean z16, int i16, int i17, e0 e0Var) {
        SnsMethodCalculate.markStartTimeMs("downloadImgByHttp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper");
        SnsMethodCalculate.markStartTimeMs("downloadImgByHttp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper");
        m2.j("MicroMsg.AdLandingPagesDownloadResourceHelper", "start download img for " + str + " for adid:adId", null);
        d0.b(str, l("adId", str), z16, i16, i17, e0Var);
        SnsMethodCalculate.markEndTimeMs("downloadImgByHttp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper");
        SnsMethodCalculate.markEndTimeMs("downloadImgByHttp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper");
    }

    public static void b(String str, String str2, boolean z16, int i16, int i17, e0 e0Var) {
        SnsMethodCalculate.markStartTimeMs("downloadImgForAdLandingPages", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper");
        if (x8.K0(str2) || x8.K0(str)) {
            e0Var.d();
            SnsMethodCalculate.markEndTimeMs("downloadImgForAdLandingPages", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper");
        } else {
            d(str, str2, e0Var);
            SnsMethodCalculate.markEndTimeMs("downloadImgForAdLandingPages", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper");
        }
    }

    public static void c(String str, boolean z16, int i16, int i17, e0 e0Var) {
        SnsMethodCalculate.markStartTimeMs("downloadImgForAdLandingPages", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper");
        b("adId", str, z16, i16, i17, e0Var);
        SnsMethodCalculate.markEndTimeMs("downloadImgForAdLandingPages", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper");
    }

    public static void d(String str, String str2, e0 e0Var) {
        SnsMethodCalculate.markStartTimeMs("downloadNewImgForAdLandingPages", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper");
        if (x8.K0(str2) || x8.K0(str)) {
            e0Var.d();
            SnsMethodCalculate.markEndTimeMs("downloadNewImgForAdLandingPages", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper");
            return;
        }
        m2.j("MicroMsg.AdLandingPagesDownloadResourceHelper", "start download new img for " + str2 + " for adid:" + str, null);
        d0.a(str2, g(), j(str, str2), 0, e0Var);
        SnsMethodCalculate.markEndTimeMs("downloadNewImgForAdLandingPages", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper");
    }

    public static void e(String str, String str2, boolean z16, int i16, int i17, e0 e0Var) {
        SnsMethodCalculate.markStartTimeMs("downloadSightForAdLandingPages", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper");
        m2.j("MicroMsg.AdLandingPagesDownloadResourceHelper", "downloadSightForAdLandingPages, url=" + str2 + ", adId=" + str, null);
        d0.b(str2, n(str, str2), z16, i16, i17, e0Var);
        SnsMethodCalculate.markEndTimeMs("downloadSightForAdLandingPages", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper");
    }

    public static void f(String str, String str2, e0 e0Var) {
        SnsMethodCalculate.markStartTimeMs("downloadSightForAdLandingPagesByCdn", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper");
        if (x8.K0(str2) || x8.K0(str)) {
            e0Var.d();
            SnsMethodCalculate.markEndTimeMs("downloadSightForAdLandingPagesByCdn", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper");
            return;
        }
        m2.j("MicroMsg.AdLandingPagesDownloadResourceHelper", "downloadSightForAdLandingPagesByCdn, url=" + str2 + ", adId=" + str, null);
        String strG = g();
        SnsMethodCalculate.markStartTimeMs("getFileNameForSight", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper");
        char[] cArr = z2.f182641a;
        String str3 = str + "_sight_" + z2.b(str2.getBytes());
        SnsMethodCalculate.markEndTimeMs("getFileNameForSight", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper");
        d0.a(str2, strG, str3, 1, e0Var);
        SnsMethodCalculate.markEndTimeMs("downloadSightForAdLandingPagesByCdn", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper");
    }

    public static String g() {
        SnsMethodCalculate.markStartTimeMs("getAdlandingResDir", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper");
        String str = vj0.b.D() + "sns_ad_landingpages/";
        SnsMethodCalculate.markEndTimeMs("getAdlandingResDir", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper");
        return str;
    }

    public static Bitmap h(String str) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("getCachedImg", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper");
        Bitmap bitmapI = i("adId", str);
        SnsMethodCalculate.markEndTimeMs("getCachedImg", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper");
        return bitmapI;
    }

    public static Bitmap i(String str, String str2) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("getCachedImg", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper");
        if (x8.K0(str2) || x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("getCachedImg", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper");
            return null;
        }
        try {
            String strL = l(str, str2);
            if (!TextUtils.isEmpty(strL) && w6.k(strL)) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                Bitmap bitmapF = com.tencent.mm.sdk.platformtools.x.F(strL, options);
                or3.a.c(str2, bitmapF, options);
                boolean z16 = true;
                or3.d.b(bitmapF != null);
                if (bitmapF == null) {
                    z16 = false;
                }
                or3.d.c(z16, str2, "downloadResHelperCache");
                SnsMethodCalculate.markEndTimeMs("getCachedImg", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper");
                return bitmapF;
            }
        } catch (Exception e16) {
            or3.d.b(false);
            or3.d.c(false, str2, "downloadResHelperCacheExp");
            m2.e("MicroMsg.AdLandingPagesDownloadResourceHelper", "%s", c4.c(e16));
        }
        SnsMethodCalculate.markEndTimeMs("getCachedImg", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper");
        return null;
    }

    public static String j(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("getFileNameForImg", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper");
        char[] cArr = z2.f182641a;
        String str3 = str + "_img_" + z2.b(str2.getBytes());
        SnsMethodCalculate.markEndTimeMs("getFileNameForImg", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper");
        return str3;
    }

    public static String k(String str) {
        SnsMethodCalculate.markStartTimeMs("getPathForImg", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper");
        String str2 = g() + j("adId", str);
        SnsMethodCalculate.markEndTimeMs("getPathForImg", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper");
        return str2;
    }

    public static String l(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("getPathForImg", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper");
        String str3 = g() + j(str, str2);
        SnsMethodCalculate.markEndTimeMs("getPathForImg", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper");
        return str3;
    }

    public static String m(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("getPathForPagFile", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper");
        String strG = g();
        w6.v(strG);
        char[] cArr = z2.f182641a;
        String str3 = strG + str + "_pag_" + z2.b(str2.getBytes());
        SnsMethodCalculate.markEndTimeMs("getPathForPagFile", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper");
        return str3;
    }

    public static String n(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("getPathForSight", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper");
        w6.v(g());
        char[] cArr = z2.f182641a;
        String str3 = g() + str + "_sight_" + z2.b(str2.getBytes());
        SnsMethodCalculate.markEndTimeMs("getPathForSight", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper");
        return str3;
    }
}
