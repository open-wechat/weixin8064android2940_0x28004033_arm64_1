package jz1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import wq4.ok0;
import wq4.pk0;

/* loaded from: classes4.dex */
public class x extends n1 implements l0 {

    /* renamed from: d */
    public u0 f284885d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f284886e;

    /* renamed from: f */
    public final String f284887f;

    public x(String str, long j16, String str2, String str3, String str4) {
        this.f284887f = "";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ok0();
        lVar.f66575b = new pk0();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/usrmsg/facevideobindbioid";
        lVar.f66577d = 1197;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f284886e = oVarA;
        this.f284887f = str;
        ok0 ok0Var = (ok0) oVarA.f66620a.f66594a;
        ok0Var.f406610f = str2;
        ok0Var.f406608d = j16;
        ok0Var.f406611g = str4;
        ok0Var.f406609e = str3;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f284885d = u0Var;
        return dispatch(sVar, this.f284886e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1197;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        u0 u0Var = this.f284885d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
