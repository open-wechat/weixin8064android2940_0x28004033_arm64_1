package gx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes15.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f256880d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(String str) {
        super(0);
        this.f256880d = str;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$showBitmapSuccess$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$showBitmapSuccess$2");
        Object objD = r0.d();
        String str = this.f256880d;
        synchronized (objD) {
            try {
                r0 r0Var = r0.f256900a;
                a aVarB = r0.b(r0Var, str);
                if (aVarB == null) {
                    SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$showBitmapSuccess$2");
                } else {
                    r0.g(r0Var, aVarB, j.f256865q);
                    r0.f(r0Var, aVarB);
                    ph5.h0.z(r0.e(), new l0(aVarB));
                    SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$showBitmapSuccess$2");
                }
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$showBitmapSuccess$2");
                throw th6;
            }
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$showBitmapSuccess$2");
        return f0Var;
    }
}
