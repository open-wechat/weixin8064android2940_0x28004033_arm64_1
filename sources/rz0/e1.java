package rz0;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.xz;
import wq4.yz;

/* loaded from: classes4.dex */
public class e1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f350922d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f350923e;

    public e1(int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new xz();
        lVar.f66575b = new yz();
        lVar.f66576c = "/cgi-bin/micromsg-bin/checkunbind";
        lVar.f66577d = 254;
        lVar.f66578e = 131;
        lVar.f66579f = 1000000131;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f350923e = oVarA;
        ((xz) oVarA.f66620a.f66594a).f414753d = i16;
    }

    public String K() {
        try {
            return ((yz) this.f350923e.f66621b.f66604a).f415656d;
        } catch (Exception e16) {
            m2.n("MicroMsg.NetSceneCheckUnBind", e16, "", new Object[0]);
            return null;
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f350922d = u0Var;
        return dispatch(sVar, this.f350923e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 254;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        updateDispatchId(i16);
        this.f350922d.onSceneEnd(i17, i18, str, this);
    }
}
