package gx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes15.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f256832d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f256833e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f256834f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(String str, int i16, int i17) {
        super(0);
        this.f256832d = str;
        this.f256833e = i16;
        this.f256834f = i17;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$enqueueDownloadList$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$enqueueDownloadList$1");
        Object objD = r0.d();
        String str = this.f256832d;
        int i16 = this.f256833e;
        int i17 = this.f256834f;
        synchronized (objD) {
            try {
                r0 r0Var = r0.f256900a;
                a aVarB = r0.b(r0Var, str);
                if (aVarB == null) {
                    SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$enqueueDownloadList$1");
                } else {
                    r0.g(r0Var, aVarB, j.f256857f);
                    SnsMethodCalculate.markStartTimeMs("getEnqueueQueueSize", "com.tencent.mm.plugin.sns.report.Data");
                    SnsMethodCalculate.markEndTimeMs("getEnqueueQueueSize", "com.tencent.mm.plugin.sns.report.Data");
                    k kVar = aVarB.f256825j;
                    kVar.getClass();
                    SnsMethodCalculate.markStartTimeMs("setPendingQueueSize", "com.tencent.mm.plugin.sns.report.QueueSize");
                    kVar.f256874a = i16;
                    SnsMethodCalculate.markEndTimeMs("setPendingQueueSize", "com.tencent.mm.plugin.sns.report.QueueSize");
                    SnsMethodCalculate.markStartTimeMs("getEnqueueQueueSize", "com.tencent.mm.plugin.sns.report.Data");
                    SnsMethodCalculate.markEndTimeMs("getEnqueueQueueSize", "com.tencent.mm.plugin.sns.report.Data");
                    k kVar2 = aVarB.f256825j;
                    kVar2.getClass();
                    SnsMethodCalculate.markStartTimeMs("setDownloadingQueueSize", "com.tencent.mm.plugin.sns.report.QueueSize");
                    kVar2.f256875b = i17;
                    SnsMethodCalculate.markEndTimeMs("setDownloadingQueueSize", "com.tencent.mm.plugin.sns.report.QueueSize");
                    m2.j("MicroMsg.Image.SnsImageLoadReporter", "enqueueDownloadList:" + str + ", pendingListSize:" + i16 + ", downloadingQueueSize:" + i17, null);
                    SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$enqueueDownloadList$1");
                }
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$enqueueDownloadList$1");
                throw th6;
            }
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$enqueueDownloadList$1");
        return f0Var;
    }
}
