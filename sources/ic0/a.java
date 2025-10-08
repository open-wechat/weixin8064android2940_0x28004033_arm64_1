package ic0;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.be5;
import wq4.ce5;

/* loaded from: classes5.dex */
public class a extends n1 implements l0 {

    /* renamed from: d */
    public final o f269237d;

    /* renamed from: e */
    public u0 f269238e;

    public a(int i16, String str, int i17, String str2, int i18, String str3, String str4) {
        l lVar = new l();
        lVar.f66574a = new be5();
        lVar.f66575b = new ce5();
        lVar.f66577d = 5193;
        lVar.f66576c = "/cgi-bin/mmpay-bin/report_qrcode_img_classify";
        lVar.f66588o = 2;
        o oVarA = lVar.a();
        this.f269237d = oVarA;
        be5 be5Var = (be5) oVarA.f66620a.f66594a;
        be5Var.f395509e = str;
        be5Var.f395508d = i16;
        be5Var.f395512h = i18;
        be5Var.f395513i = str3;
        be5Var.f395510f = i17;
        be5Var.f395511g = str2;
        be5Var.f395514m = str4;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f269238e = u0Var;
        return dispatch(sVar, this.f269237d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 5193;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneQRCodeOCRScanReport", "errType = %s errCode = %s errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
        }
        this.f269238e.onSceneEnd(i17, i18, str, this);
    }
}
