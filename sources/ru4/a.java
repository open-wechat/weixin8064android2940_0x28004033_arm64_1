package ru4;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.o83;
import wq4.p83;

/* loaded from: classes5.dex */
public final class a extends n1 implements l0 {

    /* renamed from: d */
    public final String f349696d = "MicroMsg.NetSceneGetLensInfo";

    /* renamed from: e */
    public final o f349697e;

    /* renamed from: f */
    public u0 f349698f;

    public a() {
        o83 o83Var = new o83();
        o83Var.f406373d = "com.tencent.xin.lens.lens_test1";
        l lVar = new l();
        lVar.f66574a = o83Var;
        lVar.f66575b = new p83();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getlensinfo";
        lVar.f66577d = 3903;
        this.f349697e = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f349698f = u0Var;
        return dispatch(sVar, this.f349697e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3903;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j(this.f349696d, "onGYNetEnd: " + i17 + ", " + i18, null);
        u0 u0Var = this.f349698f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
