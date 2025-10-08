package ep1;

import wq4.ku;
import wq4.lu;

/* loaded from: classes10.dex */
public class s1 extends com.tencent.mm.wallet_core.model.d1 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f222836d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f222837e;

    public s1(int i16, int i17, String str, String str2, com.tencent.mm.protobuf.g gVar) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ku();
        lVar.f66575b = new lu();
        lVar.f66577d = 3781;
        lVar.f66576c = "/cgi-bin/mmpay-bin/qrcodesavenotify";
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f222836d = oVarA;
        ku kuVar = (ku) oVarA.f66620a.f66594a;
        kuVar.f403448d = i16;
        kuVar.f403449e = i17;
        kuVar.f403450f = str;
        kuVar.f403451g = str2;
        kuVar.f403452h = (int) (System.currentTimeMillis() / 1000);
        kuVar.f403453i = gVar;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f222837e = u0Var;
        return dispatch(sVar, this.f222836d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3781;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr, long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneF2fQrcodeSaveNotify", "errType = %s errCode = %s errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
        }
        this.f222837e.onSceneEnd(i17, i18, str, this);
    }
}
