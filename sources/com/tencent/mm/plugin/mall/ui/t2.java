package com.tencent.mm.plugin.mall.ui;

import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;

/* loaded from: classes4.dex */
public class t2 implements j11.z0 {
    public t2(MallWalletUI mallWalletUI) {
    }

    @Override // j11.z0
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallWalletUI", "onAppBrandProcessDied", null);
        ((oc) ((b5) bv4.n0.c(b5.class))).Na(this);
    }

    @Override // j11.z0
    public void b() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallWalletUI", "onAppBrandPreconditionError", null);
        ((oc) ((b5) bv4.n0.c(b5.class))).Na(this);
    }

    @Override // j11.z0
    public void c(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallWalletUI", "onTriggerHalfScreenShare", null);
    }

    @Override // j11.z0
    public void d() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallWalletUI", "onAppBrandUIEnter", null);
    }

    @Override // j11.z0
    public void e(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallWalletUI", "onAppBrandUIExit\uff1a%s", Boolean.valueOf(z16));
        ((oc) ((b5) bv4.n0.c(b5.class))).Na(this);
    }
}
