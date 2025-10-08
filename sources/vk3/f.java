package vk3;

import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.n13;
import wq4.o13;

/* loaded from: classes2.dex */
public class f extends b {

    /* renamed from: r, reason: collision with root package name */
    public final o f383944r;

    /* renamed from: s, reason: collision with root package name */
    public o13 f383945s;

    /* renamed from: t, reason: collision with root package name */
    public u0 f383946t;

    /* renamed from: u, reason: collision with root package name */
    public final String f383947u;

    public f(String str, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new n13();
        lVar.f66575b = new o13();
        lVar.f66577d = 1542;
        lVar.f66576c = "/cgi-bin/mmpay-bin/getbankinfo_tsbc";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f383944r = oVarA;
        ((n13) oVarA.f66620a.f66594a).f405314d = str;
        this.f383947u = str2;
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneBankRemitGetBankInfo", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        o13 o13Var = (o13) ((o) v0Var).f66621b.f66604a;
        this.f383945s = o13Var;
        m2.j("MicroMsg.NetSceneBankRemitGetBankInfo", "retcode: %s, retmsg: %s", Integer.valueOf(o13Var.f406181d), this.f383945s.f406182e);
        u0 u0Var = this.f383946t;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(v0 v0Var) {
        o13 o13Var = (o13) ((o) v0Var).f66621b.f66604a;
        this.f200671f = o13Var.f406181d;
        this.f200673h = o13Var.f406182e;
    }

    @Override // com.tencent.mm.wallet_core.model.y0, com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f383946t = u0Var;
        return dispatch(sVar, this.f383944r, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1542;
    }
}
