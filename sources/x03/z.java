package x03;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import wq4.s83;
import wq4.t83;

/* loaded from: classes7.dex */
public class z extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f419313d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f419314e;

    /* renamed from: f, reason: collision with root package name */
    public final String f419315f;

    public z(float f16, float f17, int i16, int i17, int i18, int i19, String str, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new s83();
        lVar.f66575b = new t83();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getlocimg";
        lVar.f66577d = a71.b.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f419314e = oVarA;
        s83 s83Var = (s83) oVarA.f66620a.f66594a;
        s83Var.f409678h = str2;
        if (x8.P0(a3.f181960a)) {
            s83Var.f409679i = 1;
        } else {
            s83Var.f409679i = 0;
        }
        s83Var.f409675e = f16;
        s83Var.f409674d = f17;
        s83Var.f409680m = i16;
        m2.j("MicroMsg.NetSceneGetLocImg", "src w %d h %d", Integer.valueOf(i18), Integer.valueOf(i19));
        while (i18 * i19 > 270000) {
            i18 = (int) (i18 / 1.2d);
            i19 = (int) (i19 / 1.2d);
        }
        m2.j("MicroMsg.NetSceneGetLocImg", "NetSceneGetLocImg %f %f %d w = %d h = %d lan=%s", Float.valueOf(f16), Float.valueOf(f17), Integer.valueOf(i16), Integer.valueOf(i18), Integer.valueOf(i19), s83Var.f409678h);
        s83Var.f409677g = i19;
        s83Var.f409676f = i18;
        this.f419315f = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f419313d = u0Var;
        return dispatch(sVar, this.f419314e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return a71.b.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        try {
            byte[] bArr2 = ((t83) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a).f410552d.f405660f.f181696a;
            w6.T(this.f419315f, bArr2, 0, bArr2.length);
        } catch (Exception e16) {
            m2.n("MicroMsg.NetSceneGetLocImg", e16, "", new Object[0]);
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f419313d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
