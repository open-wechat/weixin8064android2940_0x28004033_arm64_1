package o01;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.x90;
import wq4.y90;

/* loaded from: classes5.dex */
public class l extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f315825d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f315826e;

    public l(int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new x90();
        lVar.f66575b = new y90();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxaapp/autofill/deleteinfo";
        lVar.f66577d = aj.d.CTRL_INDEX;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f315826e = oVarA;
        x90 x90Var = (x90) oVarA.f66620a.f66594a;
        x90Var.f414118e = "invoice_info";
        x90Var.f414119f = i16;
        x90Var.f414120g = 2;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f315825d = u0Var;
        return dispatch(sVar, this.f315826e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return aj.d.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (i17 == 0 && i18 == 0) {
            m2.j("MicroMsg.NetSceneDeleteUserAutoFillInfo", "", null);
        }
        this.f315825d.onSceneEnd(i17, i18, str, this);
    }
}
