package com.tencent.mm.plugin.exdevice.model;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class h3 extends com.tencent.matrix.lifecycle.g {
    public h3(l3 l3Var) {
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void a() {
        try {
            if (rg0.j1.a()) {
                com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n("gh_43f2581f6fd6", true);
                boolean z16 = d3VarN != null && d3VarN.u2();
                boolean zO0 = l3.Ma().O0(rg0.j1.b().k());
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.SubCoreExDevice", "onEnterBackground haveWeSport:%s isNeedDeleteAllData:%s", Boolean.valueOf(z16), Boolean.valueOf(zO0));
                if (z16 || !zO0) {
                    return;
                }
                final wv1.d dVarMa = l3.Ma();
                dVarMa.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceRankInfoStg", "deleteAllData() called", null);
                ((rd5.t0) rd5.t0.f344539d).g(new Runnable() { // from class: wv1.d$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        m2.j("MicroMsg.ExdeviceRankInfoStg", "run: ret:%s", Boolean.valueOf(dVarMa.f417591d.i("HardDeviceRankInfo", "delete from HardDeviceRankInfo")));
                    }
                });
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.exdevice.SubCoreExDevice", e16, "", new Object[0]);
        }
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void b() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.SubCoreExDevice", "Exited deep background", null);
    }
}
