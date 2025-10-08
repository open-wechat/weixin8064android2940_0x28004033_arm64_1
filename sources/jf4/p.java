package jf4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.ei0;
import wq4.fi0;

/* loaded from: classes2.dex */
public class p extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public fi0 f279737d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f279738e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f279739f;

    /* renamed from: g, reason: collision with root package name */
    public u0 f279740g;

    public p(String str, boolean z16) {
        this.f279738e = z16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ei0();
        lVar.f66575b = new fi0();
        if (z16) {
            lVar.f66577d = 2529;
            lVar.f66576c = "/cgi-bin/mmpay-bin/mktf2fmodifyexposure";
        } else {
            lVar.f66577d = 2888;
            lVar.f66576c = "/cgi-bin/mmpay-bin/mktmodifyexposure";
        }
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f279739f = oVarA;
        ((ei0) oVarA.f66620a.f66594a).f398217d = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f279740g = u0Var;
        return dispatch(sVar, this.f279739f, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return this.f279738e ? 2529 : 2888;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneMktModifyExposure", "onGYNetEnd, netId: %s, errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f279737d = (fi0) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        u0 u0Var = this.f279740g;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
