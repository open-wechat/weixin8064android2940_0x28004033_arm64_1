package cu0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.ni;
import wq4.ye6;
import wq4.ze6;

/* loaded from: classes4.dex */
public class q0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public u0 f206084d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f206085e;

    /* renamed from: f */
    public final Object f206086f;

    public q0(String str, String str2, ni niVar, ni niVar2, Object obj) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ye6();
        lVar.f66575b = new ze6();
        lVar.f66576c = "/cgi-bin/mmocbiz-bin/updatebizchatmemberlist";
        lVar.f66577d = 1357;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f206085e = oVarA;
        ye6 ye6Var = (ye6) oVarA.f66620a.f66594a;
        ye6Var.f415135d = str;
        ye6Var.f415136e = str2;
        ye6Var.f415137f = niVar;
        ye6Var.f415138g = niVar2;
        this.f206086f = obj;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f206084d = u0Var;
        m2.j("MicroMsg.brandservice.NetSceneUpdateBizChatMemberList", "do scene", null);
        return dispatch(sVar, this.f206085e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1357;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        u0 u0Var = this.f206084d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
