package com.tencent.mm.plugin.messenger.foundation;

import com.tencent.mm.storage.d3;
import r53.b3;
import wq4.j80;
import wq4.uc4;

/* loaded from: classes7.dex */
public final class s extends ma5.c implements b3 {
    public s(o oVar) {
    }

    @Override // r53.b3
    public void R(d3 d3Var, d3 d3Var2, uc4 uc4Var, byte[] bArr, boolean z16) {
        y(new q(this, d3Var, d3Var2, uc4Var, bArr, z16));
    }

    @Override // r53.b3
    public void X(d3 d3Var, d3 d3Var2, uc4 uc4Var, byte[] bArr, boolean z16) {
        y(new r(this, d3Var, d3Var2, uc4Var, bArr, z16));
    }

    @Override // r53.b3
    public void j0(d3 d3Var, j80 j80Var) {
        y(new p(this, d3Var, j80Var));
    }
}
