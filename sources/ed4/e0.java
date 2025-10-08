package ed4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.voip.model.g1;
import com.tencent.mm.plugin.voip.model.h1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import rg0.j1;

/* loaded from: classes10.dex */
public abstract class e0 extends n1 implements l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.o f220545d;

    /* renamed from: e */
    public u0 f220546e;

    /* renamed from: f */
    public u0 f220547f;

    /* renamed from: g */
    public final g1 f220548g = h1.a();

    public int K() {
        return 0;
    }

    public void L(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
    }

    public abstract u0 M();

    public Object N() {
        return this.f220545d.f66621b.f66604a;
    }

    public void O() {
        m2.j("MicroMsg.VoipNetSceneBase", "netscene " + getClass().getSimpleName() + '@' + Integer.toHexString(hashCode()) + " is started.", null);
        j1.d().g(this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        int iK = K();
        if (iK != 0) {
            return iK;
        }
        this.f220547f = u0Var;
        this.f220546e = M();
        return dispatch(sVar, this.f220545d, this);
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        L(i16, i17, i18, str, v0Var, bArr);
        u0 u0Var = this.f220547f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
        if (this.f220546e != null) {
            x3.h(new d0(this, i17, i18, str));
        }
    }
}
