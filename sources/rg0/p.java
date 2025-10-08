package rg0;

import nt0.y9;

/* loaded from: classes9.dex */
public class p implements y9 {
    public p(y yVar) {
    }

    @Override // nt0.y9
    public void a(com.tencent.mm.network.s sVar) {
        if (sVar == null || sVar.B() == null) {
            return;
        }
        sVar.B().reset();
    }
}
