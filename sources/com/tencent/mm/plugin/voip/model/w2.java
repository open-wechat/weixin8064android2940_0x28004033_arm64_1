package com.tencent.mm.plugin.voip.model;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes13.dex */
public class w2 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e3 f166868d;

    public w2(e3 e3Var) {
        this.f166868d = e3Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        e3 e3Var = this.f166868d;
        g1 g1Var = e3Var.f166394a;
        v2protocal v2protocalVar = g1Var.f166478x;
        int i16 = v2protocalVar.f166832q;
        if (i16 == 0) {
            nd4.d0.b("MicroMsg.Voip.VoipServiceEx", eo.k.c() + " roomId == 0 ");
            e3Var.C.d();
        } else {
            if (g1Var.f166454a >= 5) {
                ed4.o oVar = new ed4.o(i16, v2protocalVar.f166841t, g1Var.S, g1Var.G, v2protocalVar.GetChannelDataTimeoutCnt());
                l1 l1Var = e3Var.f166394a.f166478x.Q1;
                if (l1Var.P != 0) {
                    l1Var.g(-1L);
                }
                l1Var.P = System.currentTimeMillis();
                oVar.O();
            }
        }
        return true;
    }
}
