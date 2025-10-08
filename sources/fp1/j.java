package fp1;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.wu;
import wq4.xu;

/* loaded from: classes8.dex */
public class j extends c {

    /* renamed from: m, reason: collision with root package name */
    public final o f232582m;

    /* renamed from: n, reason: collision with root package name */
    public xu f232583n;

    /* renamed from: o, reason: collision with root package name */
    public u0 f232584o;

    /* renamed from: p, reason: collision with root package name */
    public final String f232585p;

    public j(String str) {
        l lVar = new l();
        lVar.f66574a = new wu();
        lVar.f66575b = new xu();
        lVar.f66577d = 1649;
        lVar.f66576c = "/cgi-bin/mmpay-bin/setrewardqrcodephotoword";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 2;
        o oVarA = lVar.a();
        this.f232582m = oVarA;
        ((wu) oVarA.f66620a.f66594a).f413722d = str;
        this.f232585p = str;
        if (str.length() >= 1 && str.length() <= 3) {
            g0.INSTANCE.idkeyStat(724L, 0L, 1L, false);
        } else if (str.length() > 3) {
            g0.INSTANCE.idkeyStat(724L, 1L, 1L, false);
        }
    }

    @Override // fp1.c
    public void L(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneQrRewardSetPhotoWord", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        xu xuVar = (xu) ((o) v0Var).f66621b.f66604a;
        this.f232583n = xuVar;
        m2.j("MicroMsg.NetSceneQrRewardSetPhotoWord", "retcode: %s, retmsg: %s", Integer.valueOf(xuVar.f414638d), this.f232583n.f414639e);
        if (!this.f232563h && this.f232583n.f414638d != 0) {
            this.f232564i = true;
        }
        u0 u0Var = this.f232584o;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f232584o = u0Var;
        return dispatch(sVar, this.f232582m, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1649;
    }
}
