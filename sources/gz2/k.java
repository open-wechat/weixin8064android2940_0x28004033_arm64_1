package gz2;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import wq4.pu3;
import wq4.uu3;
import wq4.vu3;

/* loaded from: classes4.dex */
public class k extends n1 implements l0 {

    /* renamed from: d */
    public u0 f257171d;

    /* renamed from: e */
    public final o f257172e;

    public k(String str, String str2, boolean z16, int i16, pu3 pu3Var) {
        l lVar = new l();
        uu3 uu3Var = new uu3();
        vu3 vu3Var = new vu3();
        lVar.f66574a = uu3Var;
        lVar.f66575b = vu3Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/extdeviceloginconfirmok";
        lVar.f66577d = 972;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        uu3Var.f411958d = str;
        uu3Var.f411959e = str2;
        uu3Var.f411961g = z16;
        uu3Var.f411962h = i16;
        uu3Var.f411963i = pu3Var;
        this.f257172e = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f257171d = u0Var;
        return dispatch(sVar, this.f257172e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 972;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f257171d.onSceneEnd(i17, i18, str, this);
    }
}
