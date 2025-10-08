package uq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class e0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f374885a;

    /* renamed from: b, reason: collision with root package name */
    public final int f374886b;

    @mx3.k1(resType = 2)
    private final String brandWallpaperImageUrl;

    @mx3.k1(resType = 2)
    private final String frontImageUrl;

    public e0(String str, String str2, int i16, int i17) {
        this.frontImageUrl = str;
        this.brandWallpaperImageUrl = str2;
        this.f374885a = i16;
        this.f374886b = i17;
    }

    public final String a() {
        SnsMethodCalculate.markStartTimeMs("getBrandWallpaperImageUrl", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo$WallpaperInfo");
        String str = this.brandWallpaperImageUrl;
        SnsMethodCalculate.markEndTimeMs("getBrandWallpaperImageUrl", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo$WallpaperInfo");
        return str;
    }

    public final String b() {
        SnsMethodCalculate.markStartTimeMs("getFrontImageUrl", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo$WallpaperInfo");
        String str = this.frontImageUrl;
        SnsMethodCalculate.markEndTimeMs("getFrontImageUrl", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo$WallpaperInfo");
        return str;
    }
}
