package fp1;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.uu;
import wq4.vu;

/* loaded from: classes10.dex */
public class h extends c {

    /* renamed from: m */
    public final o f232576m;

    /* renamed from: n */
    public vu f232577n;

    /* renamed from: o */
    public u0 f232578o;

    public h(String str, int i16, String str2) {
        l lVar = new l();
        lVar.f66574a = new uu();
        lVar.f66575b = new vu();
        lVar.f66577d = 1516;
        lVar.f66576c = "/cgi-bin/mmpay-bin/scanrewardqrcode";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 2;
        o oVarA = lVar.a();
        this.f232576m = oVarA;
        uu uuVar = (uu) oVarA.f66620a.f66594a;
        uuVar.f411954d = str;
        uuVar.f411955e = i16;
        uuVar.f411956f = str2;
    }

    @Override // fp1.c
    public boolean K() {
        return false;
    }

    @Override // fp1.c
    public void L(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneQrRewardScanCode", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        vu vuVar = (vu) ((o) v0Var).f66621b.f66604a;
        this.f232577n = vuVar;
        m2.j("MicroMsg.NetSceneQrRewardScanCode", "retcode: %s, retmsg: %s", Integer.valueOf(vuVar.f412844d), this.f232577n.f412845e);
        if (!this.f232563h && this.f232577n.f412844d != 0) {
            this.f232564i = true;
        }
        u0 u0Var = this.f232578o;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f232578o = u0Var;
        return dispatch(sVar, this.f232576m, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1516;
    }
}
