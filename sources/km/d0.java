package km;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.hg6;
import wq4.ig6;

/* loaded from: classes4.dex */
public class d0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public u0 f291356d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f291357e;

    /* renamed from: f */
    public ig6 f291358f;

    /* renamed from: g */
    public final String f291359g;

    public d0(String str, String str2, int i16) {
        Object[] objArr = new Object[1];
        boolean z16 = x8.f182599a;
        objArr[0] = str == null ? "" : str;
        m2.j("MicroMsg.NetSceneUpgradeAssociateChatRoom", "NetSceneUpgradeAssociateChatRoom roomname:%s", objArr);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66576c = "/cgi-bin/micromsg-bin/upgradeassociatechatroom";
        lVar.f66577d = 3927;
        lVar.f66574a = new hg6();
        lVar.f66575b = new ig6();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f291357e = oVarA;
        this.f291359g = str;
        hg6 hg6Var = (hg6) oVarA.f66620a.f66594a;
        hg6Var.f400784d = str;
        hg6Var.f400785e = str2;
        hg6Var.f400786f = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f291356d = u0Var;
        com.tencent.mm.modelbase.o oVar = this.f291357e;
        this.f291358f = (ig6) oVar.f66621b.f66604a;
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3927;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f291356d.onSceneEnd(i17, i18, str, this);
    }
}
