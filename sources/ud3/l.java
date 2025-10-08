package ud3;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.wallet_core.model.d1;
import rf4.g0;
import wq4.mh0;
import wq4.nh0;

/* loaded from: classes4.dex */
public class l extends d1 {

    /* renamed from: d */
    public u0 f372433d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f372434e;

    public l(String str, String str2, int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new mh0();
        lVar.f66575b = new nh0();
        lVar.f66576c = "/cgi-bin/micromsg-bin/evaluateorder";
        lVar.f66577d = 583;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 1;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f372434e = oVarA;
        mh0 mh0Var = (mh0) oVarA.f66620a.f66594a;
        mh0Var.f404906d = str;
        mh0Var.f404907e = str2;
        mh0Var.f404908f = i16;
        mh0Var.f404909g = g0.b();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f372433d = u0Var;
        return dispatch(sVar, this.f372434e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 583;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        if (i17 == 0 && i18 == 0) {
        }
        this.f372433d.onSceneEnd(i17, i18, str, this);
    }
}
