package com.tencent.mm.plugin.appbrand.floatball;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class f implements ji1.k0 {

    /* renamed from: a */
    public final /* synthetic */ i f73664a;

    /* renamed from: b */
    public final /* synthetic */ int f73665b;

    public f(i iVar, int i16) {
        this.f73664a = iVar;
        this.f73665b = i16;
    }

    @Override // ji1.k0
    public final void c(ji1.j0 j0Var) {
        boolean zH = j0Var.h();
        i iVar = this.f73664a;
        m2.j(iVar.f73680w, "onCheckResult#onClose, isOk: " + zH, null);
        if (zH) {
            iVar.w2(this.f73665b);
            return;
        }
        iVar.a0();
        iVar.f87776n.q(true);
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.s sVarC = com.tencent.mm.plugin.appbrand.jsapi.bluetooth.i.f75570b.c(iVar.f73679v);
        if (sVarC != null) {
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.s.s4(sVarC, false, 1, null);
        }
    }
}
