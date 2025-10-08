package jz0;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.d1;
import wq4.c0;
import wq4.d0;

/* loaded from: classes4.dex */
public class k extends d1 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f284810d;

    /* renamed from: e */
    public d0 f284811e;

    /* renamed from: f */
    public u0 f284812f;

    public k(String str, int i16, String str2, String str3, int i17) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new c0();
        lVar.f66575b = new d0();
        lVar.f66577d = 1695;
        lVar.f66576c = "/cgi-bin/mmpay-bin/newaaquerydetail";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f284810d = oVarA;
        c0 c0Var = (c0) oVarA.f66620a.f66594a;
        c0Var.f396013d = str;
        c0Var.f396014e = i16;
        c0Var.f396015f = str2;
        if (i16 == 5) {
            m2.j("MicroMsg.NetSceneAAQueryDetail", "set sign and ver", null);
            c0Var.f396016g = str3;
            c0Var.f396017h = i17;
        }
        m2.j("MicroMsg.NetSceneAAQueryDetail", "NetSceneAAQueryDetail, billNo: %s, scene: %s, groupId: %s", str, Integer.valueOf(i16), str2);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        m2.j("MicroMsg.NetSceneAAQueryDetail", "doScene", null);
        this.f284812f = u0Var;
        return dispatch(sVar, this.f284810d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1695;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        m2.j("MicroMsg.NetSceneAAQueryDetail", "onGYNetEnd, errType: %s, errCode: %s", Integer.valueOf(i17), Integer.valueOf(i18));
        d0 d0Var = (d0) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f284811e = d0Var;
        m2.j("MicroMsg.NetSceneAAQueryDetail", "retcode: %s, retmsg: %s", Integer.valueOf(d0Var.f396914d), this.f284811e.f396915e);
        u0 u0Var = this.f284812f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
