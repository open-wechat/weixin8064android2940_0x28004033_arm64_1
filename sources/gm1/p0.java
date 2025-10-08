package gm1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.vd5;
import wq4.wd5;

/* loaded from: classes4.dex */
public class p0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f254491d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f254492e;

    public p0(String str, byte[] bArr, float f16, float f17, float f18, boolean z16, boolean z17) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new vd5();
        lVar.f66575b = new wd5();
        lVar.f66576c = "/cgi-bin/card/reportlotionorbluetoothinfo";
        lVar.f66577d = 2574;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f254491d = oVarA;
        vd5 vd5Var = (vd5) oVarA.f66620a.f66594a;
        vd5Var.f412425h = str;
        vd5Var.f412424g = com.tencent.mm.protobuf.g.b(bArr);
        vd5Var.f412421d = f16;
        vd5Var.f412422e = f17;
        vd5Var.f412423f = f18;
        vd5Var.f412426i = z16;
        vd5Var.f412427m = z17;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f254492e = u0Var;
        return dispatch(sVar, this.f254491d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2574;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneReportLotionOrBluetoothInfo", "onGYNetEnd, errType = " + i17 + " errCode = " + i18, null);
        this.f254492e.onSceneEnd(i17, i18, str, this);
    }
}
