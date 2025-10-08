package ox0;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.a90;
import wq4.b90;

/* loaded from: classes2.dex */
public final class s extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f322956d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f322957e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f322958f;

    public s(String str) {
        this.f322956d = "";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new a90();
        lVar.f66575b = new b90();
        lVar.f66576c = "/cgi-bin/micromsg-bin/delopenimkefucontact";
        lVar.f66577d = 5997;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f322958f = oVarA;
        this.f322956d = str != null ? str : "";
        a90 a90Var = (a90) oVarA.f66620a.f66594a;
        if (a90Var != null) {
            a90Var.f394546d = str;
        }
        m2.j("MicroMsg.NetSceneDelOpenIMKefuContact", "delOpenImKefuContact username: " + str, null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f322957e = u0Var;
        return dispatch(sVar, this.f322958f, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 5997;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneDelOpenIMKefuContact", "delOpenImKefuContact onGYNetEnd errType: " + i17 + ", errCode: " + i18 + ", errMsg: " + str + ", type: 5997, username: " + this.f322956d, null);
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.modelbase.u0 u0Var = this.f322957e;
            kotlin.jvm.internal.o.d(u0Var);
            u0Var.onSceneEnd(i17, i18, str, this);
        } else {
            com.tencent.mm.modelbase.u0 u0Var2 = this.f322957e;
            kotlin.jvm.internal.o.d(u0Var2);
            u0Var2.onSceneEnd(i17, i18, str, this);
        }
    }
}
