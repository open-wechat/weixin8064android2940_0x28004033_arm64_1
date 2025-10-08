package wg4;

import com.tencent.mm.autogen.events.GetWcPaySignEvent;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import i14.g0;
import rg0.j1;
import wq4.ua6;
import wq4.va6;

/* loaded from: classes8.dex */
public class k extends f14.g implements pd5.e {

    /* renamed from: d */
    public u0 f391926d;

    /* renamed from: e */
    public pd5.b f391927e = null;

    /* renamed from: f */
    public o f391928f;

    /* renamed from: g */
    public final String f391929g;

    public k(String str) {
        this.f391929g = null;
        this.f391929g = str;
    }

    @Override // pd5.a
    public void D(pd5.b bVar) {
        this.f391927e = bVar;
    }

    @Override // f14.g
    public void K() {
        m2.j("MicroMsg.NetSceneUploadWalletLockSoterAuthKey", "hy: authkey required", null);
        u0 u0Var = this.f391926d;
        if (u0Var != null) {
            u0Var.onSceneEnd(4, -1, "", this);
        }
        if (this.f391927e != null) {
            m2.e("MicroMsg.NetSceneUploadWalletLockSoterAuthKey", "pay auth key expired when upload pay auth key", null);
            this.f391927e.a(new pd5.d(false));
        }
    }

    @Override // f14.g
    public void L(int i16, int i17, String str) {
        m2.j("MicroMsg.NetSceneUploadWalletLockSoterAuthKey", "hy: onError: errType: %d, errcode: %d", Integer.valueOf(i16), Integer.valueOf(i17));
        u0 u0Var = this.f391926d;
        if (u0Var != null) {
            u0Var.onSceneEnd(4, -1, "", this);
        }
    }

    @Override // f14.g
    public void M(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        u0 u0Var = this.f391926d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
        g0.f266254c = str;
        pd5.b bVar = this.f391927e;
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
        this.f391926d = u0Var;
        return dispatch(sVar, this.f391928f, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1665;
    }

    @Override // pd5.a
    public void k(Object obj) {
        pd5.c cVar = (pd5.c) obj;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ua6();
        lVar.f66575b = new va6();
        lVar.f66576c = "/cgi-bin/mmpay-bin/touchlockupdateauthkey";
        lVar.f66577d = 1244;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 2;
        o oVarA = lVar.a();
        this.f391928f = oVarA;
        ua6 ua6Var = (ua6) oVarA.f66620a.f66594a;
        ua6Var.f411447d = cVar.f326684a;
        ua6Var.f411449f = cVar.f326685b;
        String str = this.f391929g;
        ua6Var.f411448e = str;
        GetWcPaySignEvent getWcPaySignEvent = new GetWcPaySignEvent();
        getWcPaySignEvent.f51767g.f214467a = str;
        getWcPaySignEvent.e();
        ua6Var.f411450g = getWcPaySignEvent.f51768h.f214574a;
    }

    @Override // pd5.a
    public void z() {
        j1.d().g(this);
    }
}
