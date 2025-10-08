package qu3;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.q84;

/* loaded from: classes4.dex */
public abstract class t {
    public static int a(String str) {
        String[] strArrSplit;
        SnsMethodCalculate.markStartTimeMs("getRawRequestDownType", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdImgDownloadReporter");
        try {
            if (!TextUtils.isEmpty(str) && (strArrSplit = str.split("-")) != null && strArrSplit.length > 0) {
                int iD1 = x8.D1(strArrSplit[0], 0);
                SnsMethodCalculate.markEndTimeMs("getRawRequestDownType", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdImgDownloadReporter");
                return iD1;
            }
        } catch (Throwable th6) {
            m2.e("AdImgDownloadReporter", "getRawRequestType, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("getRawRequestDownType", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdImgDownloadReporter");
        return 0;
    }

    public static void b(int i16, int i17, int i18, String str) {
        SnsMethodCalculate.markStartTimeMs("reportAdPicDownload", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdImgDownloadReporter");
        m2.j("AdImgDownloadReporter", "reportAdPicDownload, result=" + i16 + ", scene=" + i17 + ", downloader=" + i18 + ", imgUrl=" + str, null);
        if (TextUtils.isEmpty(str)) {
            m2.e("AdImgDownloadReporter", "reportAdPicDownload, url is empty", null);
        } else {
            try {
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.c(21534, Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
                if (i17 == 0) {
                    if (i16 == 0) {
                        g0Var.y(2044, 21);
                    } else {
                        g0Var.y(2044, 22);
                    }
                } else if (i17 == 1) {
                    if (i16 == 0) {
                        g0Var.y(2044, 23);
                    } else {
                        g0Var.y(2044, 24);
                    }
                }
                if (i18 == 1) {
                    if (i16 == 0) {
                        g0Var.y(2044, 25);
                    } else {
                        g0Var.y(2044, 26);
                    }
                } else if (i18 == 0) {
                    if (i16 == 0) {
                        g0Var.y(2044, 27);
                    } else {
                        g0Var.y(2044, 28);
                    }
                }
            } catch (Throwable th6) {
                m2.e("AdImgDownloadReporter", "reportAdPicDownload, exp=" + th6.toString(), null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("reportAdPicDownload", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdImgDownloadReporter");
    }

    public static void c(yw3.a aVar) {
        SnsMethodCalculate.markStartTimeMs("reportAvif", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdImgDownloadReporter");
        if (aVar == null || aVar.f440084a == null || TextUtils.isEmpty(aVar.d())) {
            SnsMethodCalculate.markEndTimeMs("reportAvif", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdImgDownloadReporter");
            return;
        }
        q84 q84Var = aVar.f440084a;
        or3.d.d("ThumbCdnDownload", q84Var.f408104i, aVar.d() + pw3.x0.W(q84Var));
        SnsMethodCalculate.markEndTimeMs("reportAvif", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdImgDownloadReporter");
    }
}
