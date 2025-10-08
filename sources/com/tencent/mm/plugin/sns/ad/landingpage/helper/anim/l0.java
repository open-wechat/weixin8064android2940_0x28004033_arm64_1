package com.tencent.mm.plugin.sns.ad.landingpage.helper.anim;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.rfx.RfxPagFile;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.w6;
import java.net.URL;
import java.util.ArrayList;
import mx3.t0;
import org.libpag.PAGFile;

/* loaded from: classes4.dex */
public abstract class l0 {
    public static void a(String str) {
        SnsMethodCalculate.markStartTimeMs("downloadPagFile", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPagePagFileHelper");
        m2.j("AdLandingPagePagFileHelper", "downloadPagFile, url=" + str, null);
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("downloadPagFile", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPagePagFileHelper");
            return;
        }
        dm.i iVar = new dm.i();
        iVar.f214947d = "task_SnsAdFileDownloader";
        SnsMethodCalculate.markStartTimeMs("getPagFilePath", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPagePagFileHelper");
        String strM = t0.m("adId", str);
        SnsMethodCalculate.markEndTimeMs("getPagFilePath", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPagePagFileHelper");
        w6.h(strM);
        SnsMethodCalculate.markStartTimeMs("attachTaskInfo", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPagePagFileHelper");
        boolean z16 = false;
        try {
            char[] cArr = z2.f182641a;
            String strB = z2.b(str.getBytes());
            m2.j("AdLandingPagePagFileHelper", "attachTaskInfo, mediaId=" + strB + ", fileUrl=" + str, null);
            String host = new URL(str).getHost();
            int iF = com.tencent.mm.network.n.f(host, false, new ArrayList());
            int iF2 = com.tencent.mm.network.n.f(host, true, new ArrayList());
            iVar.field_mediaId = strB;
            iVar.f214940u1 = str;
            iVar.f214941v1 = host;
            iVar.f214943x1 = strM;
            iVar.A1 = iF;
            iVar.B1 = iF2;
            iVar.C1 = false;
            iVar.D1 = "" + v0.f182545a.c();
            iVar.E1 = "";
            iVar.G1 = 150;
            iVar.H1 = 20201;
            SnsMethodCalculate.markEndTimeMs("attachTaskInfo", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPagePagFileHelper");
            z16 = true;
        } catch (Exception e16) {
            m2.e("AdLandingPagePagFileHelper", "attachTaskInfo, exp=" + e16.toString(), null);
            SnsMethodCalculate.markEndTimeMs("attachTaskInfo", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPagePagFileHelper");
        }
        if (z16) {
            iVar.f214949f = new k0();
            if (((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).aa(iVar)) {
                m2.j("AdLandingPagePagFileHelper", "downloadPagFile, addRecvTask suc", null);
            } else {
                m2.s("AdLandingPagePagFileHelper", "downloadPagFile, addRecvTask failed", null);
            }
        } else {
            m2.s("AdLandingPagePagFileHelper", "downloadPagFile, attachTaskInfo failed", null);
        }
        SnsMethodCalculate.markEndTimeMs("downloadPagFile", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPagePagFileHelper");
    }

    public static String b(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("findLocalPagFile", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPagePagFileHelper");
        try {
            if (TextUtils.isEmpty(str)) {
                m2.s("AdLandingPagePagFileHelper", "findLocalPagFile, url empty", null);
                SnsMethodCalculate.markEndTimeMs("findLocalPagFile", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPagePagFileHelper");
                return "";
            }
            String strM = t0.m("adId", str);
            if (w6.k(strM)) {
                SnsMethodCalculate.markStartTimeMs("isValidPagFile", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPagePagFileHelper");
                boolean z16 = false;
                if (!w6.k(strM)) {
                    SnsMethodCalculate.markEndTimeMs("isValidPagFile", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPagePagFileHelper");
                } else if (TextUtils.isEmpty(str2) || str2.equals(w6.q(strM))) {
                    SnsMethodCalculate.markEndTimeMs("isValidPagFile", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPagePagFileHelper");
                    z16 = true;
                } else {
                    SnsMethodCalculate.markEndTimeMs("isValidPagFile", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPagePagFileHelper");
                }
                if (z16) {
                    m2.j("AdLandingPagePagFileHelper", "findLocalPagFile, succ, url=" + str + ", path=" + strM + ", md5=" + str2, null);
                    SnsMethodCalculate.markEndTimeMs("findLocalPagFile", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPagePagFileHelper");
                    return strM;
                }
                w6.h(strM);
                m2.s("AdLandingPagePagFileHelper", "findLocalPagFile, check md5 failed, url=" + str + ", path=" + strM, null);
            } else {
                m2.s("AdLandingPagePagFileHelper", "findLocalPagFile, not exists, url=".concat(str), null);
            }
            SnsMethodCalculate.markEndTimeMs("findLocalPagFile", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPagePagFileHelper");
            return "";
        } catch (Throwable th6) {
            m2.e("AdLandingPagePagFileHelper", "findLocalPagFile, exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("findLocalPagFile", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPagePagFileHelper");
            return "";
        }
    }

    public static PAGFile c(String str, String str2, String str3) {
        SnsMethodCalculate.markStartTimeMs("getValidPAGFile", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPagePagFileHelper");
        m2.j(str, "getValidPAGFile, pagUrl is " + str2 + ", pagMd5 is " + str3, null);
        if (x8.N0(str2, str3)) {
            SnsMethodCalculate.markEndTimeMs("getValidPAGFile", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPagePagFileHelper");
            return null;
        }
        String strB = b(str2, str3);
        if (!x8.K0(strB)) {
            PAGFile pAGFileLoad = PAGFile.Load(e(strB));
            SnsMethodCalculate.markEndTimeMs("getValidPAGFile", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPagePagFileHelper");
            return pAGFileLoad;
        }
        m2.e(str, "getValidPAGFile, pagFilePath is isNullOrEmpty, so we download this pag", null);
        a(str2);
        SnsMethodCalculate.markEndTimeMs("getValidPAGFile", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPagePagFileHelper");
        return null;
    }

    public static RfxPagFile d(String str, String str2, String str3) {
        SnsMethodCalculate.markStartTimeMs("getValidRfxFile", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPagePagFileHelper");
        m2.j(str, "getValidPAGFile, pagUrl is " + str2 + ", pagMd5 is " + str3, null);
        if (x8.N0(str2, str3)) {
            SnsMethodCalculate.markEndTimeMs("getValidRfxFile", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPagePagFileHelper");
            return null;
        }
        String strB = b(str2, str3);
        if (!x8.K0(strB)) {
            RfxPagFile rfxPagFileLoad = RfxPagFile.Load(e(strB));
            SnsMethodCalculate.markEndTimeMs("getValidRfxFile", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPagePagFileHelper");
            return rfxPagFileLoad;
        }
        m2.e(str, "getValidPAGFile, pagFilePath is isNullOrEmpty, so we download this pag", null);
        a(str2);
        SnsMethodCalculate.markEndTimeMs("getValidRfxFile", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPagePagFileHelper");
        return null;
    }

    public static byte[] e(String str) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("loadPagFile", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPagePagFileHelper");
        byte[] bArrO = w6.O(str, 0, -1);
        SnsMethodCalculate.markEndTimeMs("loadPagFile", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPagePagFileHelper");
        return bArrO;
    }
}
