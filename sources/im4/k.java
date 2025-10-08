package im4;

import bv4.n0;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.plugin.fts.ui.m2;
import com.tencent.mm.sdk.platformtools.q3;
import es2.z;
import fs2.t;
import fs2.u;
import fs2.w;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.o;
import nt0.kc;

/* loaded from: classes9.dex */
public final class k extends com.tencent.mm.plugin.fts.ui.a {

    /* renamed from: o, reason: collision with root package name */
    public long f271087o;

    @Override // is2.k
    public int getType() {
        return 272;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a, is2.k
    public List i(long j16) {
        ArrayList arrayList = new ArrayList();
        if (this.f129687g > 0) {
            for (is2.i iVar : this.f129690m) {
                int size = iVar.f272334f.size() + iVar.f272338j;
                for (int i16 = 0; i16 < size; i16++) {
                    fs2.e eVarL = l(i16, j16, iVar);
                    if (eVarL != null) {
                        eVarL.f233051f = this.f271087o - j16;
                        eVarL.f233047b = iVar.f272330b ? iVar.f272329a + i16 + 1 : iVar.f272329a + i16;
                        eVarL.f233049d = 1;
                        eVarL.f233046a = i16;
                        eVarL.f233057l = m2.b(((w) iVar.f272334f.get(i16)).f233142b, ((w) iVar.f272334f.get(i16)).f233143c, ((w) iVar.f272334f.get(i16)).f233159s);
                        arrayList.add(eVarL);
                    }
                }
                if (iVar.f272332d) {
                    fs2.e eVar = new fs2.e();
                    eVar.f233052g = String.valueOf(iVar.hashCode());
                    eVar.f233049d = 2;
                    eVar.f233046a = size;
                    eVar.f233048c = 36;
                    eVar.f233051f = this.f271087o - j16;
                    eVar.f233047b = iVar.f272331c;
                    arrayList.add(eVar);
                }
            }
        }
        return arrayList;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public fs2.e l(int i16, long j16, is2.i nativeItem) {
        o.g(nativeItem, "nativeItem");
        if (i16 >= nativeItem.f272334f.size() || i16 < 0) {
            return null;
        }
        w wVar = (w) nativeItem.f272334f.get(i16);
        fs2.e eVar = new fs2.e();
        eVar.f233052g = String.valueOf(wVar.hashCode());
        eVar.f233048c = 36;
        eVar.f233055j = wVar.f233145e;
        return eVar;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public js2.g o(int i16, is2.i nativeItem) {
        js2.g gVarP;
        o.g(nativeItem, "nativeItem");
        int i17 = (i16 - nativeItem.f272329a) - 1;
        if (i17 >= nativeItem.f272334f.size() || i17 < 0) {
            gVarP = null;
        } else {
            w wVar = (w) nativeItem.f272334f.get(i17);
            o.d(wVar);
            gVarP = p(655360, i16, wVar, nativeItem);
        }
        if (gVarP != null) {
            gVarP.f283912j = i17 + 1;
            if (i17 == nativeItem.f272334f.size() - 1) {
                gVarP.f283906d = false;
            }
        }
        return gVarP;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public js2.g p(int i16, int i17, w matchInfo, is2.i nativeItem) {
        o.g(matchInfo, "matchInfo");
        o.g(nativeItem, "nativeItem");
        f fVar = new f(i17);
        fVar.f271081q = matchInfo;
        fVar.f283907e = nativeItem.f272335g;
        fVar.l(matchInfo.f233142b, matchInfo.f233143c);
        return fVar;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public fs2.c q(q3 q3Var, HashSet hashSet) {
        t tVar = new t();
        tVar.f233111c = this.f129688h;
        tVar.f233120l = hs2.d.f264701d;
        tVar.f233121m = this;
        tVar.f233122n = q3Var;
        tVar.f233118j = hashSet;
        fs2.c cVarOb = ((d0) ((z) n0.c(z.class))).ob(15, tVar);
        this.f271087o = kc.c();
        return cVarOb;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public void s(u ftsResult, HashSet hashSet) {
        o.g(ftsResult, "ftsResult");
        if (k(ftsResult.f233130e)) {
            is2.i iVar = new is2.i();
            iVar.f272333e = -28;
            List list = ftsResult.f233130e;
            iVar.f272334f = list;
            iVar.f272335g = ftsResult.f233129d;
            if (list.size() > 1) {
                iVar.f272332d = true;
                iVar.f272334f = new ArrayList(iVar.f272334f.subList(0, 1));
            }
            this.f129690m.add(iVar);
        }
    }
}
