package ek1;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.storage.d3;
import java.util.HashSet;

/* loaded from: classes9.dex */
public class e0 extends com.tencent.mm.plugin.fts.ui.a {
    @Override // is2.k
    public int getType() {
        return 4209;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public js2.g o(int i16, is2.i iVar) {
        js2.g gVarP;
        int i17 = (i16 - iVar.f272329a) - 1;
        if (i17 >= iVar.f272334f.size() || i17 < 0) {
            gVarP = null;
        } else {
            fs2.w wVar = (fs2.w) iVar.f272334f.get(i17);
            gVarP = p(wVar.f233142b, i16, wVar, iVar);
            gVarP.l(wVar.f233142b, wVar.f233143c);
        }
        if (gVarP != null) {
            gVarP.f283912j = i17 + 1;
        }
        return gVarP;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public js2.g p(int i16, int i17, fs2.w wVar, is2.i iVar) {
        s sVar = new s(i17);
        sVar.f221872q = wVar;
        sVar.f283907e = iVar.f272335g;
        sVar.l(wVar.f233142b, wVar.f233143c);
        return sVar;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public fs2.c q(q3 q3Var, HashSet hashSet) {
        hashSet.add("gh_43f2581f6fd6");
        hashSet.addAll(d3.u3());
        if (1 == ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_minishop_plugin_enabled, 1)) {
            hashSet.add("gh_579db1f2cf89");
        }
        hashSet.add("gh_25d9ac85a4bc");
        return ((com.tencent.mm.plugin.fts.d0) ((es2.z) n0.c(es2.z.class))).ob(2, fs2.t.a(this.f129688h, new int[]{2097171}, null, -1, hashSet, hs2.b.f264699d, this, q3Var));
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public void s(fs2.u uVar, HashSet hashSet) {
        if (k(uVar.f233130e)) {
            is2.i iVar = new is2.i();
            iVar.f272333e = -27;
            iVar.f272335g = uVar.f233129d;
            iVar.f272334f = uVar.f233130e;
            this.f129690m.add(iVar);
        }
    }
}
