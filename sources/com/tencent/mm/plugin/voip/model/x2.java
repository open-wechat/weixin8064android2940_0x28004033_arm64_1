package com.tencent.mm.plugin.voip.model;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes13.dex */
public class x2 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e3 f166872d;

    public x2(e3 e3Var) {
        this.f166872d = e3Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        int i16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipServiceEx", "voip called out of time,now destroy...", null);
        e3 e3Var = this.f166872d;
        if (3 == e3Var.f166394a.f166454a && (i16 = e3Var.f166396c) != 0 && i16 == e3Var.e()) {
            e3Var.f166396c = 0;
            e3Var.f166394a.v(5, -9000, "", -1);
        }
        return false;
    }
}
