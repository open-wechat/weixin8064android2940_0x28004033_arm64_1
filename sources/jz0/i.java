package jz0;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.d1;
import wq4.r;
import wq4.s;

/* loaded from: classes7.dex */
public class i extends d1 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f284804d;

    /* renamed from: e */
    public s f284805e;

    /* renamed from: f */
    public u0 f284806f;

    public i() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new r();
        lVar.f66575b = new s();
        lVar.f66577d = 1698;
        lVar.f66576c = "/cgi-bin/mmpay-bin/newaaoperation";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f284804d = oVarA;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f284806f = u0Var;
        return dispatch(sVar, this.f284804d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1698;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        m2.j("MicroMsg.NetSceneAAOperation", "onGYNetEnd, errType: %s, errCode: %s", Integer.valueOf(i17), Integer.valueOf(i18));
        s sVar = (s) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f284805e = sVar;
        if (i17 == 0 && i18 == 0) {
            Integer numValueOf = Integer.valueOf(sVar.f409465d);
            s sVar2 = this.f284805e;
            String str2 = sVar2.f409466e;
            Integer numValueOf2 = Integer.valueOf(sVar2.f409467f);
            Integer numValueOf3 = Integer.valueOf(this.f284805e.f409468g);
            Integer numValueOf4 = Integer.valueOf(this.f284805e.f409469h);
            Long lValueOf = Long.valueOf(this.f284805e.f409470i);
            Long lValueOf2 = Long.valueOf(this.f284805e.f409471m);
            s sVar3 = this.f284805e;
            m2.j("MicroMsg.NetSceneAAOperation", "retCode: %s, retMsg: %s, max_payer_num: %s, max_receiver_num: %s, max_total_num: %s, max_total_amount: %s, max_per_amount: %s, notice: %s, notice_url: %s", numValueOf, str2, numValueOf2, numValueOf3, numValueOf4, lValueOf, lValueOf2, sVar3.f409472n, sVar3.f409473o);
        }
        u0 u0Var = this.f284806f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
