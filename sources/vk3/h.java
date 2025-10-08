package vk3;

import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.ke4;
import wq4.le4;

/* loaded from: classes2.dex */
public class h extends b {

    /* renamed from: r, reason: collision with root package name */
    public final o f383951r;

    /* renamed from: s, reason: collision with root package name */
    public le4 f383952s;

    /* renamed from: t, reason: collision with root package name */
    public u0 f383953t;

    /* renamed from: u, reason: collision with root package name */
    public final String f383954u;

    /* renamed from: v, reason: collision with root package name */
    public final String f383955v;

    public h(String str, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ke4();
        lVar.f66575b = new le4();
        lVar.f66577d = 1590;
        lVar.f66576c = "/cgi-bin/mmpay-bin/modifyexplain_tsbc";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f383951r = oVarA;
        ke4 ke4Var = (ke4) oVarA.f66620a.f66594a;
        ke4Var.f403074d = str;
        ke4Var.f403075e = str2;
        this.f383954u = str;
        this.f383955v = str2;
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneBankRemitModifyExplain", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        le4 le4Var = (le4) ((o) v0Var).f66621b.f66604a;
        this.f383952s = le4Var;
        m2.j("MicroMsg.NetSceneBankRemitModifyExplain", "retcode: %s, retmsg: %s", Integer.valueOf(le4Var.f404010d), this.f383952s.f404011e);
        u0 u0Var = this.f383953t;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(v0 v0Var) {
        le4 le4Var = (le4) ((o) v0Var).f66621b.f66604a;
        this.f200671f = le4Var.f404010d;
        this.f200673h = le4Var.f404011e;
    }

    @Override // com.tencent.mm.wallet_core.model.y0, com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f383953t = u0Var;
        return dispatch(sVar, this.f383951r, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1590;
    }
}
