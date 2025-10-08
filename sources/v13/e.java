package v13;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.d1;
import rf4.g0;
import wq4.r1;
import wq4.xj0;
import wq4.yj0;

/* loaded from: classes8.dex */
public class e extends d1 {

    /* renamed from: d, reason: collision with root package name */
    public final o f377836d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f377837e;

    /* renamed from: f, reason: collision with root package name */
    public String f377838f;

    /* renamed from: g, reason: collision with root package name */
    public String f377839g;

    /* renamed from: h, reason: collision with root package name */
    public String f377840h;

    /* renamed from: i, reason: collision with root package name */
    public String f377841i;

    /* renamed from: m, reason: collision with root package name */
    public int f377842m;

    public e() {
        l lVar = new l();
        lVar.f66574a = new xj0();
        lVar.f66575b = new yj0();
        lVar.f66577d = 1990;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66576c = "/cgi-bin/mmpay-bin/ftfhb/ffquerydowxhb";
        o oVarA = lVar.a();
        this.f377836d = oVarA;
        xj0 xj0Var = (xj0) oVarA.f66620a.f66594a;
        xj0Var.f414382f = System.currentTimeMillis() / 1000;
        r1 r1VarB = g0.b();
        if (r1VarB != null) {
            xj0Var.f414380d = r1VarB.f408629f;
            xj0Var.f414381e = r1VarB.f408630g;
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f377837e = u0Var;
        return dispatch(sVar, this.f377836d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1990;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        m2.j("NetSceneF2FLuckyMoneyQuery", "errType %d,errCode %d,errMsg %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        yj0 yj0Var = (yj0) ((o) v0Var).f66621b.f66604a;
        this.f377838f = yj0Var.f415268f;
        this.f377839g = yj0Var.f415269g;
        this.f377842m = yj0Var.f415270h;
        this.f377840h = yj0Var.f415272m;
        this.f377841i = yj0Var.f415271i;
        u0 u0Var = this.f377837e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, yj0Var.f415266d, yj0Var.f415267e, this);
        }
    }
}
