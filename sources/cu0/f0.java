package cu0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.v50;
import wq4.w50;

/* loaded from: classes4.dex */
public class f0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f206029d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f206030e;

    /* renamed from: f, reason: collision with root package name */
    public String f206031f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f206032g;

    public f0(String str, String str2, String str3, Object obj) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new v50();
        lVar.f66575b = new w50();
        lVar.f66576c = "/cgi-bin/mmocbiz-bin/convertbizchat";
        lVar.f66577d = z41.u.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f206030e = oVarA;
        v50 v50Var = (v50) oVarA.f66620a.f66594a;
        v50Var.f412247d = str;
        v50Var.f412249f = str2;
        v50Var.f412248e = str3;
        this.f206032g = obj;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f206029d = u0Var;
        m2.j("MicroMsg.NetSceneConvertBizChat", "do scene", null);
        return dispatch(sVar, this.f206030e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return z41.u.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        u0 u0Var = this.f206029d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
