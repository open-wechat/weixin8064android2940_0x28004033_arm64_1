package ep1;

import wq4.kt;
import wq4.lt;

/* loaded from: classes4.dex */
public class o1 extends com.tencent.mm.wallet_core.model.d1 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f222813d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f222814e;

    /* renamed from: f, reason: collision with root package name */
    public lt f222815f;

    /* renamed from: g, reason: collision with root package name */
    public final String f222816g;

    /* renamed from: h, reason: collision with root package name */
    public final int f222817h;

    /* renamed from: i, reason: collision with root package name */
    public final long f222818i;

    /* renamed from: m, reason: collision with root package name */
    public long f222819m;

    /* renamed from: n, reason: collision with root package name */
    public final long f222820n;

    public o1(int i16, int i17, com.tencent.mm.protobuf.g gVar, com.tencent.mm.protobuf.g gVar2, String str, int i18, long j16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new kt();
        lVar.f66575b = new lt();
        lVar.f66577d = p41.n0.CTRL_INDEX;
        lVar.f66576c = "/cgi-bin/mmpay-bin/getf2frcvvoice";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f222813d = oVarA;
        kt ktVar = (kt) oVarA.f66620a.f66594a;
        ktVar.f403428d = i16;
        ktVar.f403432h = i17;
        ktVar.f403431g = str;
        ktVar.f403429e = gVar;
        ktVar.f403430f = gVar2;
        this.f222816g = str;
        this.f222817h = i18;
        this.f222818i = j16;
        this.f222820n = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneF2FRcvVoice", "amount: %d, outtradeno: %s", Integer.valueOf(i16), str);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f222814e = u0Var;
        return dispatch(sVar, this.f222813d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return p41.n0.CTRL_INDEX;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr, long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneF2FRcvVoice", "errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        lt ltVar = (lt) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f222815f = ltVar;
        Integer numValueOf = Integer.valueOf(ltVar.f404384d);
        lt ltVar2 = this.f222815f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneF2FRcvVoice", "ret_code: %d, ret_msg: %s\uff0cvoice_type: %d", numValueOf, ltVar2.f404385e, Integer.valueOf(ltVar2.f404387g));
        this.f222819m = System.currentTimeMillis() - this.f222820n;
        com.tencent.mm.modelbase.u0 u0Var = this.f222814e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
