package cr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;
import wk5.h0;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f205539a;

    /* renamed from: b, reason: collision with root package name */
    public final String f205540b;

    /* renamed from: c, reason: collision with root package name */
    public final String f205541c;

    /* renamed from: d, reason: collision with root package name */
    public Boolean f205542d;

    /* renamed from: e, reason: collision with root package name */
    public final Integer f205543e;

    /* renamed from: f, reason: collision with root package name */
    public final String f205544f;

    /* renamed from: g, reason: collision with root package name */
    public String f205545g;

    /* renamed from: h, reason: collision with root package name */
    public String f205546h;

    /* renamed from: i, reason: collision with root package name */
    public String f205547i;

    /* renamed from: j, reason: collision with root package name */
    public String f205548j;

    /* renamed from: k, reason: collision with root package name */
    public String f205549k;

    /* renamed from: l, reason: collision with root package name */
    public String f205550l;

    /* renamed from: m, reason: collision with root package name */
    public String f205551m;

    /* renamed from: n, reason: collision with root package name */
    public String f205552n;

    /* renamed from: o, reason: collision with root package name */
    public String f205553o;

    /* renamed from: p, reason: collision with root package name */
    public String f205554p;

    /* renamed from: q, reason: collision with root package name */
    public String f205555q;

    /* renamed from: r, reason: collision with root package name */
    public String f205556r;

    /* renamed from: s, reason: collision with root package name */
    public String f205557s;

    public a(String str, String str2, String str3, Boolean bool, Integer num, String str4) {
        this.f205539a = str;
        this.f205540b = str2;
        this.f205541c = str3;
        this.f205542d = bool;
        this.f205543e = num;
        this.f205544f = str4;
    }

    public static final a q(Map map, String str) {
        Integer numG;
        Integer numG2;
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo$Companion");
        a aVar = null;
        if (map == null || str == null) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo$Companion");
        } else {
            String str2 = (String) map.get(str.concat(".openSdkAppIdAndroid"));
            String str3 = str2 == null ? "" : str2;
            String str4 = (String) map.get(str.concat(".packageName"));
            String str5 = str4 == null ? "" : str4;
            String str6 = (String) map.get(str.concat(".channelId"));
            String str7 = str6 == null ? "" : str6;
            String str8 = (String) map.get(str.concat(".useGameDownloadWidget"));
            int iIntValue = 1;
            Boolean boolValueOf = Boolean.valueOf((str8 == null || (numG2 = h0.g(str8)) == null || numG2.intValue() != 1) ? false : true);
            String str9 = (String) map.get(str.concat(".platform"));
            if (str9 != null && (numG = h0.g(str9)) != null) {
                iIntValue = numG.intValue();
            }
            Integer numValueOf = Integer.valueOf(iIntValue);
            String str10 = (String) map.get(str.concat(".warningAndroid"));
            if (str10 == null) {
                str10 = "";
            }
            aVar = new a(str3, str5, str7, boolValueOf, numValueOf, str10);
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo$Companion");
        }
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
        return aVar;
    }

    public final String a() {
        SnsMethodCalculate.markStartTimeMs("getAgreementUrl", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
        String str = this.f205549k;
        SnsMethodCalculate.markEndTimeMs("getAgreementUrl", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
        return str;
    }

    public final String b() {
        SnsMethodCalculate.markStartTimeMs("getAppDescUrl", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
        String str = this.f205547i;
        SnsMethodCalculate.markEndTimeMs("getAppDescUrl", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
        return str;
    }

    public final String c() {
        SnsMethodCalculate.markStartTimeMs("getAppIcon", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
        String str = this.f205554p;
        SnsMethodCalculate.markEndTimeMs("getAppIcon", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
        return str;
    }

    public final String d() {
        SnsMethodCalculate.markStartTimeMs("getAppName", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
        String str = this.f205553o;
        SnsMethodCalculate.markEndTimeMs("getAppName", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
        return str;
    }

    public final String e() {
        SnsMethodCalculate.markStartTimeMs("getAppVersion", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
        String str = this.f205545g;
        SnsMethodCalculate.markEndTimeMs("getAppVersion", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
        return str;
    }

    public final String f() {
        SnsMethodCalculate.markStartTimeMs("getAuthorName", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
        String str = this.f205552n;
        SnsMethodCalculate.markEndTimeMs("getAuthorName", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
        return str;
    }

    public final String g() {
        SnsMethodCalculate.markStartTimeMs("getAuthorityUrl", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
        String str = this.f205548j;
        SnsMethodCalculate.markEndTimeMs("getAuthorityUrl", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
        return str;
    }

    public final String h() {
        SnsMethodCalculate.markStartTimeMs("getDeveloper", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
        String str = this.f205546h;
        SnsMethodCalculate.markEndTimeMs("getDeveloper", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
        return str;
    }

    public final String i() {
        SnsMethodCalculate.markStartTimeMs("getDownloadUrl", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
        String str = this.f205556r;
        SnsMethodCalculate.markEndTimeMs("getDownloadUrl", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
        return str;
    }

    public final String j() {
        SnsMethodCalculate.markStartTimeMs("getMd5", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
        String str = this.f205555q;
        SnsMethodCalculate.markEndTimeMs("getMd5", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
        return str;
    }

    public final String k() {
        SnsMethodCalculate.markStartTimeMs("getOpenSdkAppIdAndroid", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
        SnsMethodCalculate.markEndTimeMs("getOpenSdkAppIdAndroid", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
        return this.f205539a;
    }

    public final String l() {
        SnsMethodCalculate.markStartTimeMs("getPackageName", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
        SnsMethodCalculate.markEndTimeMs("getPackageName", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
        return this.f205540b;
    }

    public final String m() {
        SnsMethodCalculate.markStartTimeMs("getRecordNumber", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
        String str = this.f205550l;
        SnsMethodCalculate.markEndTimeMs("getRecordNumber", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
        return str;
    }

    public final String n() {
        SnsMethodCalculate.markStartTimeMs("getRedirectUrl", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
        String str = this.f205557s;
        SnsMethodCalculate.markEndTimeMs("getRedirectUrl", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
        return str;
    }

    public final String o() {
        SnsMethodCalculate.markStartTimeMs("getSuitableAge", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
        String str = this.f205551m;
        SnsMethodCalculate.markEndTimeMs("getSuitableAge", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
        return str;
    }

    public final Boolean p() {
        SnsMethodCalculate.markStartTimeMs("getUseGameDownloadWidget", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
        Boolean bool = this.f205542d;
        SnsMethodCalculate.markEndTimeMs("getUseGameDownloadWidget", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
        return bool;
    }
}
