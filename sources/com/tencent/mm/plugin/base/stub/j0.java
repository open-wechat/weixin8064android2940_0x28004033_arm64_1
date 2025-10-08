package com.tencent.mm.plugin.base.stub;

import com.tencent.mm.sdk.platformtools.m2;
import nt0.y9;

/* loaded from: classes9.dex */
public class j0 implements y9 {

    /* renamed from: a */
    public final /* synthetic */ k0 f88344a;

    public j0(k0 k0Var) {
        this.f88344a = k0Var;
    }

    @Override // nt0.y9
    public void a(com.tencent.mm.network.s sVar) {
        m2.j("MicroMsg.WXCommProvider", "checkIsLogin onSceneEnd() hasLogin:%s", Boolean.valueOf(WXCommProvider.f88252m));
        this.f88344a.c(Boolean.TRUE);
    }
}
