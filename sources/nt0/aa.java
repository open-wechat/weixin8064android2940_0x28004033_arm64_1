package nt0;

import java.util.Set;

/* loaded from: classes7.dex */
public final class aa extends ug0.k {
    @Override // jt4.a
    public Set A3() {
        return ph5.o1.a(new com.tencent.mm.storage.y0());
    }

    @Override // ug0.k
    public boolean D3() {
        return false;
    }

    @Override // ug0.k, jt4.b
    public ht4.i0 L2() {
        ht4.i0 i0VarL2 = super.L2();
        if (i0VarL2 != null || !rg0.j1.a()) {
            return i0VarL2;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(rg0.j1.u().h());
        sb6.append("UnEncryptNewBiz.db");
        return B3(sb6.toString()) ? super.L2() : i0VarL2;
    }
}
