package cu0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.a23;
import wq4.b23;

/* loaded from: classes4.dex */
public class h0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public u0 f206039d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f206040e;

    /* renamed from: f */
    public final boolean f206041f;

    public h0(String str, String str2, boolean z16) {
        this.f206041f = false;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new a23();
        lVar.f66575b = new b23();
        lVar.f66576c = "/cgi-bin/mmocbiz-bin/getbizchatinfo";
        lVar.f66577d = 1352;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f206040e = oVarA;
        a23 a23Var = (a23) oVarA.f66620a.f66594a;
        a23Var.f394377e = str;
        a23Var.f394376d = str2;
        this.f206041f = z16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f206039d = u0Var;
        m2.j("MicroMsg.brandservice.NetSceneGetBizChatInfo", "do scene", null);
        return dispatch(sVar, this.f206040e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1352;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        u0 u0Var = this.f206039d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
