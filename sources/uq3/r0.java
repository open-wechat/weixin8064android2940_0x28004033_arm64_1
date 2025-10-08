package uq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes4.dex */
public final class r0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f375016a;

    /* renamed from: b, reason: collision with root package name */
    public final String f375017b;

    /* renamed from: c, reason: collision with root package name */
    public final int f375018c;

    /* renamed from: d, reason: collision with root package name */
    public final String f375019d;

    /* renamed from: e, reason: collision with root package name */
    public final int f375020e;

    /* renamed from: f, reason: collision with root package name */
    public final String f375021f;

    public r0(String str, String str2, int i16, String str3, int i17, String str4, kotlin.jvm.internal.i iVar) {
        this.f375016a = str;
        this.f375017b = str2;
        this.f375018c = i16;
        this.f375019d = str3;
        this.f375020e = i17;
        this.f375021f = str4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final r0 c(Map map, String str) {
        r0 r0VarM311constructorimpl;
        Integer numG;
        Integer numG2;
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdMiniShopClickActionInfo");
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdMiniShopClickActionInfo$Companion");
        if (map == null || str == null) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdMiniShopClickActionInfo$Companion");
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                String str2 = (String) map.get(str.concat(".username"));
                String str3 = str2 == null ? "" : str2;
                String str4 = (String) map.get(str.concat(".path"));
                String str5 = str4 == null ? "" : str4;
                String str6 = (String) map.get(str.concat(".version"));
                int iIntValue = (str6 == null || (numG2 = wk5.h0.g(str6)) == null) ? 0 : numG2.intValue();
                String str7 = (String) map.get(str.concat(".requestId"));
                String str8 = str7 == null ? "" : str7;
                String str9 = (String) map.get(str.concat(".preloadFlag"));
                int iIntValue2 = (str9 == null || (numG = wk5.h0.g(str9)) == null) ? 0 : numG.intValue();
                String str10 = (String) map.get(str.concat(".ecsJumpInfoBase64Str"));
                r0VarM311constructorimpl = Result.m311constructorimpl(new r0(str3, str5, iIntValue, str8, iIntValue2, str10 == null ? "" : str10, null));
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                r0VarM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
            if (Result.m317isFailureimpl(r0VarM311constructorimpl)) {
                pw3.p.c("catching_tag", Result.m314exceptionOrNullimpl(r0VarM311constructorimpl));
            }
            r0Var = Result.m317isFailureimpl(r0VarM311constructorimpl) ? null : r0VarM311constructorimpl;
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdMiniShopClickActionInfo$Companion");
        }
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdMiniShopClickActionInfo");
        return r0Var;
    }

    public final String a() {
        SnsMethodCalculate.markStartTimeMs("getRequestId", "com.tencent.mm.plugin.sns.ad.adxml.AdMiniShopClickActionInfo");
        SnsMethodCalculate.markEndTimeMs("getRequestId", "com.tencent.mm.plugin.sns.ad.adxml.AdMiniShopClickActionInfo");
        return this.f375019d;
    }

    public final int b() {
        SnsMethodCalculate.markStartTimeMs("getVersion", "com.tencent.mm.plugin.sns.ad.adxml.AdMiniShopClickActionInfo");
        SnsMethodCalculate.markEndTimeMs("getVersion", "com.tencent.mm.plugin.sns.ad.adxml.AdMiniShopClickActionInfo");
        return this.f375018c;
    }
}
