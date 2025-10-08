package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import pp2.q8;

/* loaded from: classes2.dex */
public class b5 implements q8 {
    public void a(long j16) {
        SnsMethodCalculate.markStartTimeMs("onFailure", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper$AdPreloadVideoCallback");
        com.tencent.mm.sdk.platformtools.m2.e("FinderAdPreloadHelper", "preloadVideo onFailure, feedId is " + j16, null);
        SnsMethodCalculate.markEndTimeMs("onFailure", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper$AdPreloadVideoCallback");
    }
}
