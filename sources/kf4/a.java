package kf4;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.ju4;
import wq4.ku4;

/* loaded from: classes2.dex */
public class a extends n1 implements l0 {

    /* renamed from: d */
    public u0 f289115d;

    /* renamed from: e */
    public final o f289116e;

    public a(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        l lVar = new l();
        lVar.f66574a = new ju4();
        lVar.f66575b = new ku4();
        lVar.f66576c = "/cgi-bin/mmpay-bin/payibgcheckjsapisign";
        lVar.f66577d = 1767;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f289116e = oVarA;
        ju4 ju4Var = (ju4) oVarA.f66620a.f66594a;
        ju4Var.f402693d = str;
        ju4Var.f402696g = str4;
        ju4Var.f402694e = str2;
        ju4Var.f402697h = str5;
        ju4Var.f402698i = str6;
        ju4Var.f402695f = str3;
        ju4Var.f402699m = str7;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f289115d = u0Var;
        return dispatch(sVar, this.f289116e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1767;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneIbgCheckJsapi", "check jsapi: errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        ku4 ku4Var = (ku4) ((o) v0Var).f66621b.f66604a;
        if (i18 == 0 && i17 == 0) {
            i18 = ku4Var.f403458d;
            str = ku4Var.f403459e;
        }
        this.f289115d.onSceneEnd(i17, i18, str, this);
    }
}
