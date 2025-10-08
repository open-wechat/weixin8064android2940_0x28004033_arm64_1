package wk;

import com.tencent.mm.sdk.platformtools.m2;
import tq4.lf;

/* loaded from: classes13.dex */
public class m0 implements Runnable {
    public m0(p0 p0Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.e("MicroMsg.SceneVoice.Recorder", "start record timeout", null);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.idkeyStat(357L, 51L, 1L, true);
        if (!p0.f392594v) {
            if (lf.f366630k) {
                g0Var.i("Record", "start record timeout", null);
            }
            g0Var.idkeyStat(357L, 52L, 1L, true);
        }
        p0.f392594v = true;
    }
}
