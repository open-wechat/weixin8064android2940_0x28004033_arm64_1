package im4;

import bv4.n0;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.plugin.fts.ui.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.wcdb.base.Value;
import cz.f0;
import cz.t;
import es2.z;
import fs2.u;
import fs2.w;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.o;
import nt0.kc;
import ox.k2;

/* loaded from: classes9.dex */
public final class h extends com.tencent.mm.plugin.fts.ui.a {

    /* renamed from: o, reason: collision with root package name */
    public long f271086o;

    @Override // is2.k
    public int getType() {
        return 4368;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a, is2.k
    public List i(long j16) {
        ArrayList arrayList = new ArrayList();
        List list = this.f129690m;
        if (!list.isEmpty() && this.f271086o > 0) {
            Object element = list.get(0);
            is2.i iVar = (is2.i) element;
            int size = iVar.f272334f.size();
            for (int i16 = 0; i16 < size; i16++) {
                o.f(element, "element");
                is2.i iVar2 = (is2.i) element;
                fs2.e eVarL = l(i16, j16, iVar2);
                if (eVarL != null) {
                    eVarL.f233051f = this.f271086o - j16;
                    eVarL.f233047b = iVar2.f272330b ? iVar2.f272329a + i16 + 1 : iVar2.f272329a + i16;
                    eVarL.f233049d = 1;
                    eVarL.f233046a = i16;
                    eVarL.f233057l = m2.b(((w) iVar2.f272334f.get(i16)).f233142b, ((w) iVar2.f272334f.get(i16)).f233143c, ((w) iVar2.f272334f.get(i16)).f233159s);
                    arrayList.add(eVarL);
                }
            }
            if (iVar.f272332d) {
                fs2.e eVar = new fs2.e();
                eVar.f233052g = String.valueOf(iVar.hashCode());
                eVar.f233049d = 2;
                eVar.f233046a = size;
                eVar.f233048c = 36;
                eVar.f233051f = this.f271086o - j16;
                eVar.f233047b = iVar.f272331c;
                arrayList.add(eVar);
            }
        }
        return arrayList;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public fs2.e l(int i16, long j16, is2.i nativeItem) {
        t tVar;
        o.g(nativeItem, "nativeItem");
        String text = null;
        if (i16 >= nativeItem.f272334f.size() || i16 < 0) {
            return null;
        }
        w wVar = (w) nativeItem.f272334f.get(i16);
        fs2.e eVar = new fs2.e();
        eVar.f233052g = String.valueOf(wVar.hashCode());
        eVar.f233048c = 36;
        k2 k2Var = (k2) n0.c(k2.class);
        long j17 = wVar.f233144d;
        f0 f0Var = (f0) k2Var;
        f0Var.requireAccountInitialized();
        cz.e eVar2 = f0Var.f206928d;
        if (eVar2 != null && (tVar = eVar2.f206924c) != null) {
            try {
                Value value = tVar.f206977a.getValue(op.b.f321245e, op.b.f321243c.eq(j17));
                if (value != null) {
                    text = value.getText();
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("EcsWeShopItemStorage", e16, "getByLocalId error: " + e16.getMessage(), new Object[0]);
            }
        }
        if (text != null) {
            eVar.f233055j = text;
        }
        return eVar;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public js2.g o(int i16, is2.i nativeItem) {
        f fVar;
        o.g(nativeItem, "nativeItem");
        int i17 = (i16 - nativeItem.f272329a) - 1;
        if (i17 >= nativeItem.f272334f.size() || i17 < 0) {
            fVar = null;
        } else {
            w wVar = (w) nativeItem.f272334f.get(i17);
            fVar = new f(i16);
            fVar.f271081q = wVar;
            fVar.f283907e = nativeItem.f272335g;
            fVar.l(wVar.f233142b, wVar.f233143c);
        }
        if (fVar != null) {
            fVar.f283912j = i17 + 1;
        }
        return fVar;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public fs2.c q(q3 q3Var, HashSet hashSet) {
        fs2.t tVar = new fs2.t();
        tVar.f233111c = this.f129688h;
        tVar.f233120l = hs2.d.f264701d;
        tVar.f233121m = this;
        tVar.f233122n = q3Var;
        tVar.f233118j = hashSet;
        fs2.c cVarOb = ((d0) ((z) n0.c(z.class))).ob(15, tVar);
        this.f271086o = kc.c();
        return cVarOb;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public void s(u ftsResult, HashSet hashSet) {
        o.g(ftsResult, "ftsResult");
        if (k(ftsResult.f233130e)) {
            is2.i iVar = new is2.i();
            iVar.f272333e = -28;
            iVar.f272335g = ftsResult.f233129d;
            iVar.f272334f = ftsResult.f233130e;
            this.f129690m.add(iVar);
        }
    }
}
