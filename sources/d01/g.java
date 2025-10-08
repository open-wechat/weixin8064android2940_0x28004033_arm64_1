package d01;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.of6;
import wq4.pf6;

/* loaded from: classes4.dex */
public final class g extends n1 implements l0 {

    /* renamed from: d */
    public u0 f207324d;

    /* renamed from: e */
    public final o f207325e;

    /* renamed from: f */
    public final h f207326f;

    /* renamed from: g */
    public final String f207327g;

    public g(h hVar, String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new of6();
        lVar.f66575b = new pf6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/updatesafedevice";
        lVar.f66577d = 361;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f207325e = oVarA;
        this.f207326f = hVar;
        this.f207327g = str;
        of6 of6Var = (of6) oVarA.f66620a.f66594a;
        of6Var.f406534d = hVar.field_uid;
        of6Var.f406535e = str;
        of6Var.f406536f = hVar.field_devicetype;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        h hVar = this.f207326f;
        if (x8.K0(hVar.field_uid) || x8.K0(this.f207327g) || x8.K0(hVar.field_devicetype)) {
            m2.e("MicroMsg.NetscenUpdateSafeDevice", "null device is or device name or device type", null);
            return -1;
        }
        this.f207324d = u0Var;
        return dispatch(sVar, this.f207325e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 361;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetscenUpdateSafeDevice", "errType = " + i17 + ", errCode = " + i18, null);
        if (i17 == 0 && i18 == 0) {
            this.f207326f.field_name = this.f207327g;
        }
        this.f207324d.onSceneEnd(i17, i18, str, this);
    }
}
