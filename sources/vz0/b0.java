package vz0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.ow;
import wq4.pw;

/* loaded from: classes2.dex */
public class b0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f387225d;

    /* renamed from: e */
    public u0 f387226e;

    /* renamed from: f */
    public final String f387227f;

    public b0(String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        ow owVar = new ow();
        owVar.f406847d = str;
        this.f387227f = str;
        lVar.f66574a = owVar;
        lVar.f66575b = new pw();
        lVar.f66576c = "/cgi-bin/micromsg-bin/checkaliasvalid";
        lVar.f66577d = 3516;
        this.f387225d = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f387226e = u0Var;
        return dispatch(sVar, this.f387225d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3516;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneCheckAliasValid", "errType %d, errCode %d, errMsg %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f387226e.onSceneEnd(i17, i18, str, this);
    }
}
