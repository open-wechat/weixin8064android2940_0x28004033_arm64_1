package com.tencent.mm.plugin.voip.model;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes13.dex */
public class o0 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f166720d;

    public o0(g1 g1Var) {
        this.f166720d = g1Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        g1 g1Var = this.f166720d;
        if (g1Var.f166454a != 4) {
            return false;
        }
        nd4.d0.c("MicroMsg.Voip.VoipContext", "connect time out.. now finish..");
        g1Var.f166478x.Q1.f166663a = 105;
        g1Var.v(1, -9000, "", -1);
        return false;
    }
}
