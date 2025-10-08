package uq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes4.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    public d0 f374893a;

    /* renamed from: b, reason: collision with root package name */
    public Long f374894b = 0L;

    /* renamed from: c, reason: collision with root package name */
    public int f374895c;

    @mx3.k1
    private e0 wallpaperInfo;

    public static final f0 c(Map map, String str) {
        Integer numG;
        Integer numG2;
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo");
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo$Companion");
        e0 e0Var = null;
        f0Var = null;
        f0Var = null;
        f0 f0Var = null;
        if (map == null || str == null || !map.containsKey(str)) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo$Companion");
        } else {
            f0 f0Var2 = new f0();
            Long lValueOf = Long.valueOf(x8.U((String) map.get(str.concat(".previewJoinliveAdControlFlag")), 0L));
            SnsMethodCalculate.markStartTimeMs("setPreviewJoinliveAdControlFlag", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo");
            f0Var2.f374894b = lValueOf;
            SnsMethodCalculate.markEndTimeMs("setPreviewJoinliveAdControlFlag", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo");
            int iD1 = x8.D1((String) map.get(str.concat(".displayType")), 0);
            SnsMethodCalculate.markStartTimeMs("setDisplayType", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo");
            f0Var2.f374895c = iD1;
            SnsMethodCalculate.markEndTimeMs("setDisplayType", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo");
            String strConcat = str.concat(".wallpaperInfo");
            SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo$WallpaperInfo$Companion");
            if (strConcat == null) {
                SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo$WallpaperInfo$Companion");
            } else {
                String str2 = (String) map.get(strConcat.concat(".frontImageUrl"));
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = (String) map.get(strConcat.concat(".brandWallpaperImageUrl"));
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = (String) map.get(strConcat.concat(".horizontalGravity"));
                int iIntValue = (str4 == null || (numG2 = wk5.h0.g(str4)) == null) ? 0 : numG2.intValue();
                String str5 = (String) map.get(strConcat.concat(".verticalGravity"));
                e0Var = new e0(str2, str3, iIntValue, (str5 == null || (numG = wk5.h0.g(str5)) == null) ? 0 : numG.intValue());
                SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo$WallpaperInfo$Companion");
            }
            f0Var2.d(e0Var);
            String strConcat2 = str.concat(".finderLiveInfo");
            if (map.containsKey(strConcat2)) {
                d0 d0Var = new d0();
                SnsMethodCalculate.markStartTimeMs("setFinderLiveInfo", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo");
                f0Var2.f374893a = d0Var;
                SnsMethodCalculate.markEndTimeMs("setFinderLiveInfo", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo");
                d0 d0VarA = f0Var2.a();
                if (d0VarA != null) {
                    String str6 = (String) map.get(strConcat2 + ".finderLiveFeedExportId");
                    if (str6 == null) {
                        str6 = "";
                    }
                    SnsMethodCalculate.markStartTimeMs("setFinderLiveExportId", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo$FinderLiveInfo");
                    d0VarA.f374878a = str6;
                    SnsMethodCalculate.markEndTimeMs("setFinderLiveExportId", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo$FinderLiveInfo");
                }
                d0 d0VarA2 = f0Var2.a();
                if (d0VarA2 != null) {
                    Long lValueOf2 = Long.valueOf(x8.U((String) map.get(strConcat2 + ".finderLiveId"), 0L));
                    SnsMethodCalculate.markStartTimeMs("setFinderLiveId", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo$FinderLiveInfo");
                    d0VarA2.f374879b = lValueOf2;
                    SnsMethodCalculate.markEndTimeMs("setFinderLiveId", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo$FinderLiveInfo");
                }
                d0 d0VarA3 = f0Var2.a();
                if (d0VarA3 != null) {
                    String str7 = (String) map.get(strConcat2 + ".finderLiveFeedNonceId");
                    if (str7 == null) {
                        str7 = "";
                    }
                    SnsMethodCalculate.markStartTimeMs("setFinderLiveFeedNonceId", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo$FinderLiveInfo");
                    d0VarA3.f374880c = str7;
                    SnsMethodCalculate.markEndTimeMs("setFinderLiveFeedNonceId", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo$FinderLiveInfo");
                }
                d0 d0VarA4 = f0Var2.a();
                if (d0VarA4 != null) {
                    String str8 = (String) map.get(strConcat2 + ".finderUsername");
                    String str9 = str8 != null ? str8 : "";
                    SnsMethodCalculate.markStartTimeMs("setFinderUsername", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo$FinderLiveInfo");
                    d0VarA4.f374881d = str9;
                    SnsMethodCalculate.markEndTimeMs("setFinderUsername", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo$FinderLiveInfo");
                }
            }
            if (map.containsKey(str.concat(".playerInfo"))) {
                SnsMethodCalculate.markStartTimeMs("setPlayerInfo", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo");
                SnsMethodCalculate.markEndTimeMs("setPlayerInfo", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo");
            }
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo$Companion");
            f0Var = f0Var2;
        }
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo");
        return f0Var;
    }

    public final d0 a() {
        SnsMethodCalculate.markStartTimeMs("getFinderLiveInfo", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo");
        d0 d0Var = this.f374893a;
        SnsMethodCalculate.markEndTimeMs("getFinderLiveInfo", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo");
        return d0Var;
    }

    public final e0 b() {
        SnsMethodCalculate.markStartTimeMs("getWallpaperInfo", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo");
        e0 e0Var = this.wallpaperInfo;
        SnsMethodCalculate.markEndTimeMs("getWallpaperInfo", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo");
        return e0Var;
    }

    public final void d(e0 e0Var) {
        SnsMethodCalculate.markStartTimeMs("setWallpaperInfo", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo");
        this.wallpaperInfo = e0Var;
        SnsMethodCalculate.markEndTimeMs("setWallpaperInfo", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo");
    }
}
