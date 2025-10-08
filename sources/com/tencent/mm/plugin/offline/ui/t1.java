package com.tencent.mm.plugin.offline.ui;

import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;

/* loaded from: classes10.dex */
public class t1 implements j11.z0 {

    /* renamed from: a */
    public final /* synthetic */ u1 f143925a;

    public t1(u1 u1Var) {
        this.f143925a = u1Var;
    }

    @Override // j11.z0
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "onAppBrandProcessDied", null);
        this.f143925a.f143932e.D1 = true;
        ((oc) ((b5) bv4.n0.c(b5.class))).Na(this);
    }

    @Override // j11.z0
    public void b() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "onAppBrandPreconditionError", null);
        ((oc) ((b5) bv4.n0.c(b5.class))).Na(this);
    }

    @Override // j11.z0
    public void c(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "onTriggerHalfScreenShare", null);
    }

    @Override // j11.z0
    public void d() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "onAppBrandUIEnter", null);
    }

    @Override // j11.z0
    public void e(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "onAppBrandUIExit\uff1a%s", Boolean.valueOf(z16));
        this.f143925a.f143932e.D1 = true;
        ((oc) ((b5) bv4.n0.c(b5.class))).Na(this);
    }
}
