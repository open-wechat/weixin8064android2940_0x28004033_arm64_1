package ay2;

import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.y0;
import wq4.qe4;
import wq4.re4;
import wq4.sv4;

/* loaded from: classes4.dex */
public class j extends y0 {

    /* renamed from: r, reason: collision with root package name */
    public re4 f10323r;

    public j(sv4 sv4Var, String str, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new qe4();
        lVar.f66575b = new re4();
        lVar.f66577d = 2941;
        lVar.f66576c = "/cgi-bin/mmpay-bin/modifyhppayerpayway";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f200676n = oVarA;
        qe4 qe4Var = (qe4) oVarA.f66620a.f66594a;
        qe4Var.f408222d = sv4Var;
        qe4Var.f408223e = str;
        qe4Var.f408224f = str2;
        m2.j("MicroMsg.NetSceneModifyHoneyPayerPayWay", "cardNo: %s, suffix: %s, bankType: %s sessionId: %s", str, sv4Var.f410234h, sv4Var.f410232f, str2);
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneModifyHoneyPayerPayWay", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        re4 re4Var = (re4) ((o) v0Var).f66621b.f66604a;
        this.f10323r = re4Var;
        m2.j("MicroMsg.NetSceneModifyHoneyPayerPayWay", "retcode: %s, retmsg: %s", Integer.valueOf(re4Var.f408991d), this.f10323r.f408992e);
        u0 u0Var = this.f200677o;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(v0 v0Var) {
        re4 re4Var = (re4) ((o) v0Var).f66621b.f66604a;
        this.f200671f = re4Var.f408991d;
        this.f200673h = re4Var.f408992e;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2941;
    }
}
