package f14;

import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;
import wq4.rh6;
import wq4.sh6;

/* loaded from: classes8.dex */
public class h extends g implements pd5.e {

    /* renamed from: d */
    public u0 f225674d;

    /* renamed from: e */
    public pd5.b f225675e = null;

    /* renamed from: f */
    public o f225676f;

    @Override // pd5.a
    public void D(pd5.b bVar) {
        this.f225675e = bVar;
    }

    @Override // f14.g
    public void K() {
        m2.j("MicroMsg.NetSceneSoterMPUpdateAuthKey", "hy:NetSceneSoterMPUpdateAuthKey authkey required", null);
        u0 u0Var = this.f225674d;
        if (u0Var != null) {
            u0Var.onSceneEnd(4, -1, "", this);
        }
        pd5.b bVar = this.f225675e;
        if (bVar != null) {
            bVar.a(new pd5.d(false));
        }
    }

    @Override // f14.g
    public void L(int i16, int i17, String str) {
        m2.j("MicroMsg.NetSceneSoterMPUpdateAuthKey", "hy: NetSceneSoterMPUpdateAuthKey onError: errType: %d, errcode: %d", Integer.valueOf(i16), Integer.valueOf(i17));
        u0 u0Var = this.f225674d;
        if (u0Var != null) {
            u0Var.onSceneEnd(4, -1, "", this);
        }
    }

    @Override // f14.g
    public void M(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        u0 u0Var = this.f225674d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
        pd5.b bVar = this.f225675e;
        if (bVar != null) {
            if (i17 == 0 && i18 == 0) {
                bVar.a(new pd5.d(true));
            } else {
                bVar.a(new pd5.d(false));
            }
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f225674d = u0Var;
        return dispatch(sVar, this.f225676f, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1185;
    }

    @Override // pd5.a
    public void k(Object obj) {
        pd5.c cVar = (pd5.c) obj;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new rh6();
        lVar.f66575b = new sh6();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/usrmsg/uploadsoterauthkey";
        lVar.f66577d = 1185;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f225676f = oVarA;
        rh6 rh6Var = (rh6) oVarA.f66620a.f66594a;
        rh6Var.f409060d = cVar.f326684a;
        rh6Var.f409061e = cVar.f326685b;
    }

    @Override // pd5.a
    public void z() {
        j1.d().g(this);
    }
}
