package gx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes15.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ String f256846d;

    /* renamed from: e */
    public final /* synthetic */ int f256847e;

    /* renamed from: f */
    public final /* synthetic */ int f256848f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(String str, int i16, int i17) {
        super(0);
        this.f256846d = str;
        this.f256847e = i16;
        this.f256848f = i17;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$netSceneSnsDownloadFinish$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$netSceneSnsDownloadFinish$1");
        Object objD = r0.d();
        String str = this.f256846d;
        int i16 = this.f256847e;
        int i17 = this.f256848f;
        synchronized (objD) {
            try {
                r0 r0Var = r0.f256900a;
                a aVarB = r0.b(r0Var, str);
                if (aVarB == null) {
                    SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$netSceneSnsDownloadFinish$1");
                } else {
                    if (i16 == 0 && i17 == 0) {
                        r0.g(r0Var, aVarB, j.f256870v);
                    } else {
                        r0.g(r0Var, aVarB, j.f256871w);
                        r0.f(r0Var, aVarB);
                        ph5.h0.z(r0.e(), new e0(aVarB));
                    }
                    SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$netSceneSnsDownloadFinish$1");
                }
            } finally {
                SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$netSceneSnsDownloadFinish$1");
            }
        }
        return oh5.f0.f319900a;
    }
}
