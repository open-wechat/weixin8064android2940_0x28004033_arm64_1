package mt3;

import android.util.Base64;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import wq4.s06;
import wq4.t06;

/* loaded from: classes4.dex */
public abstract class p0 {
    public static String a(long j16, Object... objArr) {
        SnsMethodCalculate.markStartTimeMs("appendSourceAndSnsStat", "com.tencent.mm.plugin.sns.ad.model.SnsAdExtUtil");
        if (objArr == null) {
            SnsMethodCalculate.markEndTimeMs("appendSourceAndSnsStat", "com.tencent.mm.plugin.sns.ad.model.SnsAdExtUtil");
            return "";
        }
        StringBuilder sb6 = new StringBuilder(l4.lc().l(objArr));
        SnsMethodCalculate.markStartTimeMs("appendSourceAndSnsStat", "com.tencent.mm.plugin.sns.ad.model.SnsAdExtUtil");
        b(j16, l4.Ba().x0(j16), sb6);
        SnsMethodCalculate.markEndTimeMs("appendSourceAndSnsStat", "com.tencent.mm.plugin.sns.ad.model.SnsAdExtUtil");
        String string = sb6.toString();
        SnsMethodCalculate.markEndTimeMs("appendSourceAndSnsStat", "com.tencent.mm.plugin.sns.ad.model.SnsAdExtUtil");
        return string;
    }

    public static void b(long j16, AdSnsInfo adSnsInfo, StringBuilder sb6) {
        TimeLineObject timeLine;
        SnsMethodCalculate.markStartTimeMs("appendSourceAndSnsStat", "com.tencent.mm.plugin.sns.ad.model.SnsAdExtUtil");
        if (adSnsInfo == null || (timeLine = adSnsInfo.getTimeLine()) == null) {
            sb6.append(",,");
        } else {
            String str = timeLine.statExtStr;
            SnsMethodCalculate.markStartTimeMs("appendSourceAndSnsStat", "com.tencent.mm.modelstat.SnsStatExtUtil");
            if (sb6 == null) {
                SnsMethodCalculate.markEndTimeMs("appendSourceAndSnsStat", "com.tencent.mm.modelstat.SnsStatExtUtil");
            } else {
                t06 t06VarH = com.tencent.mm.modelstat.n0.h(str);
                sb6.append(",");
                sb6.append(t06VarH == null ? -1 : t06VarH.f410369g);
                sb6.append(",");
                sb6.append(com.tencent.mm.modelstat.n0.g(t06VarH));
                SnsMethodCalculate.markEndTimeMs("appendSourceAndSnsStat", "com.tencent.mm.modelstat.SnsStatExtUtil");
            }
        }
        SnsMethodCalculate.markEndTimeMs("appendSourceAndSnsStat", "com.tencent.mm.plugin.sns.ad.model.SnsAdExtUtil");
    }

    public static void c(String str, tv0.x xVar) {
        TimeLineObject timeLine;
        SnsMethodCalculate.markStartTimeMs("appendSourceAndSnsStat", "com.tencent.mm.plugin.sns.ad.model.SnsAdExtUtil");
        SnsInfo snsInfoG1 = l4.ic().g1(str);
        if (snsInfoG1 != null && (timeLine = snsInfoG1.getTimeLine()) != null) {
            com.tencent.mm.modelstat.n0.a(timeLine.statExtStr, xVar);
        }
        SnsMethodCalculate.markEndTimeMs("appendSourceAndSnsStat", "com.tencent.mm.plugin.sns.ad.model.SnsAdExtUtil");
    }

    public static String d(TimeLineObject timeLineObject) {
        SnsMethodCalculate.markStartTimeMs("getSnsStatExt", "com.tencent.mm.plugin.sns.ad.model.SnsAdExtUtil");
        if (timeLineObject == null) {
            SnsMethodCalculate.markEndTimeMs("getSnsStatExt", "com.tencent.mm.plugin.sns.ad.model.SnsAdExtUtil");
            return null;
        }
        String str = timeLineObject.statExtStr;
        SnsMethodCalculate.markStartTimeMs("getSnsStatExt", "com.tencent.mm.plugin.sns.ad.model.SnsAdExtUtil");
        String strG = "";
        if (x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("getSnsStatExt", "com.tencent.mm.plugin.sns.ad.model.SnsAdExtUtil");
        } else {
            byte[] bArrDecode = Base64.decode(str, 0);
            s06 s06Var = new s06();
            try {
                s06Var.parseFrom(bArrDecode);
                strG = com.tencent.mm.modelstat.n0.g(s06Var.f409490d);
                SnsMethodCalculate.markEndTimeMs("getSnsStatExt", "com.tencent.mm.plugin.sns.ad.model.SnsAdExtUtil");
            } catch (IOException e16) {
                m2.e("SnsAdExtUtil", "", e16);
                SnsMethodCalculate.markEndTimeMs("getSnsStatExt", "com.tencent.mm.plugin.sns.ad.model.SnsAdExtUtil");
            }
        }
        SnsMethodCalculate.markEndTimeMs("getSnsStatExt", "com.tencent.mm.plugin.sns.ad.model.SnsAdExtUtil");
        return strG;
    }
}
