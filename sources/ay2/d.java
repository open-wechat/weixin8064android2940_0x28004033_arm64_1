package ay2;

import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.y0;
import rf4.g0;
import wq4.w43;
import wq4.x43;

/* loaded from: classes4.dex */
public class d extends y0 {

    /* renamed from: r */
    public x43 f10315r;

    public d(String str, long j16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new w43();
        lVar.f66575b = new x43();
        lVar.f66577d = 2630;
        lVar.f66576c = "/cgi-bin/mmpay-bin/createhpcardtoken";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f200676n = oVarA;
        w43 w43Var = (w43) oVarA.f66620a.f66594a;
        w43Var.f413145d = str;
        w43Var.f413146e = j16;
        w43Var.f413147f = g0.c();
        m2.j("MicroMsg.NetSceneGetCreateTokenSign", "take_message: %s, credit_line: %s", str, Long.valueOf(j16));
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneGetCreateTokenSign", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        x43 x43Var = (x43) ((o) v0Var).f66621b.f66604a;
        this.f10315r = x43Var;
        m2.j("MicroMsg.NetSceneGetCreateTokenSign", "retcode: %s, retmsg: %s", Integer.valueOf(x43Var.f413993d), this.f10315r.f413994e);
        u0 u0Var = this.f200677o;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(v0 v0Var) {
        x43 x43Var = (x43) ((o) v0Var).f66621b.f66604a;
        this.f200671f = x43Var.f413993d;
        this.f200673h = x43Var.f413994e;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2630;
    }
}
