package wm4;

import com.tencent.mm.xeffect.IWeVisReport;

/* loaded from: classes13.dex */
public final class x3 implements IWeVisReport {
    @Override // com.tencent.mm.xeffect.IWeVisReport
    public void report(long j16, String str) {
        y3 y3Var = k4.R;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XLabEffect", "report id:" + j16 + ", value: " + str, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat((int) j16, str);
    }
}
