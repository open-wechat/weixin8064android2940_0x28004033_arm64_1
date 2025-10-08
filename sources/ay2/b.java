package ay2;

import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.y0;
import wq4.fy;
import wq4.gy;

/* loaded from: classes2.dex */
public class b extends y0 {

    /* renamed from: r */
    public gy f10312r;

    /* renamed from: s */
    public final String f10313s;

    public b(String str, int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new fy();
        lVar.f66575b = new gy();
        lVar.f66577d = 2926;
        lVar.f66576c = "/cgi-bin/mmpay-bin/checkhoneyuser";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f200676n = oVarA;
        fy fyVar = (fy) oVarA.f66620a.f66594a;
        fyVar.f399492d = str;
        fyVar.f399493e = i16;
        this.f10313s = str;
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneCheckHoneyUser", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        gy gyVar = (gy) ((o) v0Var).f66621b.f66604a;
        this.f10312r = gyVar;
        m2.j("MicroMsg.NetSceneCheckHoneyUser", "retcode: %s, retmsg: %s", Integer.valueOf(gyVar.f400365d), this.f10312r.f400366e);
        u0 u0Var = this.f200677o;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(v0 v0Var) {
        gy gyVar = (gy) ((o) v0Var).f66621b.f66604a;
        this.f200671f = gyVar.f400365d;
        this.f200673h = gyVar.f400366e;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2926;
    }
}
