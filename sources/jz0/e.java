package jz0;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.d1;

/* loaded from: classes4.dex */
public class e extends d1 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f284785d;

    /* renamed from: e */
    public wq4.g f284786e;

    /* renamed from: f */
    public u0 f284787f;

    /* renamed from: g */
    public final int f284788g;

    public e(String str, int i16, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new wq4.f();
        lVar.f66575b = new wq4.g();
        lVar.f66577d = 1530;
        lVar.f66576c = "/cgi-bin/mmpay-bin/newaaclose";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f284785d = oVarA;
        wq4.f fVar = (wq4.f) oVarA.f66620a.f66594a;
        fVar.f398673f = str2;
        fVar.f398671d = str;
        fVar.f398672e = i16;
        this.f284788g = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        m2.j("MicroMsg.NetSceneAAClose", "doScene", null);
        this.f284787f = u0Var;
        return dispatch(sVar, this.f284785d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1530;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        m2.j("MicroMsg.NetSceneAAClose", "onGYNetEnd, errType: %s, errCode: %s", Integer.valueOf(i17), Integer.valueOf(i18));
        wq4.g gVar = (wq4.g) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f284786e = gVar;
        m2.j("MicroMsg.NetSceneAAClose", "retcode: %s, retmsg: %s", Integer.valueOf(gVar.f399536d), this.f284786e.f399537e);
        u0 u0Var = this.f284787f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
