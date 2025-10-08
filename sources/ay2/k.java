package ay2;

import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.y0;
import wq4.n45;
import wq4.o45;

/* loaded from: classes2.dex */
public class k extends y0 {

    /* renamed from: r, reason: collision with root package name */
    public o45 f10324r;

    public k(String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new n45();
        lVar.f66575b = new o45();
        lVar.f66577d = 2851;
        lVar.f66576c = "/cgi-bin/mmpay-bin/qryhpcarddetail";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f200676n = oVarA;
        ((n45) oVarA.f66620a.f66594a).f405378d = str;
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneQryHoneyPayCardDetail", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        o45 o45Var = (o45) ((o) v0Var).f66621b.f66604a;
        this.f10324r = o45Var;
        m2.j("MicroMsg.NetSceneQryHoneyPayCardDetail", "retcode: %s, retmsg: %s", Integer.valueOf(o45Var.f406265d), this.f10324r.f406266e);
        u0 u0Var = this.f200677o;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(v0 v0Var) {
        o45 o45Var = (o45) ((o) v0Var).f66621b.f66604a;
        this.f200671f = o45Var.f406265d;
        this.f200673h = o45Var.f406266e;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2851;
    }
}
