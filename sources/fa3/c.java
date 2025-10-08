package fa3;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.ge3;
import wq4.he3;

/* loaded from: classes2.dex */
public class c extends n1 implements l0 {

    /* renamed from: d */
    public u0 f227636d;

    /* renamed from: e */
    public final o f227637e;

    /* renamed from: f */
    public String f227638f = "";

    /* renamed from: g */
    public final String f227639g;

    public c(String str) {
        this.f227639g = "";
        l lVar = new l();
        lVar.f66577d = 769;
        lVar.f66576c = "/cgi-bin/micromsg-bin/getshakemusicurl";
        lVar.f66574a = new ge3();
        lVar.f66575b = new he3();
        o oVarA = lVar.a();
        this.f227637e = oVarA;
        ((ge3) oVarA.f66620a.f66594a).f399843d = str;
        this.f227639g = str;
        m2.j("MicroMsg.Music.NetSceneGetShakeMusicUrl", "request music url:%s", str);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f227636d = u0Var;
        return dispatch(sVar, this.f227637e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 769;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.Music.NetSceneGetShakeMusicUrl", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 != 0 || i18 != 0) {
            this.f227636d.onSceneEnd(i17, i18, str, this);
            return;
        }
        he3 he3Var = (he3) this.f227637e.f66621b.f66604a;
        this.f227636d.onSceneEnd(i17, i18, str, this);
        if (he3Var == null) {
            m2.e("MicroMsg.Music.NetSceneGetShakeMusicUrl", "response is null", null);
            return;
        }
        String str2 = he3Var.f400747d;
        this.f227638f = str2;
        m2.j("MicroMsg.Music.NetSceneGetShakeMusicUrl", "tempPlayUrl:%s", str2);
    }
}
