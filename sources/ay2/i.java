package ay2;

import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.y0;
import wq4.oe4;
import wq4.pe4;

/* loaded from: classes2.dex */
public class i extends y0 {

    /* renamed from: r, reason: collision with root package name */
    public pe4 f10321r;

    /* renamed from: s, reason: collision with root package name */
    public final int f10322s;

    public i(int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new oe4();
        lVar.f66575b = new pe4();
        lVar.f66577d = 2742;
        lVar.f66576c = "/cgi-bin/mmpay-bin/modifyhppayernotify";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f200676n = oVarA;
        ((oe4) oVarA.f66620a.f66594a).f406520d = i16;
        this.f10322s = i16;
        m2.j("MicroMsg.NetSceneModifyHoneyPayerNotify", "notify flag: %s", Integer.valueOf(i16));
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneModifyHoneyPayerNotify", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        pe4 pe4Var = (pe4) ((o) v0Var).f66621b.f66604a;
        this.f10321r = pe4Var;
        m2.j("MicroMsg.NetSceneModifyHoneyPayerNotify", "retcode: %s, retmsg: %s", Integer.valueOf(pe4Var.f407311d), this.f10321r.f407312e);
        u0 u0Var = this.f200677o;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(v0 v0Var) {
        pe4 pe4Var = (pe4) ((o) v0Var).f66621b.f66604a;
        this.f200671f = pe4Var.f407311d;
        this.f200673h = pe4Var.f407312e;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2742;
    }
}
