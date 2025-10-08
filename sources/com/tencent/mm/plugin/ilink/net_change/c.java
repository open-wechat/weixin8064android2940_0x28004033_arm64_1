package com.tencent.mm.plugin.ilink.net_change;

import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes6.dex */
public final class c implements a {

    /* renamed from: a, reason: collision with root package name */
    public final b f133958a = new b();

    @Override // com.tencent.mm.plugin.ilink.net_change.a
    public void a() {
        m2.j("MicroMsg.NetworkChangeMainProcessImpl", "startListen: ", null);
        j1.n().a(this.f133958a);
    }

    @Override // com.tencent.mm.plugin.ilink.net_change.a
    public void b() {
        m2.j("MicroMsg.NetworkChangeMainProcessImpl", "stopListen: ", null);
        j1.n().d(this.f133958a);
    }
}
