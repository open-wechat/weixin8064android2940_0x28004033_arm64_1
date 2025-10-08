package uq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes4.dex */
public final class o0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f374996a;

    /* renamed from: b, reason: collision with root package name */
    public final String f374997b;

    /* renamed from: c, reason: collision with root package name */
    public final String f374998c;

    /* renamed from: d, reason: collision with root package name */
    public final String f374999d;

    public o0(String str, String str2, String str3, String str4, kotlin.jvm.internal.i iVar) {
        this.f374996a = str;
        this.f374997b = str2;
        this.f374998c = str3;
        this.f374999d = str4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final o0 a(Map map, String str) {
        o0 o0VarM311constructorimpl;
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdLiteAppInfo");
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdLiteAppInfo$Companion");
        if (map == null || str == null) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdLiteAppInfo$Companion");
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                String str2 = (String) map.get(str.concat(".appId"));
                String str3 = str2 == null ? "" : str2;
                String str4 = (String) map.get(str.concat(".page"));
                String str5 = str4 == null ? "" : str4;
                String str6 = (String) map.get(str.concat(".query"));
                String str7 = str6 == null ? "" : str6;
                String str8 = (String) map.get(str.concat(".minVersion"));
                o0VarM311constructorimpl = Result.m311constructorimpl(new o0(str3, str5, str7, str8 == null ? "" : str8, null));
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                o0VarM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
            if (Result.m317isFailureimpl(o0VarM311constructorimpl)) {
                pw3.p.c("catching_tag", Result.m314exceptionOrNullimpl(o0VarM311constructorimpl));
            }
            o0Var = Result.m317isFailureimpl(o0VarM311constructorimpl) ? null : o0VarM311constructorimpl;
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdLiteAppInfo$Companion");
        }
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdLiteAppInfo");
        return o0Var;
    }
}
