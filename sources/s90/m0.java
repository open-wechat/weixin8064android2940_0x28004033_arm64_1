package s90;

import com.tencent.mm.autogen.mmdata.rpt.SnsCoverReportStruct;
import com.tencent.mm.modelbase.j1;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.sns.model.l3;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.statistics.o0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class m0 implements j1 {
    @Override // com.tencent.mm.modelbase.j1
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.feature.sns.extension.SnsUploadSceneEnd");
        if (n1Var.getType() == 207) {
            m2.j("MicroMsg.SnsUploadSceneEnd", "snsUploadSceneEnd, errType:%s, errCode:%s, errMsg:%s, hashCode:%s", Integer.valueOf(i16), Integer.valueOf(i17), str, Integer.valueOf(hashCode()));
            boolean z16 = n1Var instanceof l3;
            int iK = z16 ? ((l3) n1Var).K() : 0;
            o0.a(iK, i16, i17);
            if (i16 != 0 || i17 != 0) {
                l4.Vc().d();
                if (z16) {
                    int i18 = i17 + 10000;
                    SnsMethodCalculate.markStartTimeMs("markPostFinish", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
                    if (iK == ow3.b.f322762c) {
                        SnsCoverReportStruct snsCoverReportStruct = ow3.b.f322760a;
                        if (snsCoverReportStruct != null) {
                            snsCoverReportStruct.f57610o = (int) (System.currentTimeMillis() - ow3.b.f322761b);
                        }
                        SnsCoverReportStruct snsCoverReportStruct2 = ow3.b.f322760a;
                        if (snsCoverReportStruct2 != null) {
                            snsCoverReportStruct2.f57609n = i18;
                        }
                        if (snsCoverReportStruct2 != null) {
                            snsCoverReportStruct2.k();
                        }
                        ow3.b.f322760a = null;
                    }
                    SnsMethodCalculate.markEndTimeMs("markPostFinish", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.feature.sns.extension.SnsUploadSceneEnd");
    }
}
