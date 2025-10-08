package uq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes4.dex */
public final class i0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f374935a;

    /* renamed from: b, reason: collision with root package name */
    public final String f374936b;

    /* renamed from: c, reason: collision with root package name */
    public final int f374937c;

    /* renamed from: d, reason: collision with root package name */
    public final String f374938d;

    /* renamed from: e, reason: collision with root package name */
    public final int f374939e;

    /* renamed from: f, reason: collision with root package name */
    public final int f374940f;

    public i0(String weappUserName, String weappPath, int i16, String prerenderWeappPath, int i17, int i18) {
        kotlin.jvm.internal.o.g(weappUserName, "weappUserName");
        kotlin.jvm.internal.o.g(weappPath, "weappPath");
        kotlin.jvm.internal.o.g(prerenderWeappPath, "prerenderWeappPath");
        this.f374935a = weappUserName;
        this.f374936b = weappPath;
        this.f374937c = i16;
        this.f374938d = prerenderWeappPath;
        this.f374939e = i17;
        this.f374940f = i18;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final i0 d(Map map, String str) {
        i0 i0VarM311constructorimpl;
        Integer numG;
        Integer numG2;
        Integer numG3;
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdGamePlayableClickActionInfo");
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdGamePlayableClickActionInfo$Companion");
        if (map == null || str == null) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdGamePlayableClickActionInfo$Companion");
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                String str2 = (String) map.get(str.concat(".weappUserName"));
                String str3 = str2 == null ? "" : str2;
                String str4 = (String) map.get(str.concat(".weappPath"));
                String str5 = str4 == null ? "" : str4;
                String str6 = (String) map.get(str.concat(".weappVersion"));
                int iIntValue = (str6 == null || (numG3 = wk5.h0.g(str6)) == null) ? 0 : numG3.intValue();
                String str7 = (String) map.get(str.concat(".prerenderWeappPath"));
                String str8 = str7 == null ? "" : str7;
                String str9 = (String) map.get(str.concat(".miniProgramType"));
                int iIntValue2 = (str9 == null || (numG2 = wk5.h0.g(str9)) == null) ? 0 : numG2.intValue();
                String str10 = (String) map.get(str.concat(".needPrerender"));
                i0VarM311constructorimpl = Result.m311constructorimpl(new i0(str3, str5, iIntValue, str8, iIntValue2, (str10 == null || (numG = wk5.h0.g(str10)) == null) ? 0 : numG.intValue()));
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                i0VarM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
            if (Result.m317isFailureimpl(i0VarM311constructorimpl)) {
                pw3.p.c("catching_tag", Result.m314exceptionOrNullimpl(i0VarM311constructorimpl));
            }
            i0Var = Result.m317isFailureimpl(i0VarM311constructorimpl) ? null : i0VarM311constructorimpl;
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdGamePlayableClickActionInfo$Companion");
        }
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdGamePlayableClickActionInfo");
        return i0Var;
    }

    public final String a() {
        SnsMethodCalculate.markStartTimeMs("getPrerenderWeappPath", "com.tencent.mm.plugin.sns.ad.adxml.AdGamePlayableClickActionInfo");
        SnsMethodCalculate.markEndTimeMs("getPrerenderWeappPath", "com.tencent.mm.plugin.sns.ad.adxml.AdGamePlayableClickActionInfo");
        return this.f374938d;
    }

    public final String b() {
        SnsMethodCalculate.markStartTimeMs("getWeappPath", "com.tencent.mm.plugin.sns.ad.adxml.AdGamePlayableClickActionInfo");
        SnsMethodCalculate.markEndTimeMs("getWeappPath", "com.tencent.mm.plugin.sns.ad.adxml.AdGamePlayableClickActionInfo");
        return this.f374936b;
    }

    public final String c() {
        SnsMethodCalculate.markStartTimeMs("getWeappUserName", "com.tencent.mm.plugin.sns.ad.adxml.AdGamePlayableClickActionInfo");
        SnsMethodCalculate.markEndTimeMs("getWeappUserName", "com.tencent.mm.plugin.sns.ad.adxml.AdGamePlayableClickActionInfo");
        return this.f374935a;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.adxml.AdGamePlayableClickActionInfo");
        String str = "[weappUserName is " + this.f374935a + ", weappPath is " + this.f374936b + ", weappVersion is " + this.f374937c + ", prerenderWeappPath is " + this.f374938d + ", needPrerender is " + this.f374940f + ']';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.adxml.AdGamePlayableClickActionInfo");
        return str;
    }
}
