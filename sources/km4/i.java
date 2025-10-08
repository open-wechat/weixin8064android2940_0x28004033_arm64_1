package km4;

import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.model.d1;
import rf4.g0;
import wq4.sc5;
import wq4.tc5;

/* loaded from: classes4.dex */
public class i extends d1 {

    /* renamed from: d */
    public u0 f291536d;

    /* renamed from: e */
    public final o f291537e;

    public i(String str, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new sc5();
        lVar.f66575b = new tc5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/removevirtualbankcard";
        lVar.f66577d = 600;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 1;
        o oVarA = lVar.a();
        this.f291537e = oVarA;
        sc5 sc5Var = (sc5) oVarA.f66620a.f66594a;
        sc5Var.f409797e = str;
        sc5Var.f409796d = x8.O(str2, 0);
        sc5Var.f409798f = g0.b();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f291536d = u0Var;
        return dispatch(sVar, this.f291537e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 600;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        if (i17 == 0 && i18 == 0) {
        }
        this.f291536d.onSceneEnd(i17, i18, str, this);
    }
}
