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
import wq4.tj0;
import wq4.uj0;

/* loaded from: classes4.dex */
public class b extends d1 {

    /* renamed from: d, reason: collision with root package name */
    public final o f377808d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f377809e;

    /* renamed from: f, reason: collision with root package name */
    public int f377810f;

    /* renamed from: g, reason: collision with root package name */
    public String f377811g;

    public b(String str) {
        l lVar = new l();
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66574a = new tj0();
        lVar.f66575b = new uj0();
        lVar.f66577d = 1971;
        lVar.f66576c = "/cgi-bin/mmpay-bin/ftfhb/ffwxhbinvalidateshareurl";
        o oVarA = lVar.a();
        this.f377808d = oVarA;
        tj0 tj0Var = (tj0) oVarA.f66620a.f66594a;
        r1 r1VarB = g0.b();
        if (r1VarB != null) {
            tj0Var.f410807e = r1VarB.f408629f;
            tj0Var.f410808f = r1VarB.f408630g;
        }
        tj0Var.f410806d = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f377809e = u0Var;
        return dispatch(sVar, this.f377808d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1971;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        m2.j(" NetSceneF2FLuckyMoneyInvalid", "errType %d,errCode %d,errMsg %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        uj0 uj0Var = (uj0) ((o) v0Var).f66621b.f66604a;
        int i19 = uj0Var.f411662d;
        this.f377810f = i19;
        String str2 = uj0Var.f411663e;
        this.f377811g = str2;
        u0 u0Var = this.f377809e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i19, str2, this);
        }
    }
}
