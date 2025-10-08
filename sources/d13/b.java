package d13;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import tq4.bi;
import wq4.hs6;
import wq4.nh5;
import wq4.u83;
import wq4.v83;
import xc3.r;
import yy0.j1;

/* loaded from: classes4.dex */
public class b extends n1 implements l0 {

    /* renamed from: d */
    public u0 f207460d;

    /* renamed from: e */
    public final o f207461e;

    public b() throws IOException {
        l lVar = new l();
        lVar.f66574a = new u83();
        lVar.f66575b = new v83();
        lVar.f66577d = 502;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66576c = "/cgi-bin/micromsg-bin/getloginqrcode";
        o oVarA = lVar.a();
        this.f207461e = oVarA;
        u83 u83Var = (u83) oVarA.f66620a.f66594a;
        byte[] bArrR0 = x8.r0();
        u83Var.f411399d = j1.a(bArrR0);
        u83Var.f411400e = 0;
        try {
            hs6 hs6Var = new hs6();
            nh5 nh5Var = new nh5();
            nh5Var.d(r.INSTANCE.l());
            hs6Var.f401007f = nh5Var;
            nh5 nh5Var2 = new nh5();
            nh5Var2.d(hs6Var.toByteArray());
            u83Var.f411403h = nh5Var2;
        } catch (Throwable th6) {
            m2.n("MicroMsg.NetSceneGetLoginQRCode", th6, "cc throws exception.", new Object[0]);
        }
        this.f207461e.setRsaInfo(bi.a());
        o oVar = this.f207461e;
        oVar.f66624e = 1;
        oVar.getReqObj().setPassKey(bArrR0);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f207460d = u0Var;
        return dispatch(sVar, this.f207461e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 502;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneGetLoginQRCode", "errType %d,errCode %d,errMsg %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        u0 u0Var = this.f207460d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
