package ae4;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.appbrand.jsapi.pay.e2;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.xo6;
import wq4.yo6;

/* loaded from: classes4.dex */
public class d extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f2748d;

    /* renamed from: e, reason: collision with root package name */
    public final o f2749e;

    public d(long j16, long j17) {
        l lVar = new l();
        lVar.f66574a = new xo6();
        lVar.f66575b = new yo6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/csvoipredirect";
        lVar.f66577d = e2.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f2749e = oVarA;
        xo6 xo6Var = (xo6) oVarA.f66620a.f66594a;
        xo6Var.f414531d = j16;
        xo6Var.f414532e = j17;
        xo6Var.f414533f = System.currentTimeMillis();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f2748d = u0Var;
        return dispatch(sVar, this.f2749e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return e2.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneVoipCSRedirect", "onGYNetEnd, errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f2748d.onSceneEnd(i17, i18, str, this);
    }
}
