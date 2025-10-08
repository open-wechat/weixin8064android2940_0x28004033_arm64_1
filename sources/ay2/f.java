package ay2;

import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.y0;
import wq4.hn3;
import wq4.in3;

/* loaded from: classes4.dex */
public class f extends y0 {

    /* renamed from: r */
    public in3 f10317r;

    public f() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new hn3();
        lVar.f66575b = new in3();
        lVar.f66577d = 2725;
        lVar.f66576c = "/cgi-bin/mmpay-bin/honeypayerlist";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f200676n = oVarA;
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneHoneyPayerList", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        in3 in3Var = (in3) ((o) v0Var).f66621b.f66604a;
        this.f10317r = in3Var;
        m2.j("MicroMsg.NetSceneHoneyPayerList", "retcode: %s, retmsg: %s", Integer.valueOf(in3Var.f401744d), this.f10317r.f401745e);
        u0 u0Var = this.f200677o;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(v0 v0Var) {
        in3 in3Var = (in3) ((o) v0Var).f66621b.f66604a;
        this.f200671f = in3Var.f401744d;
        this.f200673h = in3Var.f401745e;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2725;
    }
}
