package ud3;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.model.d1;
import j61.n1;
import rf4.g0;
import wq4.du4;
import wq4.eu4;

/* loaded from: classes4.dex */
public class m extends d1 {

    /* renamed from: d */
    public u0 f372435d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f372436e;

    public m(String str, String str2, int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new du4();
        lVar.f66575b = new eu4();
        lVar.f66576c = "/cgi-bin/micromsg-bin/paydeluserroll";
        lVar.f66577d = n1.CTRL_INDEX;
        lVar.f66578e = 187;
        lVar.f66579f = 1000000187;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f372436e = oVarA;
        du4 du4Var = (du4) oVarA.f66620a.f66594a;
        du4Var.f397641d = i16;
        if (!x8.K0(str)) {
            du4Var.f397642e = str;
        }
        if (!x8.K0(str2)) {
            du4Var.f397644g = str2;
        }
        du4Var.f397645h = g0.b();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f372435d = u0Var;
        return dispatch(sVar, this.f372436e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return n1.CTRL_INDEX;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        this.f372435d.onSceneEnd(i17, i18, str, this);
    }
}
