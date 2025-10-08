package mh4;

import wq4.px6;
import wq4.qx6;

/* loaded from: classes9.dex */
public class r1 extends a implements com.tencent.mm.network.l0 {

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f305278i;

    /* renamed from: m, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f305279m;

    /* renamed from: n, reason: collision with root package name */
    public final l1 f305280n;

    /* renamed from: o, reason: collision with root package name */
    public qx6 f305281o;

    public r1(l1 l1Var) {
        this.f305280n = l1Var;
        this.f305005g = l1Var.f305218y;
        px6 px6Var = new px6();
        px6Var.f407750e = 1;
        px6Var.f407749d = l1Var.C;
        this.f305281o = new qx6();
        Object[] objArr = {Integer.valueOf(l1Var.f305199f), l1Var.B};
        int i16 = uk.b.f373543a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.NetSceneWebSearchAiScanImageRetrieval", "create NetSceneWebSearchAiScanImageRetrieval scene:%s requestKey:%s", objArr);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 1532;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/usrmsg/aiscan_image_retrieval";
        lVar.f66574a = px6Var;
        lVar.f66575b = this.f305281o;
        this.f305279m = lVar.a();
    }

    @Override // mh4.a
    public String K() {
        return this.f305281o.f408575d;
    }

    @Override // mh4.a
    public int L() {
        return 0;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f305278i = u0Var;
        return dispatch(sVar, this.f305279m, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1532;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        Object[] objArr = {Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str};
        int i19 = uk.b.f373543a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.NetSceneWebSearchAiScanImageRetrieval", "netId: %s errType:%s errCode:%s errMsg:%s", objArr);
        if (i17 == 0 || i18 == 0) {
            this.f305281o = (qx6) this.f305279m.f66621b.f66604a;
        }
        this.f305278i.onSceneEnd(i17, i18, str, this);
    }
}
