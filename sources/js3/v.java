package js3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final String f283999a;

    /* renamed from: b, reason: collision with root package name */
    public final String f284000b;

    /* renamed from: c, reason: collision with root package name */
    public final int f284001c;

    public v(String brandUsername, String str, int i16) {
        kotlin.jvm.internal.o.g(brandUsername, "brandUsername");
        this.f283999a = brandUsername;
        this.f284000b = str;
        this.f284001c = i16;
    }

    public final String a() {
        SnsMethodCalculate.markStartTimeMs("getBrandUsername", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHfScreenCombineFollowInfo$BrandFollowInfo");
        SnsMethodCalculate.markEndTimeMs("getBrandUsername", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHfScreenCombineFollowInfo$BrandFollowInfo");
        return this.f283999a;
    }
}
