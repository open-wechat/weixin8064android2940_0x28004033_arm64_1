package ay2;

import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.y0;
import wq4.he6;
import wq4.ie6;

/* loaded from: classes2.dex */
public class n extends y0 {

    /* renamed from: r, reason: collision with root package name */
    public ie6 f10327r;

    public n(String str, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new he6();
        lVar.f66575b = new ie6();
        lVar.f66577d = 2659;
        lVar.f66576c = "/cgi-bin/mmpay-bin/unbindhpcard";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f200676n = oVarA;
        he6 he6Var = (he6) oVarA.f66620a.f66594a;
        he6Var.f400756d = str;
        he6Var.f400757e = str2;
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneUnbindHoneyPayCard", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        ie6 ie6Var = (ie6) ((o) v0Var).f66621b.f66604a;
        this.f10327r = ie6Var;
        m2.j("MicroMsg.NetSceneUnbindHoneyPayCard", "retcode: %s, retmsg: %s", Integer.valueOf(ie6Var.f401521d), this.f10327r.f401522e);
        u0 u0Var = this.f200677o;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(v0 v0Var) {
        ie6 ie6Var = (ie6) ((o) v0Var).f66621b.f66604a;
        this.f200671f = ie6Var.f401521d;
        this.f200673h = ie6Var.f401522e;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2659;
    }
}
