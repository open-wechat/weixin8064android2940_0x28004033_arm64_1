package fp1;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.ou;
import wq4.pu;

/* loaded from: classes10.dex */
public class g extends c {

    /* renamed from: m */
    public final o f232573m;

    /* renamed from: n */
    public pu f232574n;

    /* renamed from: o */
    public u0 f232575o;

    public g(int i16, int i17, String str, String str2, String str3, int i18, String str4, String str5, String str6, String str7, String str8, int i19) {
        l lVar = new l();
        lVar.f66574a = new ou();
        lVar.f66575b = new pu();
        lVar.f66577d = 1336;
        lVar.f66576c = "/cgi-bin/mmpay-bin/rewardqrcodeplaceorder";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 2;
        o oVarA = lVar.a();
        this.f232573m = oVarA;
        ou ouVar = (ou) oVarA.f66620a.f66594a;
        ouVar.f406795e = i16;
        ouVar.f406798h = i17;
        ouVar.f406794d = str;
        ouVar.f406796f = str2;
        ouVar.f406797g = str3;
        ouVar.f406799i = i18;
        ouVar.f406800m = str4;
        ouVar.f406801n = str5;
        ouVar.f406802o = str6;
        ouVar.f406803p = str7;
        ouVar.f406804q = str8;
        ouVar.f406805r = i19;
    }

    @Override // fp1.c
    public void L(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneQrRewardPlaceOrder", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        pu puVar = (pu) ((o) v0Var).f66621b.f66604a;
        this.f232574n = puVar;
        m2.j("MicroMsg.NetSceneQrRewardPlaceOrder", "retcode: %s, retmsg: %s", Integer.valueOf(puVar.f407637d), this.f232574n.f407638e);
        if (!this.f232563h && this.f232574n.f407637d != 0) {
            this.f232564i = true;
        }
        u0 u0Var = this.f232575o;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f232575o = u0Var;
        return dispatch(sVar, this.f232573m, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1336;
    }
}
