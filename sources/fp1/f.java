package fp1;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.fu;
import wq4.gu;

/* loaded from: classes8.dex */
public class f extends c {

    /* renamed from: m, reason: collision with root package name */
    public final o f232570m;

    /* renamed from: n, reason: collision with root package name */
    public gu f232571n;

    /* renamed from: o, reason: collision with root package name */
    public u0 f232572o;

    public f(String str, String str2, String str3, int i16, String str4, String str5) {
        l lVar = new l();
        lVar.f66574a = new fu();
        lVar.f66575b = new gu();
        lVar.f66577d = 1960;
        lVar.f66576c = "/cgi-bin/mmpay-bin/rewardqrcodepaycheck";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 2;
        o oVarA = lVar.a();
        this.f232570m = oVarA;
        fu fuVar = (fu) oVarA.f66620a.f66594a;
        fuVar.f399376d = str;
        fuVar.f399377e = str2;
        fuVar.f399378f = str3;
        fuVar.f399379g = i16;
        fuVar.f399380h = str4;
        fuVar.f399381i = str5;
        m2.j("MicroMsg.NetSceneQrRewardPayCheck", "rewardid: %s, amt: %s", str2, Integer.valueOf(i16));
    }

    @Override // fp1.c
    public void L(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneQrRewardPayCheck", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        gu guVar = (gu) ((o) v0Var).f66621b.f66604a;
        this.f232571n = guVar;
        m2.j("MicroMsg.NetSceneQrRewardPayCheck", "retcode: %s, retmsg: %s", Integer.valueOf(guVar.f400295d), this.f232571n.f400296e);
        if (!this.f232563h && this.f232571n.f400295d != 0) {
            this.f232564i = true;
        }
        u0 u0Var = this.f232572o;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f232572o = u0Var;
        return dispatch(sVar, this.f232570m, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1960;
    }
}
