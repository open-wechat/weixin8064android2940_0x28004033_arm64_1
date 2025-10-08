package vz0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.jx;
import wq4.kx;

/* loaded from: classes2.dex */
public class c0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f387228d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f387229e;

    public c0() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new jx();
        lVar.f66575b = new kx();
        lVar.f66576c = "/cgi-bin/micromsg-bin/checkcansetalias";
        lVar.f66577d = 926;
        this.f387228d = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f387229e = u0Var;
        return dispatch(sVar, this.f387228d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 926;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneCheckModifyAlias", "errType %d, errCode %d, errMsg %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f387229e.onSceneEnd(i17, i18, str, this);
    }
}
