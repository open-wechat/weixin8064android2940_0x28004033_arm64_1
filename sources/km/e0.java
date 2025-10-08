package km;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.e2;
import nt0.s1;
import nt0.w1;
import rg0.j1;
import wq4.jg6;
import wq4.kg6;

/* loaded from: classes.dex */
public class e0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f291360d;

    /* renamed from: f */
    public final String f291362f;

    /* renamed from: e */
    public u0 f291361e = null;

    /* renamed from: g */
    public String f291363g = null;

    /* renamed from: h */
    public int f291364h = 0;

    public e0(String str) {
        this.f291362f = null;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new jg6();
        lVar.f66575b = new kg6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/upgradechatroom";
        lVar.f66577d = com.tencent.mm.plugin.appbrand.jsapi.video.jsapi.g.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f291360d = oVarA;
        this.f291362f = str;
        ((jg6) oVarA.f66620a.f66594a).f402363d = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f291361e = u0Var;
        return dispatch(sVar, this.f291360d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return com.tencent.mm.plugin.appbrand.jsapi.video.jsapi.g.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        kg6 kg6Var = (kg6) this.f291360d.f66621b.f66604a;
        String str2 = kg6Var.f403106d;
        this.f291363g = str2;
        if (!x8.K0(str2)) {
            e2 e2VarG0 = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().G0(this.f291362f);
            if (e2VarG0 == null) {
                e2VarG0 = new e2();
            }
            e2VarG0.d1(w1.s(), this.f291363g);
            s1.L(e2VarG0);
        }
        this.f291364h = kg6Var.f403112m;
        this.f291361e.onSceneEnd(i17, i18, str, this);
    }
}
