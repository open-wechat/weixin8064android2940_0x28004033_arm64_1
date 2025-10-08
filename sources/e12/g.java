package e12;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.a7;
import wq4.z6;

/* loaded from: classes4.dex */
public class g extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final o f217698d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f217699e;

    public g(String str) {
        l lVar = new l();
        lVar.f66574a = new z6();
        lVar.f66575b = new a7();
        lVar.f66576c = "/cgi-bin/micromsg-bin/androidfcmreg";
        lVar.f66577d = 216;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f217698d = oVarA;
        z6 z6Var = (z6) oVarA.f66620a.f66594a;
        z6Var.f415756d = str;
        z6Var.f415757e = 1;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f217699e = u0Var;
        return dispatch(sVar, this.f217698d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 216;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.FCM.NetSceneFcmReg", "onGYNetEnd, errType = " + i17 + " errCode = " + i18, null);
        this.f217699e.onSceneEnd(i17, i18, str, this);
    }
}
