package com.tencent.mm.xwebutil;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class v0 extends com.tencent.matrix.lifecycle.g {

    /* renamed from: b */
    public final /* synthetic */ int f201514b;

    public v0(int i16) {
        this.f201514b = i16;
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void a() {
        m2.j("XWeb.MM.XWebUtil", "onEnterBackground, try force kill child process in " + this.f201514b + "ms", null);
        rd5.u0 u0Var = rd5.t0.f344539d;
        u0 u0Var2 = new u0(this);
        long j16 = (long) this.f201514b;
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.w(u0Var2, j16, null);
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void b() {
        m2.j("XWeb.MM.XWebUtil", "onExitBackground", null);
    }
}
