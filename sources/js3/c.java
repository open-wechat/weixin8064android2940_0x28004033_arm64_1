package js3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes4.dex */
public final class c extends nx3.u {

    /* renamed from: s1, reason: collision with root package name */
    public final String f283931s1;

    /* renamed from: t1, reason: collision with root package name */
    public final String f283932t1;

    /* renamed from: u1, reason: collision with root package name */
    public final String f283933u1;

    /* renamed from: v1, reason: collision with root package name */
    public final String f283934v1;

    /* renamed from: w1, reason: collision with root package name */
    public final String f283935w1;

    /* renamed from: x1, reason: collision with root package name */
    public final String f283936x1;

    /* renamed from: y1, reason: collision with root package name */
    public final int f283937y1;

    public c(String pkg, String appPageUrlAndroid, String appid, String doubleLinkH5Url, String weAppUserName, String weAppPath, int i16) {
        kotlin.jvm.internal.o.g(pkg, "pkg");
        kotlin.jvm.internal.o.g(appPageUrlAndroid, "appPageUrlAndroid");
        kotlin.jvm.internal.o.g(appid, "appid");
        kotlin.jvm.internal.o.g(doubleLinkH5Url, "doubleLinkH5Url");
        kotlin.jvm.internal.o.g(weAppUserName, "weAppUserName");
        kotlin.jvm.internal.o.g(weAppPath, "weAppPath");
        this.f283931s1 = pkg;
        this.f283932t1 = appPageUrlAndroid;
        this.f283933u1 = appid;
        this.f283934v1 = doubleLinkH5Url;
        this.f283935w1 = weAppUserName;
        this.f283936x1 = weAppPath;
        this.f283937y1 = i16;
    }

    public static final c b(Map values, String adLandingComponentsStr) {
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingDoubleLinkInfo");
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingDoubleLinkInfo$Companion");
        kotlin.jvm.internal.o.g(values, "values");
        kotlin.jvm.internal.o.g(adLandingComponentsStr, "adLandingComponentsStr");
        String str = (String) values.get(adLandingComponentsStr.concat(".pkg"));
        boolean z16 = x8.f182599a;
        String str2 = str == null ? "" : str;
        String str3 = (String) values.get(adLandingComponentsStr.concat(".appPageUrlAndroid"));
        String str4 = str3 == null ? "" : str3;
        String str5 = (String) values.get(adLandingComponentsStr.concat(".appid"));
        String str6 = str5 == null ? "" : str5;
        String str7 = (String) values.get(adLandingComponentsStr.concat(".doubleLinkH5Url"));
        String str8 = str7 == null ? "" : str7;
        String str9 = (String) values.get(adLandingComponentsStr.concat(".weappUserName"));
        String str10 = str9 == null ? "" : str9;
        String str11 = (String) values.get(adLandingComponentsStr.concat(".weappPath"));
        c cVar = new c(str2, str4, str6, str8, str10, str11 == null ? "" : str11, x8.D1((String) values.get(adLandingComponentsStr.concat(".miniProgramType")), 0));
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingDoubleLinkInfo$Companion");
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingDoubleLinkInfo");
        return cVar;
    }
}
