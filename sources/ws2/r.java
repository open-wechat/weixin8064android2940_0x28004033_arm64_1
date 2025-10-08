package ws2;

import android.view.View;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.KFContactSessionSearchLogStruct;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import rs2.u1;

/* loaded from: classes9.dex */
public final class r extends com.tencent.mm.plugin.fts.ui.a {
    @Override // is2.b, is2.k
    public boolean f(View view, js2.g gVar, boolean z16) {
        if (gVar == null || gVar.f283914l != 131089 || !gVar.f283917o) {
            return false;
        }
        int i16 = gVar.f283915m;
        if (i16 == 1 || i16 == 2 || i16 == 3) {
            KFContactSessionSearchLogStruct kFContactSessionSearchLogStruct = new KFContactSessionSearchLogStruct();
            kFContactSessionSearchLogStruct.q(ts2.j.f366824c);
            kFContactSessionSearchLogStruct.f55709d = 6L;
            kFContactSessionSearchLogStruct.f55710e = ts2.j.f366823b;
            kFContactSessionSearchLogStruct.p(ts2.j.f366825d);
            kFContactSessionSearchLogStruct.f55712g = ts2.j.f366826e;
            kFContactSessionSearchLogStruct.f55713h = 1L;
            kFContactSessionSearchLogStruct.k();
            m2.j("MicroMsg.FTSKefuBoxReporter", "report 29105 " + kFContactSessionSearchLogStruct.m(), null);
        } else {
            KFContactSessionSearchLogStruct kFContactSessionSearchLogStruct2 = new KFContactSessionSearchLogStruct();
            kFContactSessionSearchLogStruct2.q(ts2.j.f366824c);
            kFContactSessionSearchLogStruct2.f55709d = 6L;
            kFContactSessionSearchLogStruct2.f55710e = ts2.j.f366823b;
            kFContactSessionSearchLogStruct2.p(ts2.j.f366825d);
            kFContactSessionSearchLogStruct2.f55712g = ts2.j.f366826e;
            kFContactSessionSearchLogStruct2.f55713h = 2L;
            kFContactSessionSearchLogStruct2.k();
            m2.j("MicroMsg.FTSKefuBoxReporter", "report 29105 " + kFContactSessionSearchLogStruct2.m(), null);
        }
        return true;
    }

    @Override // is2.k
    public int getType() {
        return 12289;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public js2.g o(int i16, is2.i nativeItem) {
        js2.g gVarP;
        kotlin.jvm.internal.o.g(nativeItem, "nativeItem");
        int i17 = (i16 - nativeItem.f272329a) - 1;
        if (i17 >= nativeItem.f272334f.size() || i17 < 0) {
            gVarP = null;
        } else {
            fs2.w wVar = (fs2.w) nativeItem.f272334f.get(i17);
            kotlin.jvm.internal.o.d(wVar);
            gVarP = p(131089, i16, wVar, nativeItem);
            gVarP.l(wVar.f233142b, wVar.f233143c);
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
    public js2.g p(int i16, int i17, fs2.w matchInfo, is2.i nativeItem) {
        kotlin.jvm.internal.o.g(matchInfo, "matchInfo");
        kotlin.jvm.internal.o.g(nativeItem, "nativeItem");
        u1 u1Var = new u1(19, i17);
        u1Var.f349033q = matchInfo;
        u1Var.f283907e = nativeItem.f272335g;
        u1Var.l(matchInfo.f233142b, matchInfo.f233143c);
        return u1Var;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public fs2.c q(q3 handler, HashSet blockSet) {
        kotlin.jvm.internal.o.g(handler, "handler");
        kotlin.jvm.internal.o.g(blockSet, "blockSet");
        fs2.t tVar = new fs2.t();
        tVar.f233110b = 769;
        tVar.f233117i = 3;
        tVar.f233111c = this.f129688h;
        tVar.f233118j = blockSet;
        tVar.f233120l = hs2.b.f264699d;
        tVar.f233121m = this;
        tVar.f233122n = handler;
        fs2.c cVarOb = ((d0) ((es2.z) n0.c(es2.z.class))).ob(14, tVar);
        kotlin.jvm.internal.o.f(cVarOb, "search(...)");
        return cVarOb;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public void s(fs2.u ftsResult, HashSet blockSet) {
        kotlin.jvm.internal.o.g(ftsResult, "ftsResult");
        kotlin.jvm.internal.o.g(blockSet, "blockSet");
        if (k(ftsResult.f233130e)) {
            is2.i iVar = new is2.i();
            List list = ftsResult.f233130e;
            iVar.f272334f = list;
            iVar.f272333e = -25;
            iVar.f272335g = ftsResult.f233129d;
            if (list.size() > 3) {
                iVar.f272332d = true;
                iVar.f272334f = new ArrayList(iVar.f272334f.subList(0, 3));
            }
            this.f129690m.add(iVar);
        }
    }
}
