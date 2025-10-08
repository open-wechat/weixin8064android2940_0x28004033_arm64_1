package fg4;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.d1;
import wq4.uu4;
import wq4.vu4;

/* loaded from: classes2.dex */
public class b extends d1 {

    /* renamed from: d */
    public final o f229214d;

    /* renamed from: e */
    public u0 f229215e;

    /* renamed from: f */
    public vu4 f229216f;

    public b(int i16) {
        l lVar = new l();
        lVar.f66574a = new uu4();
        lVar.f66575b = new vu4();
        lVar.f66577d = 2540;
        lVar.f66576c = "/cgi-bin/mmpay-bin/payibgquickgetoverseawallet";
        o oVarA = lVar.a();
        this.f229214d = oVarA;
        ((uu4) oVarA.f66620a.f66594a).f411965d = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f229215e = u0Var;
        return dispatch(sVar, this.f229214d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2540;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        m2.j("MicroMsg.NetScenePayIBGQuickGetOverseaWallet", "errType = %s errCode = %s errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            this.f229216f = (vu4) ((o) v0Var).f66621b.f66604a;
        }
        u0 u0Var = this.f229215e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
