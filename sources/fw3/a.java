package fw3;

import com.tencent.mm.plugin.sns.model.d6;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.a2;
import com.tencent.mm.plugin.sns.storage.k2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import cw3.q0;
import gl.na;
import nt0.w1;

/* loaded from: classes4.dex */
public class a {
    /* JADX WARN: Removed duplicated region for block: B:124:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(android.os.CancellationSignal r54, long r55) {
        /*
            Method dump skipped, instructions count: 1055
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fw3.a.b(android.os.CancellationSignal, long):void");
    }

    public void a() {
        SnsMethodCalculate.markStartTimeMs("cleanSnsTables", "com.tencent.mm.plugin.sns.clean.SnsCleanStorageManager");
        m2.j("MicroMsg.SnsCleanStorageManager", "cleanSnsTables.", null);
        r4.H("SnsMMKV").C("SnsMMKVDeleteTable", true);
        k2 k2Var = l4.ic().f156212d;
        SnsMethodCalculate.markStartTimeMs("deleteTable", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jB = 0;
        try {
            try {
                jB = k2Var.b(-1L);
                k2Var.i(na.TABLE_NAME, "DROP TABLE SnsInfo");
                k2Var.i(na.TABLE_NAME, a2.f156196h[0]);
            } catch (Exception e16) {
                m2.e("MicroMsg.SnsInfoStorage", "drop table Error :" + e16.getMessage(), null);
            }
            k2Var.h(jB);
            m2.j("MicroMsg.SnsInfoStorage", "deleteTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            SnsMethodCalculate.markEndTimeMs("deleteTable", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            l4.hc().X1();
            ((d6) q0.b()).e(2, w1.s(), true, true, 0);
            SnsMethodCalculate.markEndTimeMs("cleanSnsTables", "com.tencent.mm.plugin.sns.clean.SnsCleanStorageManager");
        } catch (Throwable th6) {
            k2Var.h(jB);
            SnsMethodCalculate.markEndTimeMs("deleteTable", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            throw th6;
        }
    }
}
