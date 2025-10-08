package jf4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.bc0;
import wq4.cc0;

/* loaded from: classes2.dex */
public class m extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public cc0 f279720d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f279721e;

    /* renamed from: f, reason: collision with root package name */
    public u0 f279722f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f279723g;

    public m(String str, int i16, boolean z16) {
        this.f279723g = z16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new bc0();
        lVar.f66575b = new cc0();
        if (z16) {
            lVar.f66577d = 1859;
            lVar.f66576c = "/cgi-bin/mmpay-bin/mktdrawf2flottery";
        } else {
            lVar.f66577d = 2547;
            lVar.f66576c = "/cgi-bin/mmpay-bin/mktdrawlottery";
        }
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 2;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f279721e = oVarA;
        bc0 bc0Var = (bc0) oVarA.f66620a.f66594a;
        bc0Var.f395448d = str;
        bc0Var.f395449e = i16;
        m2.j("MicroMsg.NetSceneMktDrawLottery", "NetSceneMktDrawLottery, drawLotteryParams: %s, drawLotteryType: %s, isF2f: %s", str, Integer.valueOf(i16), Boolean.valueOf(z16));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f279722f = u0Var;
        return dispatch(sVar, this.f279721e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return this.f279723g ? 1859 : 2547;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneMktDrawLottery", "onGYNetEnd netId: %s, errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f279720d = (cc0) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        u0 u0Var = this.f279722f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
