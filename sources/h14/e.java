package h14;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import rg0.j1;

/* loaded from: classes7.dex */
public class e implements Runnable {
    public e(f fVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_SOTER_REPORT_TIMESTAMP_LONG_SYNC;
        long jLongValue = ((Long) r2VarD.m(y2Var, 0L)).longValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - jLongValue <= 86400000 || !jd5.b.c()) {
            return;
        }
        g0.INSTANCE.y(1034, 1);
        j1.u().d().x(y2Var, Long.valueOf(jCurrentTimeMillis));
    }
}
