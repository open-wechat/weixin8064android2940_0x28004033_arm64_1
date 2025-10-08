package ox0;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.fp4;
import wq4.gp4;

/* loaded from: classes4.dex */
public class c0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f322832d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f322833e;

    /* renamed from: f, reason: collision with root package name */
    public final int f322834f;

    /* renamed from: g, reason: collision with root package name */
    public final s53.i0 f322835g;

    public c0(s53.i0 i0Var) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new fp4();
        lVar.f66575b = new gp4();
        lVar.f66576c = "/cgi-bin/micromsg-bin/openimoplog";
        lVar.f66577d = 806;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f322833e = oVarA;
        int i16 = i0Var.f351963f;
        this.f322834f = i16;
        this.f322835g = i0Var;
        m2.j("MicroMsg.Openim.NetSceneOpenIMOPLog", "type: %d", Integer.valueOf(i16));
        fp4 fp4Var = (fp4) oVarA.f66620a.f66594a;
        fp4Var.f399274d = i16;
        fp4Var.f399275e = new com.tencent.mm.protobuf.g(i0Var.a());
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f322832d = u0Var;
        return dispatch(sVar, this.f322833e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 806;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.Openim.NetSceneOpenIMOPLog", "onGYNetEnd : errType : %d, errCode : %d, errMsg : %s, opType:%d", Integer.valueOf(i17), Integer.valueOf(i18), str, Integer.valueOf(this.f322834f));
        this.f322832d.onSceneEnd(i17, i18, str, this);
    }
}
