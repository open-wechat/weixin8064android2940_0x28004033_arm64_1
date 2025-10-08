package h90;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.cc3;

/* loaded from: classes8.dex */
public final class b1 implements com.tencent.mm.modelbase.j1 {
    @Override // com.tencent.mm.modelbase.j1
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (i16 == 0 && i17 == 0) {
            com.tencent.mm.modelsimple.o0 o0Var = n1Var instanceof com.tencent.mm.modelsimple.o0 ? (com.tencent.mm.modelsimple.o0) n1Var : null;
            com.tencent.mm.network.v0 reqResp = o0Var != null ? o0Var.getReqResp() : null;
            com.tencent.mm.modelbase.o oVar = reqResp instanceof com.tencent.mm.modelbase.o ? (com.tencent.mm.modelbase.o) reqResp : null;
            com.tencent.mm.protobuf.f fVar = oVar != null ? oVar.f66621b.f66604a : null;
            cc3 cc3Var = fVar instanceof cc3 ? (cc3) fVar : null;
            StringBuilder sb6 = new StringBuilder("afterNetSceneGetProfile resp:");
            sb6.append(cc3Var != null);
            m2.j("MicorMsg.SettingFindMoreReddotService", sb6.toString(), null);
            if (cc3Var != null) {
                ((e1) ((i90.w0) bv4.n0.c(i90.w0.class))).ma(false);
            }
        }
    }
}
