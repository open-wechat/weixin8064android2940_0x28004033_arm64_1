package bu0;

import java.io.IOException;
import wq4.gl;
import wq4.hl;

/* loaded from: classes2.dex */
public class m2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f17899d;

    /* renamed from: e */
    public final l2 f17900e;

    /* renamed from: f */
    public final com.tencent.mm.modelbase.o f17901f;

    public m2(String str, int i16, com.tencent.mm.protobuf.f fVar, l2 l2Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneBiztransfer", "NetSceneBiztransfer username (%s) cmdid (%s)", str, Integer.valueOf(i16));
        this.f17900e = l2Var;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 1915;
        lVar.f66576c = "/cgi-bin/mmocbiz-bin-new/biztransfer";
        lVar.f66574a = new gl();
        lVar.f66575b = new hl();
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f17901f = oVarA;
        gl glVar = (gl) oVarA.f66620a.f66594a;
        glVar.f400013d = str;
        glVar.f400014e = i16;
        if (fVar != null) {
            try {
                glVar.f400015f = com.tencent.mm.protobuf.g.b(fVar.toByteArray());
            } catch (IOException e16) {
                throw new RuntimeException("bad cgi request", e16);
            }
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f17899d = u0Var;
        return dispatch(sVar, this.f17901f, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1915;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneBiztransfer", "NetSceneBiztransfer onGYNetEnd netId %d, errType %d, errCode %d, errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        l2 l2Var = this.f17900e;
        if (l2Var != null) {
            l2Var.onSceneEnd(i17, i18, str, this);
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f17899d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
