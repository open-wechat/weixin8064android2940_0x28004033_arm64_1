package d43;

import bv4.n0;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.d1;
import java.io.IOException;
import wq4.n03;
import wq4.o03;

/* loaded from: classes4.dex */
public class k extends d1 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f208115d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f208116e;

    /* renamed from: f, reason: collision with root package name */
    public o03 f208117f;

    /* renamed from: g, reason: collision with root package name */
    public final int f208118g;

    public k(int i16, boolean z16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new n03();
        lVar.f66575b = new o03();
        lVar.f66577d = 4362;
        lVar.f66576c = "/cgi-bin/micromsg-bin/getallfunction";
        lVar.f66588o = 1;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f208115d = oVarA;
        n03 n03Var = (n03) oVarA.f66620a.f66594a;
        this.f208118g = i16;
        m2.j("MicroMsg.NetSceneGetPayFunctionListNew", "walletRegion: %s, hasCache: %s", Integer.valueOf(i16), Boolean.valueOf(z16));
        n03Var.f405298d = i16;
        n03Var.f405299e = !z16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f208116e = u0Var;
        return dispatch(sVar, this.f208115d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4362;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        m2.j("MicroMsg.NetSceneGetPayFunctionListNew", "errType = %s errCode = %s errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            o03 o03Var = (o03) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
            this.f208117f = o03Var;
            if (o03Var != null) {
                try {
                    ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) n0.c(qm4.f.class))).aa().j(sf4.d.f(this.f208118g), vc5.e.a(o03Var.toByteArray()));
                    ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) n0.c(qm4.f.class))).aa().g(true);
                } catch (IOException e16) {
                    m2.e("MicroMsg.MallLogic", "save config exp, " + e16.getLocalizedMessage(), null);
                }
            }
        }
        u0 u0Var = this.f208116e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
