package qs3;

import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class p extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ADInfo f339578d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f339579e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f339580f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(ADInfo aDInfo, String str, long j16) {
        super(2);
        this.f339578d = aDInfo;
        this.f339579e = str;
        this.f339580f = j16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader$preloadVangogh$3$1$1");
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader$preloadVangogh$3$1$1");
        j0 j0Var = j0.f339568a;
        String str = this.f339579e;
        ADInfo aDInfo = this.f339578d;
        if (iIntValue == 0) {
            j0Var.c(7100001, aDInfo, str, 0);
        } else {
            j0Var.c(zBooleanValue ? 7100002 : 7100003, aDInfo, str, (int) (System.currentTimeMillis() - this.f339580f));
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader$preloadVangogh$3$1$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader$preloadVangogh$3$1$1");
        return f0Var;
    }
}
