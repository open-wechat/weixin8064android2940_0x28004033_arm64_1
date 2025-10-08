package com.tencent.mm.app;

import com.tencent.mm.network.AccInfo;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class f0 extends com.tencent.mm.network.e1 {
    public f0(e0 e0Var) {
    }

    @Override // com.tencent.mm.network.f1
    public boolean G0() {
        return true;
    }

    @Override // com.tencent.mm.network.f1
    public void h8(AccInfo accInfo) {
        if (accInfo != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceConnection", "backup AccInfo, hash:%s CgiKeyLength:[%d,%d]", accInfo.B, Integer.valueOf(accInfo.F()[0].length()), Integer.valueOf(accInfo.F()[1].length()));
        }
        if (nt0.b.b()) {
            try {
                rg0.j1.i();
                rg0.j1.b().f345547e.a(accInfo);
            } catch (Throwable th6) {
                boolean z16 = x8.f182599a;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AccInfoCacheInWorker", "tryBackupToWorker Exception:%s", com.tencent.mm.sdk.platformtools.c4.c(th6));
            }
        }
    }
}
