package dq2;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import i14.z;
import rg0.j1;

/* loaded from: classes10.dex */
public class g implements z {
    public g(h hVar) {
    }

    @Override // i14.z
    public void e(int i16, String str) {
        if (!jd5.b.c()) {
            m2.j("MicroMsg.DummyBiometricPayManager", "init failed: %s, %s", Integer.valueOf(i16), str);
            g0.INSTANCE.y(1104, 43);
        } else {
            m2.j("MicroMsg.DummyBiometricPayManager", "init success: %s", Integer.valueOf(i16));
            x xVar = new x();
            xVar.prepare();
            j1.q(o.class, xVar);
        }
    }
}
