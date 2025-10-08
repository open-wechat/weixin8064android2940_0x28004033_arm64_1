package nr3;

import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import nt0.kc;

/* loaded from: classes4.dex */
public abstract class b0 {

    /* renamed from: a */
    public static long f313552a;

    /* JADX WARN: Can't wrap try/catch for region: R(8:(7:388|220|(1:259)(3:223|(13:224|396|225|226|390|227|228|386|229|(1:239)(6:233|374|234|235|382|236)|240|252|(1:405)(1:255))|254)|260|261|394|262)|(2:380|277)|278|392|279|(4:281|(2:284|282)|404|285)|286|289) */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x0234, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x0235, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.e("AdExpireDeleteHelper", "checkContractAd deleteAdWithNoCheck exp=" + r0.toString(), null);
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0181 A[LOOP:3: B:224:0x00bb->B:255:0x0181, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:259:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0215 A[Catch: all -> 0x0234, TryCatch #9 {all -> 0x0234, blocks: (B:279:0x020f, B:281:0x0215, B:282:0x0219, B:284:0x021f, B:285:0x022e), top: B:392:0x020f }] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x017e A[EDGE_INSN: B:405:0x017e->B:254:0x017e BREAK  A[LOOP:3: B:224:0x00bb->B:255:0x0181], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(int r29, int r30, java.lang.String r31) {
        /*
            Method dump skipped, instructions count: 1237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nr3.b0.a(int, int, java.lang.String):void");
    }

    public static boolean b(AdSnsInfo adSnsInfo) {
        String strT0;
        int iE;
        boolean zIsExposured;
        ADInfo adInfo;
        int i16;
        String str;
        int i17;
        boolean z16;
        boolean z17;
        long j16;
        int i18;
        SnsMethodCalculate.markStartTimeMs("isAdExpired", "com.tencent.mm.plugin.sns.ad.helper.AdExpireDeleteHelper");
        if (adSnsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("isAdExpired", "com.tencent.mm.plugin.sns.ad.helper.AdExpireDeleteHelper");
            return false;
        }
        try {
            strT0 = pw3.x0.t0(adSnsInfo.field_snsId);
            iE = kc.e();
            zIsExposured = adSnsInfo.isExposured();
            adInfo = adSnsInfo.getAdInfo();
            i16 = adInfo.contractAdEndTime;
        } catch (Throwable th6) {
            pw3.p.c("SnsAdSession_isAdExpired", th6);
        }
        if (i16 > 0 && i16 < iE && !zIsExposured) {
            com.tencent.mm.sdk.platformtools.m2.j("AdExpireDeleteHelper", "contract ad expired, snsId=" + strT0, null);
            SnsMethodCalculate.markEndTimeMs("isAdExpired", "com.tencent.mm.plugin.sns.ad.helper.AdExpireDeleteHelper");
            return true;
        }
        ADXml adXml = adSnsInfo.getAdXml();
        SnsMethodCalculate.markStartTimeMs("shouldDoDeletion", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper");
        SnsMethodCalculate.markStartTimeMs("shouldDoDeletion", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper$Companion");
        if (adXml == null) {
            SnsMethodCalculate.markEndTimeMs("shouldDoDeletion", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper$Companion");
            str = "ad expired, snsId=";
            i17 = iE;
            z16 = zIsExposured;
            z17 = false;
        } else {
            if (adXml.previewFlag == 1) {
                i17 = iE;
                z16 = zIsExposured;
                if (adXml.previewExpiredTime > 0) {
                    str = "ad expired, snsId=";
                    z17 = ((long) kc.e()) >= adXml.previewExpiredTime;
                    SnsMethodCalculate.markEndTimeMs("shouldDoDeletion", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper$Companion");
                } else {
                    str = "ad expired, snsId=";
                }
            } else {
                str = "ad expired, snsId=";
                i17 = iE;
                z16 = zIsExposured;
            }
            SnsMethodCalculate.markEndTimeMs("shouldDoDeletion", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper$Companion");
        }
        SnsMethodCalculate.markEndTimeMs("shouldDoDeletion", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper");
        if (z17) {
            com.tencent.mm.sdk.platformtools.m2.j("AdExpireDeleteHelper", "Preview ad expired, snsId=" + strT0, null);
            SnsMethodCalculate.markEndTimeMs("isAdExpired", "com.tencent.mm.plugin.sns.ad.helper.AdExpireDeleteHelper");
            return true;
        }
        if (z16) {
            j16 = adInfo.exposureNoActionExpireTime * 60;
            i18 = adSnsInfo.field_exposureTime;
        } else {
            j16 = adInfo.noExposureExpireTime * 60;
            i18 = adSnsInfo.field_createAdTime;
        }
        if (i17 - i18 >= j16) {
            String strS = nt0.w1.s();
            boolean zN = pw3.l0.N(com.tencent.mm.plugin.sns.model.s5.e(adSnsInfo.convertToSnsInfo()), strS);
            com.tencent.mm.sdk.platformtools.m2.j("AdExpireDeleteHelper", str + strT0 + ", hasCommentOrLike=" + zN + ", isExposure=" + z16 + ", userName=" + strS, null);
            if (!zN) {
                SnsMethodCalculate.markEndTimeMs("isAdExpired", "com.tencent.mm.plugin.sns.ad.helper.AdExpireDeleteHelper");
                return true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("isAdExpired", "com.tencent.mm.plugin.sns.ad.helper.AdExpireDeleteHelper");
        return false;
    }

    public static AdSnsInfo c(AdSnsInfo adSnsInfo) {
        SnsMethodCalculate.markStartTimeMs("resetAdExposureInfo", "com.tencent.mm.plugin.sns.ad.helper.AdExpireDeleteHelper");
        if (adSnsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("resetAdExposureInfo", "com.tencent.mm.plugin.sns.ad.helper.AdExpireDeleteHelper");
            return null;
        }
        String strT0 = pw3.x0.t0(adSnsInfo.field_snsId);
        com.tencent.mm.sdk.platformtools.m2.j("AdExpireDeleteHelper", "resetAdExposureInfo, snsId=" + strT0 + ", exposureTime=" + adSnsInfo.field_exposureTime + ", exposureCount=" + mt3.y0.a(adSnsInfo) + ", isExposured=" + adSnsInfo.isExposured(), null);
        adSnsInfo.field_exposureTime = 0;
        adSnsInfo.field_exposureCount = 0;
        adSnsInfo.setNotExposured();
        mt3.y0.b(strT0);
        SnsMethodCalculate.markEndTimeMs("resetAdExposureInfo", "com.tencent.mm.plugin.sns.ad.helper.AdExpireDeleteHelper");
        return adSnsInfo;
    }
}
