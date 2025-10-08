package tv1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import wq4.gf6;
import wq4.hf6;

/* loaded from: classes2.dex */
public class p extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f367207d = null;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f367208e;

    public p(String str, String str2) {
        this.f367208e = null;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new gf6();
        lVar.f66575b = new hf6();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/rank/updatecover";
        lVar.f66577d = 1040;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f367208e = oVarA;
        gf6 gf6Var = (gf6) oVarA.f66620a.f66594a;
        gf6Var.f399867d = str;
        gf6Var.f399868e = str2;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f367207d = u0Var;
        return dispatch(sVar, this.f367208e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1040;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f367207d.onSceneEnd(i17, i18, str, this);
    }
}
