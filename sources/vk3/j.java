package vk3;

import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.f55;
import wq4.g55;

/* loaded from: classes2.dex */
public class j extends b {

    /* renamed from: r, reason: collision with root package name */
    public final o f383959r;

    /* renamed from: s, reason: collision with root package name */
    public g55 f383960s;

    /* renamed from: t, reason: collision with root package name */
    public u0 f383961t;

    public j(String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new f55();
        lVar.f66575b = new g55();
        lVar.f66577d = 1579;
        lVar.f66576c = "/cgi-bin/mmpay-bin/querydetail_tsbc";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f383959r = oVarA;
        ((f55) oVarA.f66620a.f66594a).f398805d = str;
        m2.j("MicroMsg.NetSceneBankRemitQueryDetail", "bill id: %s", str);
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneBankRemitQueryDetail", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f383960s = (g55) ((o) v0Var).f66621b.f66604a;
        u0 u0Var = this.f383961t;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(v0 v0Var) {
        g55 g55Var = (g55) ((o) v0Var).f66621b.f66604a;
        this.f200671f = g55Var.f399637d;
        this.f200673h = g55Var.f399638e;
    }

    @Override // com.tencent.mm.wallet_core.model.y0, com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f383961t = u0Var;
        return dispatch(sVar, this.f383959r, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1579;
    }
}
