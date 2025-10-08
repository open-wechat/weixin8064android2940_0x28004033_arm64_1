package bk1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.a44;
import wq4.b44;

/* loaded from: classes2.dex */
public class a0 extends n1 implements l0 {

    /* renamed from: d */
    public u0 f16588d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f16589e;

    public a0(String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new a44();
        lVar.f66575b = new b44();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/usrmsg/getallrecvtmpmsgoption";
        lVar.f66577d = 1031;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f16589e = oVarA;
        ((a44) oVarA.f66620a.f66594a).f394426d = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f16588d = u0Var;
        m2.j("MicroMsg.brandservice.NetSceneGetAllRecvTmpMsgOption", "do scene", null);
        return dispatch(sVar, this.f16589e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1031;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        u0 u0Var = this.f16588d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
