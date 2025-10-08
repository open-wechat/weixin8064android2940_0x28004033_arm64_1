package gz2;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import wq4.su3;
import wq4.tu3;

/* loaded from: classes4.dex */
public class j extends n1 implements l0 {

    /* renamed from: d */
    public u0 f257169d;

    /* renamed from: e */
    public final o f257170e;

    public j(String str, String str2) {
        l lVar = new l();
        su3 su3Var = new su3();
        tu3 tu3Var = new tu3();
        lVar.f66574a = su3Var;
        lVar.f66575b = tu3Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/kidswatchloginconfirmget";
        lVar.f66577d = 5218;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f257170e = lVar.a();
        su3Var.f410180d = str;
        su3Var.f410181e = str2;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f257169d = u0Var;
        return dispatch(sVar, this.f257170e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 5218;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f257169d.onSceneEnd(i17, i18, str, this);
    }
}
