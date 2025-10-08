package x03;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.ub3;
import wq4.vb3;

/* loaded from: classes4.dex */
public class a0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f419185d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.plugin.location.ui.impl.d0 f419186e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.plugin.location.ui.impl.e0 f419187f;

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f419188g;

    public a0(com.tencent.mm.plugin.location.ui.impl.d0 d0Var) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ub3();
        lVar.f66575b = new vb3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getpoidetail";
        lVar.f66577d = 11363;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f419188g = oVarA;
        this.f419186e = d0Var;
        ub3 ub3Var = (ub3) oVarA.f66620a.f66594a;
        ub3Var.f411471d = d0Var.f136108e;
        ub3Var.f411472e = k2.d();
        ub3Var.f411473f = 2;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        m2.j("MicroMsg.NetSceneGetPoiList", "NetSceneGetPoiDetail done.", null);
        this.f419185d = u0Var;
        return dispatch(sVar, this.f419188g, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 11363;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        vb3 vb3Var = (vb3) this.f419188g.f66621b.f66604a;
        if (i17 == 0 && i18 == 0) {
            this.f419187f = new com.tencent.mm.plugin.location.ui.impl.e0(vb3Var);
        }
        this.f419185d.onSceneEnd(i17, i18, str, this);
    }
}
