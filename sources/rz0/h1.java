package rz0;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.ca3;
import wq4.da3;
import wq4.sm4;

/* loaded from: classes4.dex */
public class h1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f350936d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f350937e;

    /* renamed from: f */
    public int f350938f;

    public h1(String str, int i16, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 3513;
        lVar.f66576c = "/cgi-bin/micromsg-bin/getoldacctfriend";
        ca3 ca3Var = new ca3();
        this.f350938f = i16;
        ca3Var.f396277e = i16;
        ca3Var.f396276d = str;
        ca3Var.f396278f = str2;
        lVar.f66574a = ca3Var;
        lVar.f66575b = new da3();
        this.f350936d = lVar.a();
        m2.j("MicroMsg.NetSceneGetOldAccountFriend", "get old account friend %s, max seq %d, session %s", str, Integer.valueOf(i16), str2);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f350937e = u0Var;
        return dispatch(sVar, this.f350936d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3513;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneGetOldAccountFriend", "errType %d, errCode %d, errMsg %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.modelbase.o oVar = this.f350936d;
            if (!((da3) oVar.f66621b.f66604a).f397246d.isEmpty()) {
                this.f350938f = ((sm4) ((da3) oVar.f66621b.f66604a).f397246d.get(((da3) r1).f397246d.size() - 1)).f410022f;
            }
        }
        this.f350937e.onSceneEnd(i17, i18, str, this);
    }
}
