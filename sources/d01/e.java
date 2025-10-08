package d01;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import rg0.j1;
import wq4.c90;
import wq4.d90;

/* loaded from: classes2.dex */
public class e extends n1 implements l0 {

    /* renamed from: d */
    public final o f207320d;

    /* renamed from: e */
    public u0 f207321e;

    /* renamed from: f */
    public final String f207322f;

    public e(String str) {
        this.f207322f = str;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new c90();
        lVar.f66575b = new d90();
        lVar.f66576c = "/cgi-bin/micromsg-bin/delsafedevice";
        lVar.f66577d = 362;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f207320d = oVarA;
        ((c90) oVarA.f66620a.f66594a).f396237d = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        if (x8.K0(this.f207322f)) {
            m2.e("MicroMsg.NetSceneDelSafeDevice", "null device id", null);
            return -1;
        }
        this.f207321e = u0Var;
        return dispatch(sVar, this.f207320d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 362;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (i17 == 0 && i18 == 0) {
            j1.u().d().w(64, Integer.valueOf(((d90) this.f207320d.f66621b.f66604a).f397233d));
        }
        this.f207321e.onSceneEnd(i17, i18, str, this);
    }
}
