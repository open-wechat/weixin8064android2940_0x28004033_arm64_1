package cu0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.af6;
import wq4.bf6;
import wq4.ji;

/* loaded from: classes4.dex */
public class p0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public u0 f206080d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f206081e;

    /* renamed from: f */
    public final Object f206082f;

    public p0(String str, ji jiVar, Object obj) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new af6();
        lVar.f66575b = new bf6();
        lVar.f66576c = "/cgi-bin/mmocbiz-bin/updatebizchat";
        lVar.f66577d = x31.e.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f206081e = oVarA;
        af6 af6Var = (af6) oVarA.f66620a.f66594a;
        af6Var.f394748d = str;
        af6Var.f394749e = jiVar;
        this.f206082f = obj;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f206080d = u0Var;
        m2.j("MicroMsg.brandservice.NetSceneUpdateBizChat", "do scene", null);
        return dispatch(sVar, this.f206081e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return x31.e.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        u0 u0Var = this.f206080d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
