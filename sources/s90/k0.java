package s90;

import com.tencent.mm.autogen.mmdata.rpt.SnsCoverReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.SnsUploadReportStruct;
import com.tencent.mm.modelbase.j1;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.q2;
import com.tencent.mm.plugin.sns.model.r2;
import com.tencent.mm.plugin.sns.model.x7;
import com.tencent.mm.plugin.sns.statistics.o0;
import com.tencent.mm.plugin.sns.storage.p1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class k0 implements j1 {
    @Override // com.tencent.mm.modelbase.j1
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.feature.sns.extension.SnsPostSceneEnd");
        if (n1Var.getType() == 209) {
            m2.j("MicroMsg.SnsPostSceneEnd", "snsPostSceneEnd, errType:%s, errCode:%s, errMsg:%s, hashCode:%s", Integer.valueOf(i16), Integer.valueOf(i17), str, Integer.valueOf(hashCode()));
            r2 r2Var = (r2) n1Var;
            int iO = r2Var.O();
            SnsMethodCalculate.markStartTimeMs("markPostFinish", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
            if (iO == ow3.b.f322762c) {
                SnsCoverReportStruct snsCoverReportStruct = ow3.b.f322760a;
                if (snsCoverReportStruct != null) {
                    snsCoverReportStruct.f57610o = (int) (System.currentTimeMillis() - ow3.b.f322761b);
                }
                SnsCoverReportStruct snsCoverReportStruct2 = ow3.b.f322760a;
                if (snsCoverReportStruct2 != null) {
                    snsCoverReportStruct2.f57609n = i17;
                }
                if (snsCoverReportStruct2 != null) {
                    snsCoverReportStruct2.k();
                }
                ow3.b.f322760a = null;
            }
            SnsMethodCalculate.markEndTimeMs("markPostFinish", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
            SnsMethodCalculate.markStartTimeMs("isDel", "com.tencent.mm.plugin.sns.model.NetSceneSnsPost");
            boolean z16 = r2Var.f154872m;
            SnsMethodCalculate.markEndTimeMs("isDel", "com.tencent.mm.plugin.sns.model.NetSceneSnsPost");
            if (z16) {
                SnsMethodCalculate.markStartTimeMs("getSnsId", "com.tencent.mm.plugin.sns.model.NetSceneSnsPost");
                long j16 = r2Var.f154870h;
                SnsMethodCalculate.markEndTimeMs("getSnsId", "com.tencent.mm.plugin.sns.model.NetSceneSnsPost");
                m2.j("MicroMsg.SnsPostSceneEnd", "get the del post come back %d " + j16, Integer.valueOf(iO));
                if (j16 != 0) {
                    l4.Hb().c(j16);
                    rg0.j1.i();
                    rg0.j1.n().f345592b.g(new q2(j16, 1));
                }
                l4.ic().S0(iO);
                if (j16 != 0) {
                    l4.Qb().x0(j16);
                    p1.a(j16);
                }
            }
            if (i16 == 0 && i17 == 0) {
                l4.Vc().k(r2Var.O(), true);
            } else {
                l4.Vc().k(r2Var.O(), false);
            }
            com.tencent.mm.plugin.sns.statistics.n0 n0Var = o0.f155222a;
            SnsMethodCalculate.markStartTimeMs("showTimeLine", "com.tencent.mm.plugin.sns.statistics.SnsUploadReportManager");
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.tencent.mm.plugin.sns.statistics.n0 n0Var2 = o0.f155222a;
            SnsUploadReportStruct snsUploadReportStruct = n0Var2.f155153a;
            snsUploadReportStruct.f57838o = jCurrentTimeMillis - n0Var2.f155154b;
            snsUploadReportStruct.f57832i = 7L;
            o0.b(n0Var2);
            SnsMethodCalculate.markEndTimeMs("showTimeLine", "com.tencent.mm.plugin.sns.statistics.SnsUploadReportManager");
            x7 x7VarVc = l4.Vc();
            x7VarVc.getClass();
            SnsMethodCalculate.markStartTimeMs("setScenePost", "com.tencent.mm.plugin.sns.model.UploadManager");
            x7VarVc.f155013b = null;
            SnsMethodCalculate.markEndTimeMs("setScenePost", "com.tencent.mm.plugin.sns.model.UploadManager");
        }
        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.feature.sns.extension.SnsPostSceneEnd");
    }
}
