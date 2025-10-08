package bk1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.c44;
import wq4.d44;

/* loaded from: classes2.dex */
public class f0 extends n1 implements l0 {

    /* renamed from: d */
    public u0 f16617d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f16618e;

    public f0(String str, LinkedList linkedList) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new c44();
        lVar.f66575b = new d44();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/usrmsg/setrecvtmpmsgoption";
        lVar.f66577d = i51.c.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f16618e = oVarA;
        c44 c44Var = (c44) oVarA.f66620a.f66594a;
        c44Var.f396150d = str;
        c44Var.f396151e = linkedList;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f16617d = u0Var;
        m2.j("MicroMsg.brandservice.NetSceneSetRecvTmpMsgOption", "do scene", null);
        return dispatch(sVar, this.f16618e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return i51.c.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        u0 u0Var = this.f16617d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
