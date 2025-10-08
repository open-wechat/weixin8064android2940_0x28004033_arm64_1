package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f313735a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f313736b;

    public l(boolean z16, boolean z17) {
        this.f313735a = z16;
        this.f313736b = z17;
    }

    public final boolean a() {
        SnsMethodCalculate.markStartTimeMs("getFollowState", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$RequestResult");
        SnsMethodCalculate.markEndTimeMs("getFollowState", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$RequestResult");
        return this.f313736b;
    }

    public final boolean b() {
        SnsMethodCalculate.markStartTimeMs("getHasRequested", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$RequestResult");
        SnsMethodCalculate.markEndTimeMs("getHasRequested", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$RequestResult");
        return this.f313735a;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$RequestResult");
        String str = "RequestResult(hasRequested=" + this.f313735a + ", followState=" + this.f313736b + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$RequestResult");
        return str;
    }
}
