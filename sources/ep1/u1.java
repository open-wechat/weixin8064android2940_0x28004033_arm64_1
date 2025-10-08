package ep1;

import wq4.bu;
import wq4.cu;

/* loaded from: classes4.dex */
public class u1 extends com.tencent.mm.wallet_core.model.d1 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f222861d;

    /* renamed from: e, reason: collision with root package name */
    public cu f222862e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f222863f;

    /* renamed from: g, reason: collision with root package name */
    public final String f222864g;

    public u1(int i16, int i17, com.tencent.mm.protobuf.g gVar, com.tencent.mm.protobuf.g gVar2, String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new bu();
        lVar.f66575b = new cu();
        lVar.f66577d = 1317;
        lVar.f66576c = "/cgi-bin/mmpay-bin/getmdrcvvoice";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f222861d = oVarA;
        bu buVar = (bu) oVarA.f66620a.f66594a;
        buVar.f395915d = i16;
        buVar.f395919h = i17;
        buVar.f395918g = str;
        buVar.f395916e = gVar;
        buVar.f395917f = gVar2;
        this.f222864g = str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneMDRcvVoice", "amount: %d, outtradeno: %s", Integer.valueOf(i16), str);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f222863f = u0Var;
        return dispatch(sVar, this.f222861d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1317;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr, long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneMDRcvVoice", "errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        cu cuVar = (cu) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f222862e = cuVar;
        Integer numValueOf = Integer.valueOf(cuVar.f396772d);
        cu cuVar2 = this.f222862e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneMDRcvVoice", "ret_code: %d, ret_msg: %s\uff0cvoice_type: %d", numValueOf, cuVar2.f396773e, Integer.valueOf(cuVar2.f396775g));
        com.tencent.mm.modelbase.u0 u0Var = this.f222863f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
