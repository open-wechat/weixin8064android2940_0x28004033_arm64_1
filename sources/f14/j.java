package f14;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.appbrand.jsapi.y4;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;
import wq4.qf6;

/* loaded from: classes8.dex */
public class j extends n1 implements pd5.e, l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f225680d;

    /* renamed from: e, reason: collision with root package name */
    public v0 f225681e;

    /* renamed from: f, reason: collision with root package name */
    public pd5.b f225682f = null;

    @Override // pd5.a
    public void D(pd5.b bVar) {
        this.f225682f = bVar;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f225680d = u0Var;
        return dispatch(sVar, this.f225681e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return y4.CTRL_INDEX;
    }

    @Override // pd5.a
    public void k(Object obj) {
        pd5.c cVar = (pd5.c) obj;
        b bVar = new b();
        this.f225681e = bVar;
        qf6 qf6Var = ((c) bVar.getReqObj()).f225671a;
        qf6Var.f408245d = cVar.f326685b;
        qf6Var.f408246e = cVar.f326684a;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneUploadSoterASKRsa", "errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        u0 u0Var = this.f225680d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
        if (i17 == 0 && i18 == 0) {
            m2.j("MicroMsg.NetSceneUploadSoterASKRsa", "netscene upload soter ask rsa successfully", null);
            pd5.b bVar = this.f225682f;
            if (bVar != null) {
                bVar.a(new pd5.d(true));
                return;
            }
            return;
        }
        m2.e("MicroMsg.NetSceneUploadSoterASKRsa", "netscene upload soter ask rsa failed", null);
        pd5.b bVar2 = this.f225682f;
        if (bVar2 != null) {
            bVar2.a(new pd5.d(false));
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 3;
    }

    @Override // com.tencent.mm.modelbase.n1
    public p1 securityVerificationChecked(v0 v0Var) {
        return p1.EOk;
    }

    @Override // pd5.a
    public void z() {
        j1.d().g(this);
    }
}
