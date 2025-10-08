package u70;

import com.tencent.mm.repairer.config.remark.RepairerConfigRecommendRemarkChattingTimeLimit;

/* loaded from: classes.dex */
public final class m2 {

    /* renamed from: a */
    public static final m2 f370542a = new m2();

    public final long a() {
        return qy1.d.g().c(new RepairerConfigRecommendRemarkChattingTimeLimit()) * 60 * 1000;
    }

    public final long b(String str) {
        if (str == null) {
            str = "";
        }
        long j16 = f0.f370466a.e(str).getLong(3);
        if (j16 > 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemarkRecommendConfig", "getTalkerAddTime() sayHiTime: " + qp4.m1.e(j16), null);
            return j16;
        }
        long jC = zu4.e.f447591a.c(str) * 1000;
        long jMax = Math.max(j16, jC);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemarkRecommendConfig", "getTalkerAddTime() sayHiTime: " + qp4.m1.e(j16) + " contactCreateTime " + qp4.m1.e(jC) + ", addTime: " + jMax, null);
        return jMax;
    }
}
