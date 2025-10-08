package ws2;

import bv4.n0;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.HashSet;
import rs2.s1;

/* loaded from: classes9.dex */
public class e extends com.tencent.mm.plugin.fts.ui.a {
    @Override // is2.k
    public int getType() {
        return 4128;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.plugin.fts.ui.a
    public js2.g o(int i16, is2.i iVar) {
        rs2.x xVar;
        int i17 = (i16 - iVar.f272329a) - 1;
        if (i17 >= iVar.f272334f.size() || i17 < 0) {
            xVar = null;
        } else {
            fs2.w wVar = (fs2.w) iVar.f272334f.get(i17);
            if (wVar.f233145e.equals("create_chatroom\u200b")) {
                xVar = new rs2.x(i16);
                xVar.f283907e = iVar.f272335g;
            } else {
                s1 s1Var = new s1(i16);
                s1Var.f349152q = wVar;
                s1Var.f283907e = iVar.f272335g;
                s1Var.l(wVar.f233142b, wVar.f233143c);
                xVar = s1Var;
            }
        }
        if (xVar != null) {
            xVar.f283912j = i17 + 1;
        }
        return xVar;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public fs2.c q(q3 q3Var, HashSet hashSet) {
        fs2.t tVar = new fs2.t();
        tVar.f233110b = 32;
        tVar.f233111c = this.f129688h;
        tVar.f233118j = hashSet;
        tVar.f233120l = hs2.a.f264698d;
        tVar.f233121m = this;
        tVar.f233122n = q3Var;
        return ((d0) ((es2.z) n0.c(es2.z.class))).ob(2, tVar);
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public void s(fs2.u uVar, HashSet hashSet) {
        if (k(uVar.f233130e)) {
            is2.i iVar = new is2.i();
            iVar.f272333e = -3;
            iVar.f272334f = uVar.f233130e;
            iVar.f272335g = uVar.f233129d;
            iVar.f272332d = false;
            this.f129690m.add(iVar);
        }
    }
}
