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
import wq4.ky;
import wq4.ly;
import yy0.j1;

/* loaded from: classes4.dex */
public class a extends n1 implements l0 {

    /* renamed from: d */
    public u0 f207457d;

    /* renamed from: e */
    public final o f207458e;

    /* renamed from: f */
    public final byte[] f207459f;

    public a(String str, byte[] bArr) throws IOException {
        l lVar = new l();
        lVar.f66574a = new ky();
        lVar.f66575b = new ly();
        lVar.f66577d = 503;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66576c = "/cgi-bin/micromsg-bin/checkloginqrcode";
        o oVarA = lVar.a();
        this.f207458e = oVarA;
        ky kyVar = (ky) oVarA.f66620a.f66594a;
        byte[] bArrR0 = x8.r0();
        kyVar.f403592d = j1.a(bArrR0);
        kyVar.f403594f = (int) (System.currentTimeMillis() / 1000);
        kyVar.f403593e = str;
        kyVar.f403595g = 0;
        oVarA.setRsaInfo(bi.a());
        oVarA.f66624e = 1;
        oVarA.getReqObj().setPassKey(bArrR0);
        this.f207459f = bArr;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f207457d = u0Var;
        return dispatch(sVar, this.f207458e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 503;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneCheckLoginQRCode", "errType %d,errCode %d,errMsg %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        u0 u0Var = this.f207457d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
