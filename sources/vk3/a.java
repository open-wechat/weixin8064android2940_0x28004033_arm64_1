package vk3;

import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.w9;
import wq4.x9;

/* loaded from: classes4.dex */
public class a extends b {

    /* renamed from: r */
    public final o f383930r;

    /* renamed from: s */
    public x9 f383931s;

    /* renamed from: t */
    public u0 f383932t;

    /* renamed from: u */
    public final String f383933u;

    public a(String str, String str2, String str3) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new w9();
        lVar.f66575b = new x9();
        lVar.f66577d = 1348;
        lVar.f66576c = "/cgi-bin/mmpay-bin/appointbank_tsbc";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f383930r = oVarA;
        w9 w9Var = (w9) oVarA.f66620a.f66594a;
        w9Var.f413209d = str;
        w9Var.f413211f = str2;
        w9Var.f413210e = str3;
        this.f383933u = str;
        m2.j("MicroMsg.NetSceneBankRemitAppointBank", "seqno: %s, timing_id: %s, bankType: %s", str, str2, str3);
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneBankRemitAppointBank", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        x9 x9Var = (x9) ((o) v0Var).f66621b.f66604a;
        this.f383931s = x9Var;
        m2.j("MicroMsg.NetSceneBankRemitAppointBank", "retcode: %s, retmsg: %s", Integer.valueOf(x9Var.f414113d), this.f383931s.f414114e);
        u0 u0Var = this.f383932t;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(v0 v0Var) {
        x9 x9Var = (x9) ((o) v0Var).f66621b.f66604a;
        this.f200671f = x9Var.f414113d;
        this.f200673h = x9Var.f414114e;
    }

    @Override // com.tencent.mm.wallet_core.model.y0, com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f383932t = u0Var;
        return dispatch(sVar, this.f383930r, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1348;
    }
}
