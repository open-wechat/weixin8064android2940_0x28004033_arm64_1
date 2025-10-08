package ws2;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.service.d4;
import com.tencent.mm.plugin.appbrand.service.l4;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.HashSet;
import ox0.t1;
import r53.i3;
import rg0.j1;
import rs2.d0;

/* loaded from: classes9.dex */
public class k extends com.tencent.mm.plugin.fts.ui.a {
    @Override // is2.k
    public int getType() {
        return 64;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public js2.g o(int i16, is2.i iVar) {
        int i17 = (i16 - iVar.f272329a) - 1;
        js2.g gVarP = (i17 >= iVar.f272334f.size() || i17 < 0) ? null : p(262144, i16, (fs2.w) iVar.f272334f.get(i17), iVar);
        if (gVarP != null) {
            gVarP.f283912j = i17 + 1;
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
        hashSet.add("62");
        if (cv0.c.f((String) j1.u().d().l(274436, null))) {
            hashSet.add("65");
        }
        ((sj1.u) j1.s(sj1.u.class)).getClass();
        hashSet.add("63");
        ((qw4.a) ((d4) n0.c(d4.class))).getClass();
        if (!(((u1) ((i3) j1.s(i3.class))).ga().p("appbrandcustomerservicemsg") != null)) {
            hashSet.add(String.valueOf(69));
        }
        if (!((qw4.j) ((l4) n0.c(l4.class))).aa()) {
            hashSet.add(String.valueOf(71));
        }
        if (!((t1) ((mx0.y) n0.c(mx0.y.class))).aa()) {
            hashSet.add(String.valueOf(74));
        }
        if (!((u1) ((i3) j1.s(i3.class))).fa().n("gh_b4af18eac3d5", true).u2()) {
            hashSet.add(String.valueOf(73));
        }
        if (!((u1) ((i3) j1.s(i3.class))).fa().n("gh_e087bb5b95e6", true).u2()) {
            hashSet.add(String.valueOf(76));
        }
        fs2.t tVar = new fs2.t();
        tVar.f233111c = this.f129688h;
        tVar.f233122n = q3Var;
        tVar.f233118j = hashSet;
        tVar.f233121m = this;
        tVar.f233110b = 98;
        tVar.f233120l = hs2.c.f264700d;
        return ((com.tencent.mm.plugin.fts.d0) ((es2.z) n0.c(es2.z.class))).ob(4, tVar);
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public void s(fs2.u uVar, HashSet hashSet) {
        if (k(uVar.f233130e)) {
            is2.i iVar = new is2.i();
            iVar.f272333e = -6;
            iVar.f272335g = uVar.f233129d;
            iVar.f272334f = uVar.f233130e;
            iVar.f272332d = false;
            this.f129690m.add(iVar);
        }
    }
}
