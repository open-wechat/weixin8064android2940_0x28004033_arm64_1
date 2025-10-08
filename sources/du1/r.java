package du1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import wq4.nh5;
import wq4.s53;
import wq4.t53;
import yy0.j1;

/* loaded from: classes4.dex */
public class r extends n1 implements l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f216134d;

    /* renamed from: e */
    public u0 f216135e;

    /* renamed from: f */
    public byte[] f216136f;

    /* renamed from: g */
    public final String f216137g;

    public r(String str, byte[] bArr) {
        this.f216136f = null;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new s53();
        lVar.f66575b = new t53();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmgetemotiondonorlist";
        lVar.f66577d = 299;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f216134d = lVar.a();
        this.f216136f = bArr;
        this.f216137g = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f216135e = u0Var;
        com.tencent.mm.modelbase.o oVar = this.f216134d;
        s53 s53Var = (s53) oVar.f66620a.f66594a;
        byte[] bArr = this.f216136f;
        if (bArr != null) {
            s53Var.f409615e = j1.a(bArr);
        } else {
            s53Var.f409615e = new nh5();
        }
        s53Var.f409614d = this.f216137g;
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 299;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        nh5 nh5Var = ((t53) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a).f410510f;
        if (nh5Var != null) {
            this.f216136f = j1.d(nh5Var);
        }
        this.f216135e.onSceneEnd(i17, i18, str, this);
    }
}
