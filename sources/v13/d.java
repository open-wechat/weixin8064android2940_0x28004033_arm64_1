package v13;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.d1;
import com.tencent.mm.wallet_core.model.t;
import rf4.g0;
import wq4.ak0;
import wq4.r1;
import wq4.zj0;

/* loaded from: classes4.dex */
public class d extends d1 implements t {

    /* renamed from: d, reason: collision with root package name */
    public final o f377830d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f377831e;

    /* renamed from: f, reason: collision with root package name */
    public ak0 f377832f;

    /* renamed from: g, reason: collision with root package name */
    public String f377833g;

    /* renamed from: h, reason: collision with root package name */
    public String f377834h;

    /* renamed from: i, reason: collision with root package name */
    public String f377835i;

    public d(int i16, int i17, int i18, int i19) {
        l lVar = new l();
        lVar.f66574a = new zj0();
        lVar.f66575b = new ak0();
        lVar.f66577d = 1970;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66576c = "/cgi-bin/mmpay-bin/ftfhb/ffrequestwxhb";
        o oVarA = lVar.a();
        this.f377830d = oVarA;
        zj0 zj0Var = (zj0) oVarA.f66620a.f66594a;
        zj0Var.f416053d = i16;
        zj0Var.f416054e = i17;
        zj0Var.f416055f = i18;
        zj0Var.f416056g = i19;
        r1 r1VarB = g0.b();
        if (r1VarB != null) {
            zj0Var.f416057h = r1VarB.f408629f;
            zj0Var.f416058i = r1VarB.f408630g;
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f377831e = u0Var;
        return dispatch(sVar, this.f377830d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1970;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        m2.j("NetSceneF2FLuckyMoneyPrepare", "errType %d,errCode %d,errMsg %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        ak0 ak0Var = (ak0) ((o) v0Var).f66621b.f66604a;
        this.f377832f = ak0Var;
        this.f377833g = ak0Var.f394841g;
        this.f377834h = ak0Var.f394840f;
        this.f377835i = ak0Var.f394842h;
        u0 u0Var = this.f377831e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
