package ng4;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.model.d1;
import wq4.dv4;
import wq4.nv4;
import wq4.ov4;

/* loaded from: classes2.dex */
public class c extends d1 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f311196d;

    /* renamed from: e, reason: collision with root package name */
    public final o f311197e;

    /* renamed from: f, reason: collision with root package name */
    public dv4 f311198f = null;

    public c(String str) {
        l lVar = new l();
        lVar.f66574a = new nv4();
        lVar.f66575b = new ov4();
        lVar.f66576c = "/cgi-bin/mmpay-bin/payuqueryuserroll";
        lVar.f66577d = com.tencent.mm.minigame.download.mmdownloader.b.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f311197e = oVarA;
        nv4 nv4Var = (nv4) oVarA.f66620a.f66594a;
        if (x8.K0(str)) {
            return;
        }
        nv4Var.f406063d = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f311196d = u0Var;
        return dispatch(sVar, this.f311197e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return com.tencent.mm.minigame.download.mmdownloader.b.CTRL_INDEX;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        m2.s("MicroMsg.NetScenePayUQueryUserRoll", "errType = " + i17 + " errCode " + i18 + " errMsg " + str, null);
        this.f311196d.onSceneEnd(i17, i18, str, this);
        if (i17 == 0 && i18 == 0) {
            dv4 dv4Var = ((ov4) ((o) v0Var).f66621b.f66604a).f406840d;
            this.f311198f = dv4Var;
            if (dv4Var != null) {
                String str2 = dv4Var.f397679d;
            } else {
                m2.e("MicroMsg.NetScenePayUQueryUserRoll", "hy: user roll is null!!!", null);
            }
        }
    }
}
