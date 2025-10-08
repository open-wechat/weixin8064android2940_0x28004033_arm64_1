package com.tencent.mm.plugin.voip.model;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes13.dex */
public class t2 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e3 f166757d;

    public t2(e3 e3Var) {
        this.f166757d = e3Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        e3 e3Var = this.f166757d;
        g1 g1Var = e3Var.f166394a;
        boolean z16 = true;
        if (g1Var.f166478x.f166829p == 1) {
            int i16 = g1Var.f166454a;
            if (i16 != 2 && i16 != 4) {
                z16 = false;
            }
            if (z16) {
                nd4.d0.c("MicroMsg.Voip.VoipServiceEx", "call timeout!");
                g1 g1Var2 = e3Var.f166394a;
                g1Var2.f166478x.Q1.f166663a = 101;
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11521, Integer.valueOf(yc4.v.fa().m()), Long.valueOf(yc4.v.fa().n()), Long.valueOf(yc4.v.fa().o()), 4, Long.valueOf(System.currentTimeMillis()), Long.valueOf(System.currentTimeMillis()));
                g1Var2.f166480z.K();
                e3Var.b(4);
            }
        }
        return false;
    }
}
