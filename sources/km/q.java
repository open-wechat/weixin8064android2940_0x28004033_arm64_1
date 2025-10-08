package km;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.hb0;
import wq4.ib0;

/* loaded from: classes2.dex */
public class q extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public u0 f291419d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f291420e;

    public q(String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new hb0();
        lVar.f66575b = new ib0();
        lVar.f66576c = "/cgi-bin/micromsg-bin/dismisschatroom";
        lVar.f66577d = 6217;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f291420e = oVarA;
        ((hb0) oVarA.f66620a.f66594a).f400702d = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f291419d = u0Var;
        return dispatch(sVar, this.f291420e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 6217;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (i17 == 0 && i18 == 0) {
            m2.j("MicroMsg.NetSceneExtFunctionSwitch", "return is 0.now we parse the json and resetList..", null);
        }
        this.f291419d.onSceneEnd(i17, i18, str, this);
    }
}
