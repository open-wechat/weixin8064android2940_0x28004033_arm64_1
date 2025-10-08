package ay2;

import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.y0;
import wq4.dy;
import wq4.ey;

/* loaded from: classes4.dex */
public class a extends y0 {

    /* renamed from: r */
    public ey f10311r;

    public a() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new dy();
        lVar.f66575b = new ey();
        lVar.f66577d = 2618;
        lVar.f66576c = "/cgi-bin/mmpay-bin/checkhoneypayer";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f200676n = oVarA;
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneCheckHoneyPayer", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        ey eyVar = (ey) ((o) v0Var).f66621b.f66604a;
        this.f10311r = eyVar;
        m2.j("MicroMsg.NetSceneCheckHoneyPayer", "retcode: %s, retmsg: %s", Integer.valueOf(eyVar.f398608d), this.f10311r.f398609e);
        u0 u0Var = this.f200677o;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(v0 v0Var) {
        ey eyVar = (ey) ((o) v0Var).f66621b.f66604a;
        this.f200671f = eyVar.f398608d;
        this.f200673h = eyVar.f398609e;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2618;
    }
}
