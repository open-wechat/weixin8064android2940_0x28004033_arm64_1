package hw2;

import bv4.n0;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.f7;
import com.tencent.mm.storage.h7;

/* loaded from: classes7.dex */
public final class n implements f7 {
    @Override // com.tencent.mm.storage.f7
    public int g0(d3 d3Var, boolean z16) {
        return (d3Var != null && d3.T3(d3Var.h1())) ? 1 : -1;
    }

    @Override // com.tencent.mm.storage.f7
    public d3 get(String str) {
        if ((str == null || str.length() == 0) || !d3.T3(str)) {
            return null;
        }
        m mVarGa = ((x) n0.c(x.class)).ga(((ow2.h) ((dw2.e0) n0.c(dw2.e0.class))).fa(str));
        d3 d3VarE0 = mVarGa != null ? mVarGa.E0() : new d3();
        d3VarE0.c2(str);
        return d3VarE0;
    }

    @Override // com.tencent.mm.storage.f7
    public void o0(h7 h7Var, d3 d3Var) {
    }
}
