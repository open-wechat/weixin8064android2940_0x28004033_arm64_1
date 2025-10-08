package nr3;

import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class b3 {
    public b3(kotlin.jvm.internal.i iVar) {
    }

    public final c3 a(AdSnsInfo adSnsInfo, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.helper.AdLocalRecordHelper$AdRecord$Companion");
        kotlin.jvm.internal.o.g(adSnsInfo, "adSnsInfo");
        int iA = mt3.y0.a(adSnsInfo);
        ADInfo adInfo = adSnsInfo.getAdInfo();
        String str = adInfo != null ? adInfo.aid : null;
        String str2 = str == null ? "" : str;
        int i18 = adSnsInfo.field_createAdTime;
        String strT0 = pw3.x0.t0(adSnsInfo.field_snsId);
        kotlin.jvm.internal.o.f(strT0, "longToString(...)");
        ADInfo adInfo2 = adSnsInfo.getAdInfo();
        String str3 = adInfo2 != null ? adInfo2.traceid : null;
        String str4 = str3 == null ? "" : str3;
        ADInfo adInfo3 = adSnsInfo.getAdInfo();
        String str5 = adInfo3 != null ? adInfo3.uxInfo : null;
        SnsMethodCalculate.markStartTimeMs("getTid", "com.tencent.mm.plugin.sns.ad.timeline.helper.UxInfoHelper");
        String strB = qu3.f2.b(str5, 10);
        SnsMethodCalculate.markEndTimeMs("getTid", "com.tencent.mm.plugin.sns.ad.timeline.helper.UxInfoHelper");
        c3 c3Var = new c3(i16, i17, str2, i18, iA, strT0, str4, strB);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.helper.AdLocalRecordHelper$AdRecord$Companion");
        return c3Var;
    }
}
