package jq3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.ef3;
import wq4.ff3;

/* loaded from: classes2.dex */
public class g extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f282249d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.o f282250e;

    /* renamed from: f, reason: collision with root package name */
    public final String f282251f;

    /* renamed from: g, reason: collision with root package name */
    public final int f282252g;

    public g(String str, int i16) {
        this.f282251f = str;
        this.f282252g = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f282249d = u0Var;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ef3();
        lVar.f66575b = new ff3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/gettvinfo";
        lVar.f66577d = com.tencent.mm.plugin.appbrand.jsapi.share.c0.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f282250e = oVarA;
        ef3 ef3Var = (ef3) oVarA.f66620a.f66594a;
        ef3Var.f398164d = this.f282251f;
        ef3Var.f398165e = this.f282252g;
        return dispatch(sVar, oVarA, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return com.tencent.mm.plugin.appbrand.jsapi.share.c0.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f282249d.onSceneEnd(i17, i18, str, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public p1 securityVerificationChecked(v0 v0Var) {
        String str;
        ef3 ef3Var = (ef3) ((com.tencent.mm.modelbase.o) v0Var).f66620a.f66594a;
        if (ef3Var.f398165e >= 0 && (str = ef3Var.f398164d) != null && str.length() > 0) {
            return p1.EOk;
        }
        m2.e("MicroMsg.scanner.NetSceneGetTVInfo", "ERR: Security Check Failed, Scene = %s", Integer.valueOf(ef3Var.f398165e));
        return p1.EFailed;
    }
}
