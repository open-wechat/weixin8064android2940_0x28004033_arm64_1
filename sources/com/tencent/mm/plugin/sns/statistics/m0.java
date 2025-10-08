package com.tencent.mm.plugin.sns.statistics;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public abstract class m0 {
    public static void a(int i16, String str, int i17) {
        String str2 = String.format("%s,%s,%s,%s", Integer.valueOf(i16), str, Integer.valueOf(i17), Long.valueOf(System.currentTimeMillis()));
        m2.j("MicroMsg.SNS.SnsReportLogic", "snsRedDotAction 16172 report %s", str2);
        ql3.f.INSTANCE.kvStat(16172, str2);
    }
}
