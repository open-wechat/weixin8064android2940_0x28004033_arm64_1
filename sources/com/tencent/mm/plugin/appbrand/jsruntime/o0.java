package com.tencent.mm.plugin.appbrand.jsruntime;

import com.tencent.mm.appbrand.v8.IJSRuntime$Config;

/* loaded from: classes8.dex */
public class o0 extends b {
    public o0() {
        super(new IJSRuntime$Config(null, null));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.b
    public fk.p G0(IJSRuntime$Config iJSRuntime$Config) {
        boolean z16 = fk.x.f230164a;
        return new fk.e0(iJSRuntime$Config);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.b
    public fk.q0 H0(fk.p pVar, int i16) {
        fk.e0 e0Var = (fk.e0) pVar;
        if (e0Var.B == null) {
            e0Var.B = new fk.q0(e0Var, e0Var.b(), new fk.d0(e0Var));
        }
        return e0Var.B;
    }
}
