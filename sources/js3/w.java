package js3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final String f284002a;

    /* renamed from: b, reason: collision with root package name */
    public final String f284003b;

    /* renamed from: c, reason: collision with root package name */
    public final int f284004c;

    /* renamed from: d, reason: collision with root package name */
    public final int f284005d;

    /* renamed from: e, reason: collision with root package name */
    public final v f284006e;

    /* renamed from: f, reason: collision with root package name */
    public final x f284007f;

    public w(String str, String str2, String str3, int i16, int i17, v brandFollowInfo, x finderFollowInfo) {
        kotlin.jvm.internal.o.g(brandFollowInfo, "brandFollowInfo");
        kotlin.jvm.internal.o.g(finderFollowInfo, "finderFollowInfo");
        this.f284002a = str;
        this.f284003b = str2;
        this.f284004c = i16;
        this.f284005d = i17;
        this.f284006e = brandFollowInfo;
        this.f284007f = finderFollowInfo;
    }

    public final v a() {
        SnsMethodCalculate.markStartTimeMs("getBrandFollowInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHfScreenCombineFollowInfo$CombineFollowInfo");
        SnsMethodCalculate.markEndTimeMs("getBrandFollowInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHfScreenCombineFollowInfo$CombineFollowInfo");
        return this.f284006e;
    }

    public final x b() {
        SnsMethodCalculate.markStartTimeMs("getFinderFollowInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHfScreenCombineFollowInfo$CombineFollowInfo");
        SnsMethodCalculate.markEndTimeMs("getFinderFollowInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHfScreenCombineFollowInfo$CombineFollowInfo");
        return this.f284007f;
    }
}
