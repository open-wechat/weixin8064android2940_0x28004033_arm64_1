package gx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes15.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f256884d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f256885e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f256886f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(String str, int i16, int i17) {
        super(0);
        this.f256884d = str;
        this.f256885e = i16;
        this.f256886f = i17;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$startDownload$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$startDownload$1");
        Object objD = r0.d();
        String str = this.f256884d;
        int i16 = this.f256885e;
        int i17 = this.f256886f;
        synchronized (objD) {
            try {
                r0 r0Var = r0.f256900a;
                a aVarB = r0.b(r0Var, str);
                if (aVarB == null) {
                    SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$startDownload$1");
                } else {
                    r0.g(r0Var, aVarB, j.f256858g);
                    SnsMethodCalculate.markStartTimeMs("getStartDownloadQueueSize", "com.tencent.mm.plugin.sns.report.Data");
                    SnsMethodCalculate.markEndTimeMs("getStartDownloadQueueSize", "com.tencent.mm.plugin.sns.report.Data");
                    k kVar = aVarB.f256826k;
                    kVar.getClass();
                    SnsMethodCalculate.markStartTimeMs("setPendingQueueSize", "com.tencent.mm.plugin.sns.report.QueueSize");
                    kVar.f256874a = i16;
                    SnsMethodCalculate.markEndTimeMs("setPendingQueueSize", "com.tencent.mm.plugin.sns.report.QueueSize");
                    SnsMethodCalculate.markStartTimeMs("getStartDownloadQueueSize", "com.tencent.mm.plugin.sns.report.Data");
                    SnsMethodCalculate.markEndTimeMs("getStartDownloadQueueSize", "com.tencent.mm.plugin.sns.report.Data");
                    k kVar2 = aVarB.f256826k;
                    kVar2.getClass();
                    SnsMethodCalculate.markStartTimeMs("setDownloadingQueueSize", "com.tencent.mm.plugin.sns.report.QueueSize");
                    kVar2.f256875b = i17;
                    SnsMethodCalculate.markEndTimeMs("setDownloadingQueueSize", "com.tencent.mm.plugin.sns.report.QueueSize");
                    m2.j("MicroMsg.Image.SnsImageLoadReporter", "startDownload:" + str + ", pendingListSize:" + i16 + ", downloadingQueueSize:" + i17, null);
                    SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$startDownload$1");
                }
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$startDownload$1");
                throw th6;
            }
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$startDownload$1");
        return f0Var;
    }
}
