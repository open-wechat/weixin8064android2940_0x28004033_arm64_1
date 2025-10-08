package qs3;

import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes4.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ long f339581d;

    /* renamed from: e */
    public final /* synthetic */ String f339582e;

    /* renamed from: f */
    public final /* synthetic */ ADInfo f339583f;

    /* renamed from: g */
    public final /* synthetic */ boolean f339584g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(long j16, String str, ADInfo aDInfo, boolean z16) {
        super(0);
        this.f339581d = j16;
        this.f339582e = str;
        this.f339583f = aDInfo;
        this.f339584g = z16;
    }

    @Override // di5.a
    public Object invoke() {
        Object objM311constructorimpl;
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader$preloadVangogh$3");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader$preloadVangogh$3");
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = this.f339581d;
        String str = this.f339582e;
        ADInfo aDInfo = this.f339583f;
        boolean z16 = this.f339584g;
        try {
            Result.Companion companion = Result.INSTANCE;
            s sVar = s.f339586a;
            String str2 = aDInfo.uxInfo;
            if (str2 == null) {
                str2 = "";
            }
            s.a(sVar, j16, str, str2, z16, new p(aDInfo, str, jCurrentTimeMillis));
            objM311constructorimpl = Result.m311constructorimpl(f0Var);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            pw3.p.c("catching_tag", Result.m314exceptionOrNullimpl(objM311constructorimpl));
        }
        Result.m317isFailureimpl(objM311constructorimpl);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader$preloadVangogh$3");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader$preloadVangogh$3");
        return f0Var;
    }
}
