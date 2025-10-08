package ws2;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import rs2.d0;

/* loaded from: classes9.dex */
public class l extends com.tencent.mm.plugin.fts.ui.a {
    @Override // is2.k
    public int getType() {
        return 64;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public fs2.e l(int i16, long j16, is2.i iVar) {
        if (i16 >= iVar.f272334f.size() || i16 < 0) {
            return null;
        }
        fs2.w wVar = (fs2.w) iVar.f272334f.get(i16);
        fs2.e eVar = new fs2.e();
        eVar.f233052g = String.valueOf(wVar.hashCode());
        eVar.f233048c = 10;
        return eVar;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public js2.g o(int i16, is2.i iVar) {
        int i17 = (i16 - iVar.f272329a) - 1;
        js2.g gVarP = (i17 >= iVar.f272334f.size() || i17 < 0) ? null : p(262144, i16, (fs2.w) iVar.f272334f.get(i17), iVar);
        if (gVarP != null) {
            gVarP.f283912j = i17 + 1;
            if (i17 == iVar.f272334f.size() - 1) {
                gVarP.f283906d = false;
            }
        }
        return gVarP;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public js2.g p(int i16, int i17, fs2.w wVar, is2.i iVar) {
        d0 d0Var = new d0(i17);
        d0Var.f349004q = wVar;
        d0Var.f283907e = iVar.f272335g;
        d0Var.l(wVar.f233142b, wVar.f233143c);
        return d0Var;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public fs2.c q(q3 q3Var, HashSet hashSet) {
        fs2.t tVar = new fs2.t();
        tVar.f233111c = this.f129688h;
        tVar.f233122n = q3Var;
        tVar.f233118j = hashSet;
        tVar.f233121m = this;
        tVar.f233120l = hs2.c.f264700d;
        tVar.f233110b = 97;
        return ((com.tencent.mm.plugin.fts.d0) ((es2.z) n0.c(es2.z.class))).ob(4, tVar);
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public void s(fs2.u uVar, HashSet hashSet) {
        if (k(uVar.f233130e)) {
            is2.i iVar = new is2.i();
            iVar.f272333e = -6;
            iVar.f272335g = uVar.f233129d;
            List list = uVar.f233130e;
            iVar.f272334f = list;
            if (list.size() > 1) {
                iVar.f272332d = true;
                iVar.f272334f = new ArrayList(iVar.f272334f.subList(0, 1));
            }
            this.f129690m.add(iVar);
        }
    }
}
