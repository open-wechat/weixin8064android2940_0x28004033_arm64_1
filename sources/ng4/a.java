package ng4;

import com.tencent.mm.minigame.r;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.d1;
import wq4.hv4;
import wq4.iv4;

/* loaded from: classes2.dex */
public class a extends d1 {

    /* renamed from: d */
    public u0 f311192d;

    /* renamed from: e */
    public final o f311193e;

    public a(int i16, int i17) {
        l lVar = new l();
        lVar.f66574a = new hv4();
        lVar.f66575b = new iv4();
        lVar.f66576c = "/cgi-bin/mmpay-bin/payubatchuserroll";
        lVar.f66577d = r.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f311193e = oVarA;
        hv4 hv4Var = (hv4) oVarA.f66620a.f66594a;
        hv4Var.f401096d = i16;
        hv4Var.f401097e = i17;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f311192d = u0Var;
        return dispatch(sVar, this.f311193e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return r.CTRL_INDEX;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        m2.s("MicroMsg.NetScenePayUPayQueryUserRoll", "errType = " + i17 + " errCode " + i18 + " errMsg " + str, null);
        this.f311192d.onSceneEnd(i17, i18, str, this);
        if (i17 == 0 && i18 == 0) {
            int i19 = ((iv4) ((o) v0Var).f66621b.f66604a).f401906d;
        }
    }
}
