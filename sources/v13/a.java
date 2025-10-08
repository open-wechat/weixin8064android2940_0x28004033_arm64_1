package v13;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.d1;
import wq4.rj0;
import wq4.sj0;

/* loaded from: classes2.dex */
public class a extends d1 {

    /* renamed from: d, reason: collision with root package name */
    public final o f377805d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f377806e;

    /* renamed from: f, reason: collision with root package name */
    public sj0 f377807f;

    public a(String str) {
        l lVar = new l();
        lVar.f66574a = new rj0();
        lVar.f66575b = new sj0();
        lVar.f66577d = 1987;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66576c = "/cgi-bin/mmpay-bin/ftfhb/ffclearwxhb";
        o oVarA = lVar.a();
        this.f377805d = oVarA;
        ((rj0) oVarA.f66620a.f66594a).f409094d = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f377806e = u0Var;
        return dispatch(sVar, this.f377805d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1987;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        this.f377807f = (sj0) ((o) v0Var).f66621b.f66604a;
        m2.j("NetSceneF2FLuckyMoneyClear", "errType %d,errCode %d,errMsg %s", Integer.valueOf(i17), Integer.valueOf(this.f377807f.f409901d), this.f377807f.f409902e);
        u0 u0Var = this.f377806e;
        if (u0Var != null) {
            sj0 sj0Var = this.f377807f;
            u0Var.onSceneEnd(i17, sj0Var.f409901d, sj0Var.f409902e, this);
        }
    }
}
