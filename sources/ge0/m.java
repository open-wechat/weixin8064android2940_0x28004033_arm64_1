package ge0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import rg0.j1;

/* loaded from: classes7.dex */
public class m implements Runnable {
    public m(n nVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.WXHardCoderJNI", "reportHardcoderRunnable start to run", null);
        j1.i();
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_REPORT_HARDCODER_TIME_LONG;
        long jLongValue = ((Long) r2VarD.m(y2Var, 0L)).longValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - jLongValue > 86400000 || jLongValue > jCurrentTimeMillis) {
            j1.i();
            j1.u().d().x(y2Var, Long.valueOf(jCurrentTimeMillis));
            ot4.d.b(new l(this), "reportHardCoder");
        }
    }
}
