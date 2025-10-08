package ay2;

import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.y0;
import rf4.g0;
import wq4.op;
import wq4.u73;
import wq4.v73;

/* loaded from: classes4.dex */
public class e extends y0 {

    /* renamed from: r */
    public v73 f10316r;

    public e(String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new u73();
        lVar.f66575b = new v73();
        lVar.f66577d = Exif.PARSE_EXIF_ERROR_NO_EXIF;
        lVar.f66576c = "/cgi-bin/mmpay-bin/gethpcard";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f200676n = oVarA;
        u73 u73Var = (u73) oVarA.f66620a.f66594a;
        u73Var.f411386d = str;
        u73Var.f411387e = g0.c();
        m2.j("MicroMsg.NetSceneGetHoneyPayCard", "card no: %s", str);
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneGetHoneyPayCard", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        v73 v73Var = (v73) ((o) v0Var).f66621b.f66604a;
        this.f10316r = v73Var;
        m2.j("MicroMsg.NetSceneGetHoneyPayCard", "retcode: %s, retmsg: %s", Integer.valueOf(v73Var.f412313d), this.f10316r.f412314e);
        op opVar = this.f10316r.f412316g;
        if (opVar != null) {
            dy2.h.k(opVar.f406713f, opVar.f406711d, opVar.f406712e, null);
        }
        u0 u0Var = this.f200677o;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(v0 v0Var) {
        v73 v73Var = (v73) ((o) v0Var).f66621b.f66604a;
        this.f200671f = v73Var.f412313d;
        this.f200673h = v73Var.f412314e;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return Exif.PARSE_EXIF_ERROR_NO_EXIF;
    }
}
