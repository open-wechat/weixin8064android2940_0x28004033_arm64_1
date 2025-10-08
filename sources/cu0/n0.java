package cu0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.b65;
import wq4.c65;

/* loaded from: classes2.dex */
public class n0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f206070d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f206071e;

    public n0(String str, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new b65();
        lVar.f66575b = new c65();
        lVar.f66576c = "/cgi-bin/mmocbiz-bin/quitbizchat";
        lVar.f66577d = 1358;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f206071e = oVarA;
        b65 b65Var = (b65) oVarA.f66620a.f66594a;
        b65Var.f395342d = str;
        b65Var.f395343e = str2;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f206070d = u0Var;
        m2.j("MicroMsg.brandservice.NetSceneQuitBizChat", "do scene", null);
        return dispatch(sVar, this.f206071e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1358;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        u0 u0Var = this.f206070d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
