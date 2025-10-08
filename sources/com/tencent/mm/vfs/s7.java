package com.tencent.mm.vfs;

/* loaded from: classes6.dex */
public class s7 implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        boolean zBooleanValue;
        com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("VFSStrategy");
        long j16 = r4VarH.getLong("VFSSwitchReportTime", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j16 <= 0 || jCurrentTimeMillis - j16 >= 259200000) {
            r4VarH.y("VFSSwitchReportTime", jCurrentTimeMillis);
            ql3.f fVar = ql3.f.INSTANCE;
            fVar.idkeyStat(1317L, 0L, 1L, true);
            synchronized (t7.class) {
                if (t7.f199875a == null) {
                    t7.f199875a = Boolean.valueOf(com.tencent.mm.sdk.platformtools.r4.H("extmig_status_memo_storage").getBoolean("key_is_olddata_ignored_v2", false));
                }
                zBooleanValue = t7.f199875a.booleanValue();
            }
            if (zBooleanValue) {
                fVar.idkeyStat(1317L, 1L, 1L, true);
            }
            fVar.idkeyStat(1317L, 3L, 1L, true);
            fVar.idkeyStat(1317L, 5L, 1L, true);
            fVar.idkeyStat(1317L, 7L, 1L, true);
            fVar.idkeyStat(1317L, 9L, 1L, true);
        }
    }
}
