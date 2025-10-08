package ws2;

import android.view.View;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.KFContactSessionSearchLogStruct;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import j61.u0;
import java.util.HashSet;
import rs2.p0;

/* loaded from: classes9.dex */
public final class d extends com.tencent.mm.plugin.fts.ui.a {
    @Override // is2.b, is2.k
    public boolean f(View view, js2.g gVar, boolean z16) {
        if (gVar == null || gVar.f283914l != 65536 || !gVar.f283917o) {
            return false;
        }
        KFContactSessionSearchLogStruct kFContactSessionSearchLogStruct = new KFContactSessionSearchLogStruct();
        kFContactSessionSearchLogStruct.q(ts2.j.f366824c);
        kFContactSessionSearchLogStruct.f55709d = 6L;
        kFContactSessionSearchLogStruct.f55710e = ts2.j.f366823b;
        kFContactSessionSearchLogStruct.p(ts2.j.f366825d);
        kFContactSessionSearchLogStruct.f55712g = ts2.j.f366826e;
        kFContactSessionSearchLogStruct.f55713h = 3L;
        kFContactSessionSearchLogStruct.k();
        m2.j("MicroMsg.FTSKefuBoxReporter", "report 29105 " + kFContactSessionSearchLogStruct.m(), null);
        return true;
    }

    @Override // is2.k
    public int getType() {
        return 12290;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public js2.g o(int i16, is2.i nativeItem) {
        p0 p0Var;
        kotlin.jvm.internal.o.g(nativeItem, "nativeItem");
        int i17 = i16 - nativeItem.f272329a;
        if (nativeItem.f272330b) {
            i17--;
        }
        if (i17 >= nativeItem.f272334f.size() || i17 < 0) {
            p0Var = null;
        } else {
            fs2.w wVar = (fs2.w) nativeItem.f272334f.get(i17);
            p0Var = new p0(i16);
            p0Var.f349119q = wVar;
            p0Var.f283909g = -2;
            p0Var.l(wVar.f233142b, wVar.f233143c);
        }
        if (p0Var != null) {
            p0Var.f283912j = i17 + 1;
            p0Var.f283907e = nativeItem.f272335g;
            if (i17 == nativeItem.f272334f.size() - 1) {
                p0Var.f283906d = false;
            }
        }
        return p0Var;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public fs2.c q(q3 handler, HashSet blockSet) {
        kotlin.jvm.internal.o.g(handler, "handler");
        kotlin.jvm.internal.o.g(blockSet, "blockSet");
        fs2.t tVar = new fs2.t();
        tVar.f233110b = u0.CTRL_INDEX;
        tVar.f233117i = Integer.MAX_VALUE;
        tVar.f233111c = this.f129688h;
        tVar.f233118j = blockSet;
        tVar.f233120l = hs2.b.f264699d;
        tVar.f233121m = this;
        tVar.f233122n = handler;
        fs2.c cVarOb = ((d0) ((es2.z) n0.c(es2.z.class))).ob(3, tVar);
        kotlin.jvm.internal.o.f(cVarOb, "search(...)");
        return cVarOb;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public void s(fs2.u ftsResult, HashSet blockSet) {
        kotlin.jvm.internal.o.g(ftsResult, "ftsResult");
        kotlin.jvm.internal.o.g(blockSet, "blockSet");
        if (k(ftsResult.f233130e)) {
            is2.i iVar = new is2.i();
            iVar.f272334f = ftsResult.f233130e;
            iVar.f272333e = -2;
            iVar.f272335g = ftsResult.f233129d;
            this.f129690m.add(iVar);
        }
    }
}
