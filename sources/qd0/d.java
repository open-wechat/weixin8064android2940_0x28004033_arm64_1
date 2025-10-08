package qd0;

import com.tencent.mm.recovery.RecoveryInitializer;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.tinker.entry.ApplicationLike;

/* loaded from: classes9.dex */
public final class d extends b {
    @Override // qd0.b
    public int b(ApplicationLike applicationLike) {
        boolean z16;
        try {
            z16 = !RecoveryInitializer.init(applicationLike.getApplication());
        } catch (Throwable th6) {
            m2.n("MicroMsg.RecoveryFuse", th6, "recovery init fail", new Object[0]);
            String str = z.f182616a;
            z16 = false;
        }
        return z16 ? 1 : 0;
    }

    @Override // qd0.b
    public String c() {
        return "recovery";
    }
}
