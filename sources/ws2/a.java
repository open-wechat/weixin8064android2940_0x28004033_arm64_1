package ws2;

import bv4.n0;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes9.dex */
public class a extends com.tencent.mm.plugin.fts.ui.a {
    @Override // is2.k
    public int getType() {
        return 8192;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public js2.g o(int i16, is2.i iVar) {
        rs2.c cVar;
        int i17 = (i16 - iVar.f272329a) - 1;
        if (iVar.f272330b || i16 != 0) {
            cVar = null;
        } else {
            cVar = new rs2.c(i16);
            cVar.f283907e = iVar.f272335g;
        }
        if (cVar != null) {
            cVar.f283912j = i17 + 1;
        }
        return cVar;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public fs2.c q(q3 q3Var, HashSet hashSet) {
        return ((d0) ((es2.z) n0.c(es2.z.class))).ob(2, fs2.t.a(this.f129688h, new int[]{131072}, new int[]{16}, -1, hashSet, hs2.b.f264699d, this, q3Var));
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public void s(fs2.u uVar, HashSet hashSet) {
        List list = this.f129690m;
        list.clear();
        is2.i iVar = new is2.i();
        iVar.f272333e = -4;
        iVar.f272330b = false;
        iVar.f272338j = 1;
        iVar.f272335g = uVar.f233129d;
        iVar.f272334f = new ArrayList();
        list.add(iVar);
    }
}
