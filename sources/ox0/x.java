package ox0;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.go4;
import wq4.oa3;
import wq4.pa3;

/* loaded from: classes7.dex */
public class x extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f322983d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f322984e;

    /* renamed from: f */
    public final String f322985f;

    /* renamed from: g */
    public go4 f322986g;

    public x(String str, String str2, String str3) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new oa3();
        lVar.f66575b = new pa3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getopenimcontact";
        lVar.f66577d = 881;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f322984e = oVarA;
        this.f322985f = str;
        str2 = str2 == null ? "" : str2;
        m2.j("MicroMsg.Openim.NetSceneGetOpenIMContact", "get openim username: %s, roomname: %s, ticket:%s", str, str2, str3);
        oa3 oa3Var = (oa3) oVarA.f66620a.f66594a;
        oa3Var.f406393d = str;
        oa3Var.f406394e = str2;
        oa3Var.f406395f = str3;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f322983d = u0Var;
        return dispatch(sVar, this.f322984e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 881;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.Openim.NetSceneGetOpenIMContact", "onGYNetEnd : errType : %d, errCode : %d, errMsg : %s, tp_username = %s", Integer.valueOf(i17), Integer.valueOf(i18), str, this.f322985f);
        if (i17 != 0 || i18 != 0) {
            this.f322983d.onSceneEnd(i17, i18, str, this);
            return;
        }
        pa3 pa3Var = (pa3) this.f322984e.f66621b.f66604a;
        this.f322986g = pa3Var.f407226e;
        j0.b(pa3Var);
        this.f322983d.onSceneEnd(i17, i18, str, this);
    }
}
