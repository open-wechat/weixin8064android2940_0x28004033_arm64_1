package u11;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.appbrand.report.AppBrandRecommendStatObj;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes8.dex */
public class d extends f {
    public d(e eVar, int i16, long j16, long j17, AppBrandRecommendStatObj appBrandRecommendStatObj) {
        super(i16, j16, j17, appBrandRecommendStatObj);
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        if (!j1.a()) {
            m2.e("MicroMsg.Recommend.CgiRTReportRecommdClick", "account nor ready", null);
            return;
        }
        m2.j("MicroMsg.Recommend.CgiRTReportRecommdClick", "CgiRTReportRecommdClick profile click errType:%d, errCode:%d, errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 == 0 && i17 == 0) {
            m2.j("MicroMsg.Recommend.CgiRTReportRecommdClick", "report success", null);
        } else {
            m2.e("MicroMsg.Recommend.CgiRTReportRecommdClick", "report fail", null);
        }
    }
}
