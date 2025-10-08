package ws2;

import bv4.n0;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import rs2.u1;

/* loaded from: classes9.dex */
public class h extends com.tencent.mm.plugin.fts.ui.a {
    @Override // is2.k
    public int getType() {
        return 32;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public fs2.e l(int i16, long j16, is2.i iVar) {
        if (i16 >= iVar.f272334f.size() || i16 < 0) {
            return null;
        }
        fs2.w wVar = (fs2.w) iVar.f272334f.get(i16);
        fs2.e eVar = new fs2.e();
        eVar.f233052g = String.valueOf(wVar.hashCode());
        int i17 = wVar.f233142b;
        if (i17 != 131072 && i17 != 131081) {
            return null;
        }
        eVar.f233048c = 3;
        return eVar;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public js2.g o(int i16, is2.i iVar) {
        int i17;
        js2.g gVar = null;
        if (iVar.f272330b) {
            i17 = (i16 - iVar.f272329a) - 1;
            if (i17 < iVar.f272334f.size() && i17 >= 0) {
                fs2.w wVar = (fs2.w) iVar.f272334f.get(i17);
                js2.g gVarP = p(wVar.f233142b, i16, wVar, iVar);
                if (gVarP != null) {
                    gVarP.l(wVar.f233142b, wVar.f233143c);
                }
                gVar = gVarP;
            }
        } else {
            i17 = 0;
        }
        if (gVar != null) {
            gVar.f283912j = i17 + 1;
            if (i17 == iVar.f272334f.size() - 1) {
                gVar.f283906d = false;
            }
        }
        return gVar;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public js2.g p(int i16, int i17, fs2.w wVar, is2.i iVar) {
        int i18 = wVar.f233142b;
        if (i18 != 131072 && i18 != 131081) {
            return null;
        }
        u1 u1Var = new u1(i17);
        u1Var.f349033q = wVar;
        u1Var.f283907e = iVar.f272335g;
        u1Var.l(wVar.f233142b, wVar.f233143c);
        return u1Var;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public fs2.c q(q3 q3Var, HashSet hashSet) {
        fs2.t tVar = new fs2.t();
        tVar.f233110b = 64;
        tVar.f233111c = this.f129688h;
        tVar.f233115g = new int[]{131072, 131081};
        tVar.f233117i = 3;
        tVar.f233120l = hs2.b.f264699d;
        tVar.f233118j = hashSet;
        tVar.f233121m = this;
        tVar.f233122n = q3Var;
        this.f129691n = hashSet;
        return ((d0) ((es2.z) n0.c(es2.z.class))).ob(2, tVar);
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public void s(fs2.u uVar, HashSet hashSet) {
        is2.i iVar = new is2.i();
        iVar.f272333e = -4;
        List list = uVar.f233130e;
        iVar.f272334f = list;
        iVar.f272330b = k(list);
        iVar.f272335g = uVar.f233129d;
        if (iVar.f272334f.size() > 3) {
            iVar.f272332d = true;
            iVar.f272334f = new ArrayList(iVar.f272334f.subList(0, 3));
        }
        if (k(uVar.f233130e)) {
            this.f129690m.add(iVar);
        }
    }
}
