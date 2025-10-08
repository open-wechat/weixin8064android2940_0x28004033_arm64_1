package gx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes15.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f256840d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f256841e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(String str, int i16) {
        super(0);
        this.f256840d = str;
        this.f256841e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$imageLoaderFinished$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$imageLoaderFinished$1");
        Object objD = r0.d();
        String str = this.f256840d;
        int i16 = this.f256841e;
        synchronized (objD) {
            try {
                r0 r0Var = r0.f256900a;
                a aVarB = r0.b(r0Var, str);
                if (aVarB == null) {
                    SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$imageLoaderFinished$1");
                } else {
                    r0.g(r0Var, aVarB, j.f256861m);
                    SnsMethodCalculate.markStartTimeMs("getFinishedImageLoaderQueueSize", "com.tencent.mm.plugin.sns.report.Data");
                    SnsMethodCalculate.markEndTimeMs("getFinishedImageLoaderQueueSize", "com.tencent.mm.plugin.sns.report.Data");
                    k kVar = aVarB.f256829n;
                    kVar.getClass();
                    SnsMethodCalculate.markStartTimeMs("setLoaderQueueSize", "com.tencent.mm.plugin.sns.report.QueueSize");
                    kVar.f256876c = i16;
                    SnsMethodCalculate.markEndTimeMs("setLoaderQueueSize", "com.tencent.mm.plugin.sns.report.QueueSize");
                    m2.j("MicroMsg.Image.SnsImageLoadReporter", "imageLoaderFinished:" + str + ", imageLoaderQueueSize:" + i16, null);
                    SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$imageLoaderFinished$1");
                }
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$imageLoaderFinished$1");
                throw th6;
            }
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$imageLoaderFinished$1");
        return f0Var;
    }
}
