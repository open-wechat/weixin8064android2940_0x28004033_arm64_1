package bf3;

import bv4.n0;
import bv4.w;
import com.tencent.mm.autogen.mmdata.rpt.PreloadClientReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import jp1.s;
import kotlin.jvm.internal.o;
import we3.n;

@cv4.b
/* loaded from: classes7.dex */
public final class e extends w implements s {
    public void aa(long j16, String fromUser, long j17, long j18, long j19) {
        o.g(fromUser, "fromUser");
        PreloadClientReportStruct preloadClientReportStruct = new PreloadClientReportStruct();
        preloadClientReportStruct.f56931d = 1L;
        preloadClientReportStruct.f56932e = 4L;
        preloadClientReportStruct.p(fromUser);
        preloadClientReportStruct.q(String.valueOf(j16));
        preloadClientReportStruct.f56936i = j17;
        preloadClientReportStruct.f56939l = j18;
        preloadClientReportStruct.f56940m = j19 / 1000;
        String strM = preloadClientReportStruct.m();
        m2.j("MicroMsg.PreloadReportFeatureService", "report 27004 C2C file click:%s", strM);
        ql3.f.INSTANCE.kvStat(27004, strM);
    }

    public void da(long j16, String fromUser, boolean z16, long j17) {
        o.g(fromUser, "fromUser");
        PreloadClientReportStruct preloadClientReportStruct = new PreloadClientReportStruct();
        preloadClientReportStruct.f56931d = 3L;
        preloadClientReportStruct.f56932e = 4L;
        preloadClientReportStruct.p(fromUser);
        preloadClientReportStruct.q(String.valueOf(j16));
        preloadClientReportStruct.f56936i = 1L;
        preloadClientReportStruct.f56940m = j17 / 1000;
        preloadClientReportStruct.f56939l = z16 ? 2L : 1L;
        if (ff3.k.f228714a.c(4, fromUser) != 0) {
            n nVar = (n) n0.c(n.class);
            nVar.requireAccountInitialized();
            jf3.a aVarM3 = nVar.A.M3(j16 + "_4");
            if (aVarM3 != null && aVarM3.Q0() != aVarM3.I0()) {
                preloadClientReportStruct.f56936i = 2L;
                preloadClientReportStruct.f56939l = 2L;
            }
        }
        String strM = preloadClientReportStruct.m();
        m2.j("MicroMsg.PreloadReportFeatureService", "report 27004 C2C file receive:%s", strM);
        ql3.f.INSTANCE.kvStat(27004, strM);
    }

    public void fa(long j16, String fromUser, long j17, long j18, boolean z16, long j19, boolean z17) {
        o.g(fromUser, "fromUser");
        PreloadClientReportStruct preloadClientReportStruct = new PreloadClientReportStruct();
        preloadClientReportStruct.f56931d = z17 ? 4L : 1L;
        preloadClientReportStruct.f56932e = z16 ? 2L : 1L;
        preloadClientReportStruct.p(fromUser);
        preloadClientReportStruct.q(String.valueOf(j16));
        preloadClientReportStruct.f56936i = j17;
        preloadClientReportStruct.f56939l = j18;
        preloadClientReportStruct.f56940m = j19 / 1000;
        String strM = preloadClientReportStruct.m();
        m2.j("MicroMsg.PreloadReportFeatureService", "report 27004 C2C image click:%s", strM);
        ql3.f.INSTANCE.kvStat(27004, strM);
    }

    public void ga(long j16, long j17, String fromUser, long j18, long j19, long j26, long j27) {
        o.g(fromUser, "fromUser");
        PreloadClientReportStruct preloadClientReportStruct = new PreloadClientReportStruct();
        preloadClientReportStruct.f56931d = 12L;
        preloadClientReportStruct.f56932e = j16;
        preloadClientReportStruct.p(fromUser);
        preloadClientReportStruct.q(String.valueOf(j17));
        preloadClientReportStruct.f56937j = j18;
        preloadClientReportStruct.f56938k = j19;
        preloadClientReportStruct.f56940m = j27 / 1000;
        preloadClientReportStruct.f56941n = j26;
        String strM = preloadClientReportStruct.m();
        m2.j("MicroMsg.PreloadReportFeatureService", "report 27004 C2C msg pre download end:%s", strM);
        ql3.f.INSTANCE.kvStat(27004, strM);
    }

    public void ma(long j16, long j17, String fromUser, long j18, long j19, long j26, long j27) {
        o.g(fromUser, "fromUser");
        PreloadClientReportStruct preloadClientReportStruct = new PreloadClientReportStruct();
        preloadClientReportStruct.f56931d = 11L;
        preloadClientReportStruct.f56932e = j16;
        preloadClientReportStruct.p(fromUser);
        preloadClientReportStruct.q(String.valueOf(j17));
        preloadClientReportStruct.f56937j = j18;
        preloadClientReportStruct.f56938k = j19;
        preloadClientReportStruct.f56940m = j27 / 1000;
        preloadClientReportStruct.f56941n = j26;
        String strM = preloadClientReportStruct.m();
        m2.j("MicroMsg.PreloadReportFeatureService", "report 27004 c2c msg pre download start:%s", strM);
        ql3.f.INSTANCE.kvStat(27004, strM);
    }
}
