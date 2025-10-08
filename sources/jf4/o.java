package jf4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.w83;
import wq4.x83;

/* loaded from: classes2.dex */
public class o extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public x83 f279733d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f279734e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f279735f;

    /* renamed from: g, reason: collision with root package name */
    public u0 f279736g;

    public o(String str, boolean z16) {
        this.f279734e = z16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new w83();
        lVar.f66575b = new x83();
        if (z16) {
            lVar.f66577d = 2803;
            lVar.f66576c = "/cgi-bin/mmpay-bin/mktgetf2flottery";
        } else {
            lVar.f66577d = 2508;
            lVar.f66576c = "/cgi-bin/mmpay-bin/mktgetlottery";
        }
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f279735f = oVarA;
        ((w83) oVarA.f66620a.f66594a).f413207d = str;
        m2.j("MicroMsg.NetSceneMktGetLottery", "NetSceneMktGetLottery, getLotteryParams: %s, isF2f: %s", str, Boolean.valueOf(z16));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f279736g = u0Var;
        return dispatch(sVar, this.f279735f, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return this.f279734e ? 2803 : 2508;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneMktGetLottery", "onGYNetEnd, netId: %s, errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f279733d = (x83) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        u0 u0Var = this.f279736g;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
