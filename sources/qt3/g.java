package qt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import di5.l;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class g extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public static final g f340135d = new g();

    public g() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdExposurePreloader$mDetector$1$1");
        int iIntValue = ((Number) obj).intValue();
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdExposurePreloader$mDetector$1$1");
        Boolean boolValueOf = Boolean.valueOf(iIntValue == 5);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdExposurePreloader$mDetector$1$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdExposurePreloader$mDetector$1$1");
        return boolValueOf;
    }
}
