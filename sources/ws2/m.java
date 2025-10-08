package ws2;

import bv4.n0;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.HashSet;
import rs2.u1;

/* loaded from: classes9.dex */
public class m extends com.tencent.mm.plugin.fts.ui.a {
    @Override // is2.k
    public int getType() {
        return 4352;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public js2.g o(int i16, is2.i iVar) {
        u1 u1Var;
        int i17 = (i16 - iVar.f272329a) - 1;
        if (i17 >= iVar.f272334f.size() || i17 < 0) {
            u1Var = null;
        } else {
            fs2.w wVar = (fs2.w) iVar.f272334f.get(i17);
            u1Var = new u1(19, i16);
            u1Var.f349033q = wVar;
            u1Var.f283907e = iVar.f272335g;
            u1Var.l(wVar.f233142b, wVar.f233143c);
        }
        if (u1Var != null) {
            u1Var.f283912j = i17 + 1;
        }
        return u1Var;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public fs2.c q(q3 q3Var, HashSet hashSet) {
        fs2.t tVar = new fs2.t();
        tVar.f233111c = this.f129688h;
        tVar.f233115g = new int[]{131089, 131090};
        tVar.f233120l = hs2.b.f264699d;
        tVar.f233118j = hashSet;
        tVar.f233121m = this;
        tVar.f233122n = q3Var;
        tVar.f233110b = 113;
        return ((d0) ((es2.z) n0.c(es2.z.class))).ob(14, tVar);
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public void s(fs2.u uVar, HashSet hashSet) {
        if (k(uVar.f233130e)) {
            is2.i iVar = new is2.i();
            iVar.f272333e = -24;
            iVar.f272334f = uVar.f233130e;
            iVar.f272335g = uVar.f233129d;
            iVar.f272332d = false;
            this.f129690m.add(iVar);
        }
    }
}
