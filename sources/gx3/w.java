package gx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes15.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f256929d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(String str) {
        super(0);
        this.f256929d = str;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$cancelImageLoadByFling$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$cancelImageLoadByFling$1");
        Object objD = r0.d();
        String str = this.f256929d;
        synchronized (objD) {
            try {
                r0 r0Var = r0.f256900a;
                a aVarB = r0.b(r0Var, str);
                if (aVarB == null) {
                    SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$cancelImageLoadByFling$1");
                } else {
                    r0.g(r0Var, aVarB, j.f256863o);
                    m2.j("MicroMsg.Image.SnsImageLoadReporter", "cancelImageLoadByFling:" + str, null);
                    r0.f(r0Var, aVarB);
                    ph5.h0.z(r0.e(), new v(aVarB));
                    SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$cancelImageLoadByFling$1");
                }
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$cancelImageLoadByFling$1");
                throw th6;
            }
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$cancelImageLoadByFling$1");
        return f0Var;
    }
}
