package ws2;

import bv4.n0;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.HashSet;
import rs2.g0;
import rs2.j0;

/* loaded from: classes9.dex */
public class j extends a0 {

    /* renamed from: q, reason: collision with root package name */
    public String f416904q;

    /* renamed from: r, reason: collision with root package name */
    public String f416905r;

    /* renamed from: s, reason: collision with root package name */
    public int f416906s;

    @Override // ws2.a0, ws2.p, is2.k
    public int getType() {
        return 192;
    }

    @Override // ws2.a0, com.tencent.mm.plugin.fts.ui.a
    public g0 m(int i16, is2.i iVar) {
        rs2.r rVar = new rs2.r(i16);
        rVar.A = iVar.f272337i;
        rVar.f349146z = this.f416905r;
        return rVar;
    }

    @Override // ws2.a0, ws2.p, com.tencent.mm.plugin.fts.ui.a
    public js2.g o(int i16, is2.i iVar) {
        int i17 = iVar.f272330b ? (i16 - iVar.f272329a) - 1 : i16 - iVar.f272329a;
        if (i17 < 0 || i17 >= iVar.f272334f.size()) {
            return null;
        }
        fs2.w wVar = (fs2.w) iVar.f272334f.get(i17);
        if (wVar.f233145e.equals("no_result\u200b")) {
            return new j0(i16);
        }
        rs2.t tVar = new rs2.t(i16);
        tVar.f349119q = wVar;
        tVar.f283907e = wVar.f233162v;
        tVar.l(wVar.f233142b, wVar.f233143c);
        return tVar;
    }

    @Override // ws2.a0, ws2.p, com.tencent.mm.plugin.fts.ui.a
    public fs2.c q(q3 q3Var, HashSet hashSet) {
        this.f416907o = false;
        fs2.t tVar = new fs2.t();
        tVar.f233111c = this.f129688h;
        tVar.f233120l = hs2.e.f264702d;
        tVar.f233112d = this.f416905r;
        tVar.f233113e = this.f416900p;
        tVar.f233114f = this.f416904q;
        tVar.f233121m = this;
        tVar.f233122n = q3Var;
        tVar.f233110b = 11;
        return ((d0) ((es2.z) n0.c(es2.z.class))).ob(3, tVar);
    }

    @Override // ws2.a0, ws2.p
    public int t() {
        return this.f416906s;
    }
}
