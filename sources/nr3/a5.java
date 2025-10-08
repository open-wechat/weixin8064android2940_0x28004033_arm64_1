package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class a5 implements fr3.b {
    @Override // fr3.b
    public void a(String str, int i16, int i17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper$6");
        com.tencent.mm.sdk.platformtools.m2.j("FinderAdPreloadHelper", "doCacheFinderLivingRoom, snsId=" + str + ", errCode=" + i17 + ", actionType=" + i16, null);
        SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper$6");
    }
}
