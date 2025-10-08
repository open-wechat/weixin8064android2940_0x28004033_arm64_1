package nx0;

import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.f7;
import com.tencent.mm.storage.h7;

/* loaded from: classes7.dex */
public final class k0 implements f7 {
    @Override // com.tencent.mm.storage.f7
    public int g0(d3 d3Var, boolean z16) {
        return (d3Var == null || !d3.g4(d3Var.h1())) ? -1 : 1;
    }

    @Override // com.tencent.mm.storage.f7
    public d3 get(String str) {
        if ((str == null || str.length() == 0) || !d3.g4(str)) {
            return null;
        }
        n0 n0Var = n0.f315064a;
        if (str == null || str.length() == 0) {
            return null;
        }
        rj.j jVar = n0.f315066c;
        d3 d3Var = (d3) ((on0.f) jVar).i(str);
        if (d3Var != null) {
            String strH1 = d3Var.h1();
            if (!(strH1 == null || strH1.length() == 0)) {
                return d3Var;
            }
        }
        g0 g0VarB = n0.b(str);
        d3 d3VarD0 = g0VarB != null ? g0VarB.D0() : null;
        n0 n0Var2 = n0.f315064a;
        if (d3VarD0 == null) {
            return d3VarD0;
        }
        ((on0.f) jVar).j(str, d3VarD0);
        return d3VarD0;
    }

    @Override // com.tencent.mm.storage.f7
    public void o0(h7 h7Var, d3 d3Var) {
    }
}
