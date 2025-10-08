package jq3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.pn4;
import wq4.qn4;

/* loaded from: classes2.dex */
public class h extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f282256d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f282257e;

    public h(int i16, String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new pn4();
        lVar.f66575b = new qn4();
        lVar.f66576c = "/cgi-bin/mmoctv/optvhist";
        lVar.f66577d = 1740;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f282257e = oVarA;
        pn4 pn4Var = (pn4) oVarA.f66620a.f66594a;
        pn4Var.f407531d = i16;
        pn4Var.f407532e = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f282256d = u0Var;
        return dispatch(sVar, this.f282257e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1740;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneOpTvHist", "onGYNetEnd [%d,%d]", Integer.valueOf(i17), Integer.valueOf(i18));
        this.f282256d.onSceneEnd(i17, i18, str, this);
    }
}
