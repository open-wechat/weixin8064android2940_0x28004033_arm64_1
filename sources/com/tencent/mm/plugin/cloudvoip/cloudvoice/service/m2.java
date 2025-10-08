package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import android.os.Bundle;

/* loaded from: classes8.dex */
class m2 implements com.tencent.mm.ipcinvoker.k0 {
    private m2() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        Bundle bundle = new Bundle();
        boolean zA1 = ((s95.m) bv4.n0.c(s95.m.class)).a1();
        boolean z16 = gp.b.H() || nd4.p0.d() || nd4.p0.f() || nd4.p0.e() || zA1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "GetIsInVoIP task isInVoip:%b isTalkingOfVoipMp:%b", Boolean.valueOf(z16), Boolean.valueOf(zA1));
        bundle.putBoolean("is_in_voip", z16);
        return bundle;
    }
}
