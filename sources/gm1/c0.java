package gm1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.td5;
import wq4.ud5;

/* loaded from: classes4.dex */
public class c0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f254391d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f254392e;

    public c0(float f16, float f17, String str, String str2, int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new td5();
        lVar.f66575b = new ud5();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/card/reportlocation";
        lVar.f66577d = com.tencent.mm.plugin.appbrand.ad.jsapi.e.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 2;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f254391d = oVarA;
        td5 td5Var = (td5) oVarA.f66620a.f66594a;
        td5Var.f410691e = f16;
        td5Var.f410690d = f17;
        td5Var.f410694h = str;
        td5Var.f410693g = str2;
        td5Var.f410692f = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f254392e = u0Var;
        return dispatch(sVar, this.f254391d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return com.tencent.mm.plugin.appbrand.ad.jsapi.e.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneCardReportLocation", "onGYNetEnd, errType = " + i17 + " errCode = " + i18, null);
        this.f254392e.onSceneEnd(i17, i18, str, this);
    }
}
