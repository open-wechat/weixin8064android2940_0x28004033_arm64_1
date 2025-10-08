package ws2;

import bv4.n0;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import rs2.u1;

/* loaded from: classes9.dex */
public class n extends com.tencent.mm.plugin.fts.ui.a {
    @Override // is2.k
    public int getType() {
        return 51;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public fs2.e l(int i16, long j16, is2.i iVar) {
        if (i16 >= iVar.f272334f.size() || i16 < 0) {
            return null;
        }
        fs2.w wVar = (fs2.w) iVar.f272334f.get(i16);
        fs2.e eVar = new fs2.e();
        int i17 = wVar.f233142b;
        if (i17 == 131090) {
            eVar.f233048c = 33;
            eVar.f233052g = String.valueOf(wVar.hashCode());
            eVar.f233053h = 1;
        } else {
            if (i17 != 131089) {
                return null;
            }
            eVar.f233048c = 33;
            eVar.f233052g = String.valueOf(wVar.hashCode());
            eVar.f233053h = 2;
        }
        return eVar;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public js2.g o(int i16, is2.i iVar) {
        js2.g gVarP;
        int i17 = (i16 - iVar.f272329a) - 1;
        if (i17 >= iVar.f272334f.size() || i17 < 0) {
            gVarP = null;
        } else {
            fs2.w wVar = (fs2.w) iVar.f272334f.get(i17);
            gVarP = p(131089, i16, wVar, iVar);
            gVarP.l(wVar.f233142b, wVar.f233143c);
        }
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
        u1 u1Var = new u1(19, i17);
        u1Var.f349033q = wVar;
        u1Var.f283907e = iVar.f272335g;
        u1Var.l(wVar.f233142b, wVar.f233143c);
        return u1Var;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public fs2.c q(q3 q3Var, HashSet hashSet) {
        fs2.t tVar = new fs2.t();
        tVar.f233110b = 112;
        tVar.f233117i = 3;
        tVar.f233111c = this.f129688h;
        tVar.f233118j = hashSet;
        tVar.f233120l = hs2.b.f264699d;
        tVar.f233121m = this;
        tVar.f233122n = q3Var;
        return ((d0) ((es2.z) n0.c(es2.z.class))).ob(14, tVar);
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public void s(fs2.u uVar, HashSet hashSet) {
        if (k(uVar.f233130e)) {
            is2.i iVar = new is2.i();
            List list = uVar.f233130e;
            iVar.f272334f = list;
            iVar.f272333e = -24;
            iVar.f272335g = uVar.f233129d;
            if (list.size() > 3) {
                iVar.f272332d = true;
                iVar.f272334f = new ArrayList(iVar.f272334f.subList(0, 3));
            }
            this.f129690m.add(iVar);
        }
    }
}
