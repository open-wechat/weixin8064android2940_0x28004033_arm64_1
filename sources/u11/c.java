package u11;

import com.tencent.mm.ipcinvoker.wx_extension.v;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes5.dex */
public class c implements v {
    public c(e eVar) {
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, o oVar) {
        m2.j("MicroMsg.Recommend.CgiRTReportRecommdClick", "CgiRTReportRecommdClick page click errType:%d, errCode:%d, errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 == 0 && i17 == 0) {
            m2.j("MicroMsg.Recommend.CgiRTReportRecommdClick", "report success", null);
        } else {
            m2.e("MicroMsg.Recommend.CgiRTReportRecommdClick", "report fail", null);
        }
    }
}
