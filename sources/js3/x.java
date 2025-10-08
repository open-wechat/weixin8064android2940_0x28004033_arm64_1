package js3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final String f284008a;

    /* renamed from: b, reason: collision with root package name */
    public final String f284009b;

    public x(String finderUsername, String str) {
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        this.f284008a = finderUsername;
        this.f284009b = str;
    }

    public final String a() {
        SnsMethodCalculate.markStartTimeMs("getFinderUsername", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHfScreenCombineFollowInfo$FinderFollowInfo");
        SnsMethodCalculate.markEndTimeMs("getFinderUsername", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHfScreenCombineFollowInfo$FinderFollowInfo");
        return this.f284008a;
    }
}
