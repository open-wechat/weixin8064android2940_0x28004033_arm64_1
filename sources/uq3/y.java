package uq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes4.dex */
public class y {
    public y a(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveInfo$AdFinderLivePreviewInfo$LiveCheerIconInfo");
        boolean z16 = x8.f182599a;
        x8.C1((String) map.get(str + ".sampleRate"));
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveInfo$AdFinderLivePreviewInfo$LiveCheerIconInfo");
        return this;
    }
}
