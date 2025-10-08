package nr3;

import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import java.util.LinkedList;
import java.util.Set;
import wq4.b80;

/* loaded from: classes4.dex */
public abstract class g3 {
    public static int a(AdSnsInfo adSnsInfo, int i16, int i17, String str) {
        long j16;
        SnsMethodCalculate.markStartTimeMs("deleteAd", "com.tencent.mm.plugin.sns.ad.helper.AdPullDeleteHelper");
        if (adSnsInfo == null) {
            com.tencent.mm.sdk.platformtools.m2.s("AdPullDeleteHelper", "deleteAd, adSnsInfo==null", null);
            SnsMethodCalculate.markEndTimeMs("deleteAd", "com.tencent.mm.plugin.sns.ad.helper.AdPullDeleteHelper");
            return 1;
        }
        long j17 = adSnsInfo.field_snsId;
        String strT0 = pw3.x0.t0(j17);
        try {
            SnsObject snsObject = (SnsObject) new SnsObject().parseFrom(adSnsInfo.field_attrBuf);
            if (snsObject == null) {
                com.tencent.mm.sdk.platformtools.m2.s("AdPullDeleteHelper", "deleteAd, snsObject==null, snsId=" + strT0, null);
                SnsMethodCalculate.markEndTimeMs("deleteAd", "com.tencent.mm.plugin.sns.ad.helper.AdPullDeleteHelper");
                return 4;
            }
            boolean zN = pw3.l0.N(snsObject, nt0.w1.s());
            boolean z16 = (adSnsInfo.field_localFlag & 128) > 0;
            Long lValueOf = Long.valueOf(j17);
            Set set = mt3.a1.f306584z;
            SnsMethodCalculate.markStartTimeMs("isAdExposured", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
            boolean zContains = mt3.a1.f306584z.contains(lValueOf);
            SnsMethodCalculate.markEndTimeMs("isAdExposured", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
            com.tencent.mm.sdk.platformtools.m2.j("AdPullDeleteHelper", "deleteAd, hasCommentLike=" + zN + ", isExposure=" + z16 + ", isMemExposured=" + zContains + ", delCondition=" + i17 + ", snsId=" + strT0 + ", deleteType=" + i16, null);
            if (i17 == 0 && (z16 || zContains || zN)) {
                SnsMethodCalculate.markEndTimeMs("deleteAd", "com.tencent.mm.plugin.sns.ad.helper.AdPullDeleteHelper");
                return 3;
            }
            if (i17 == 1 && zN) {
                SnsMethodCalculate.markEndTimeMs("deleteAd", "com.tencent.mm.plugin.sns.ad.helper.AdPullDeleteHelper");
                return 2;
            }
            bv3.n.d(adSnsInfo);
            try {
                j16 = j17;
            } catch (Throwable th6) {
                th = th6;
                j16 = j17;
            }
            try {
                pw3.b0.c(i16, j17, adSnsInfo.getAdInfo(), adSnsInfo.getAdXml(), str);
            } catch (Throwable th7) {
                th = th7;
                try {
                    com.tencent.mm.sdk.platformtools.m2.e("AdPullDeleteHelper", "deleteAd, reportAdDel exp=" + th.toString(), null);
                    SnsMethodCalculate.markEndTimeMs("deleteAd", "com.tencent.mm.plugin.sns.ad.helper.AdPullDeleteHelper");
                    return 0;
                } catch (Exception e16) {
                    e = e16;
                    com.tencent.mm.sdk.platformtools.m2.e("AdPullDeleteHelper", "deleteAD, snsId=" + pw3.x0.t0(j16) + ", exp=" + e.toString(), null);
                    SnsMethodCalculate.markEndTimeMs("deleteAd", "com.tencent.mm.plugin.sns.ad.helper.AdPullDeleteHelper");
                    return 4;
                }
            }
            SnsMethodCalculate.markEndTimeMs("deleteAd", "com.tencent.mm.plugin.sns.ad.helper.AdPullDeleteHelper");
            return 0;
        } catch (Exception e17) {
            e = e17;
            j16 = j17;
        }
    }

    public static void b(LinkedList linkedList, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("handleAdPullDelete", "com.tencent.mm.plugin.sns.ad.helper.AdPullDeleteHelper");
        if (i16 > 0) {
            com.tencent.mm.sdk.platformtools.m2.j("AdPullDeleteHelper", "handleAdPullDelete, count=" + i16 + ", scene=" + i17, null);
            if (linkedList == null || linkedList.size() != i16) {
                StringBuilder sb6 = new StringBuilder("handleAdPullDelete, count=");
                sb6.append(i16);
                sb6.append(", list.size=");
                sb6.append(linkedList != null ? linkedList.size() : 0);
                com.tencent.mm.sdk.platformtools.m2.e("AdPullDeleteHelper", sb6.toString(), null);
            } else {
                v5 v5VarB = v5.b();
                StringBuilder sb7 = new StringBuilder();
                for (int i18 = 0; i18 < i16; i18++) {
                    long j16 = ((b80) linkedList.get(i18)).f395362d;
                    String strT0 = pw3.x0.t0(j16);
                    sb7.append(strT0);
                    sb7.append("|");
                    if (j16 != 0) {
                        AdSnsInfo adSnsInfoX0 = com.tencent.mm.plugin.sns.model.l4.Ba().x0(j16);
                        if (adSnsInfoX0 == null) {
                            sb7.append("1, ");
                            v5VarB.a("", strT0, 1, 1);
                            com.tencent.mm.sdk.platformtools.m2.j("AdPullDeleteHelper", "handleAdPullDelete, adSnsInfo==null, snsId=" + strT0, null);
                        } else {
                            int iA = a(adSnsInfoX0, 0, 1, "");
                            v5VarB.a(adSnsInfoX0.getAdInfo().uxInfo, strT0, 1, iA);
                            sb7.append(iA);
                            sb7.append(", ");
                        }
                    }
                }
                v5VarB.c();
                com.tencent.mm.sdk.platformtools.m2.j("AdPullDeleteHelper", "handleAdPullDelete, ret=" + sb7.toString(), null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("handleAdPullDelete", "com.tencent.mm.plugin.sns.ad.helper.AdPullDeleteHelper");
    }
}
