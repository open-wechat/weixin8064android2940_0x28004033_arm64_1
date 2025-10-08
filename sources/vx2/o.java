package vx2;

import bv4.n0;
import com.tencent.mm.modelbase.j1;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelsimple.o0;
import com.tencent.mm.network.v0;
import wq4.cc3;

/* loaded from: classes7.dex */
public final class o implements j1 {
    @Override // com.tencent.mm.modelbase.j1
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (i16 == 0 && i17 == 0) {
            o0 o0Var = n1Var instanceof o0 ? (o0) n1Var : null;
            v0 reqResp = o0Var != null ? o0Var.getReqResp() : null;
            com.tencent.mm.modelbase.o oVar = reqResp instanceof com.tencent.mm.modelbase.o ? (com.tencent.mm.modelbase.o) reqResp : null;
            Object obj = oVar != null ? oVar.f66621b.f66604a : null;
            if ((obj instanceof cc3 ? (cc3) obj : null) != null) {
                xx2.j jVarFa = ((q) n0.c(q.class)).fa();
                String strA = tf1.a.a();
                kotlin.jvm.internal.o.f(strA, "username(...)");
                jVarFa.o2(strA);
            }
        }
    }
}
