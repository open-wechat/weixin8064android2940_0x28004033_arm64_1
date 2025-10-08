package com.tencent.mm.plugin.multitalk.ilinkservice;

import android.os.Bundle;

/* loaded from: classes8.dex */
class g4 implements com.tencent.mm.ipcinvoker.k0 {
    private g4() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        Bundle bundle = new Bundle();
        boolean z16 = gp.b.H() || nd4.p0.d() || nd4.p0.f() || nd4.p0.e();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "steve: check voip state:%b,%b,%b,%b,%b", Boolean.valueOf(z16), Boolean.valueOf(gp.b.H()), Boolean.valueOf(nd4.p0.d()), Boolean.valueOf(nd4.p0.f()), Boolean.valueOf(nd4.p0.e()));
        bundle.putBoolean("is_in_voip", z16);
        return bundle;
    }
}
