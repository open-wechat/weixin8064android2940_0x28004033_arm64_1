package u02;

import bv4.n0;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.sdk.platformtools.q3;
import es2.z;
import fs2.t;
import fs2.u;
import fs2.w;
import is2.i;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes9.dex */
public class g extends com.tencent.mm.plugin.fts.ui.a {
    @Override // is2.k
    public int getType() {
        return 128;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public fs2.e l(int i16, long j16, i iVar) {
        if (i16 >= iVar.f272334f.size() || i16 < 0) {
            return null;
        }
        w wVar = (w) iVar.f272334f.get(i16);
        fs2.e eVar = new fs2.e();
        eVar.f233052g = String.valueOf(wVar.hashCode());
        eVar.f233048c = 12;
        return eVar;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public js2.g o(int i16, i iVar) {
        c cVar;
        int i17 = (i16 - iVar.f272329a) - 1;
        if (i17 >= iVar.f272334f.size() || i17 < 0) {
            cVar = null;
        } else {
            w wVar = (w) iVar.f272334f.get(i17);
            cVar = new c(i16);
            cVar.f368770q = wVar;
            cVar.f283907e = iVar.f272335g;
            cVar.l(wVar.f233142b, wVar.f233143c);
            cVar.f368771r = false;
        }
        if (cVar != null) {
            cVar.f283912j = i17 + 1;
        }
        return cVar;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public fs2.c q(q3 q3Var, HashSet hashSet) {
        t tVar = new t();
        tVar.f233110b = 1;
        tVar.f233111c = this.f129688h;
        tVar.f233117i = 1;
        tVar.f233118j = hashSet;
        tVar.f233122n = q3Var;
        tVar.f233121m = this;
        return ((d0) ((z) n0.c(z.class))).ob(6, tVar);
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public void s(u uVar, HashSet hashSet) {
        if (k(uVar.f233130e)) {
            i iVar = new i();
            iVar.f272333e = -1;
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
