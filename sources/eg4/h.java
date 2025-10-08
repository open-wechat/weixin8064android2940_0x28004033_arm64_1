package eg4;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.d1;
import wq4.uy2;
import wq4.vy2;

/* loaded from: classes4.dex */
public class h extends d1 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f221203d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f221204e;

    /* renamed from: f, reason: collision with root package name */
    public String f221205f;

    /* renamed from: g, reason: collision with root package name */
    public String f221206g;

    public h(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i16, int i17, String str9) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new uy2();
        lVar.f66575b = new vy2();
        lVar.f66576c = "/cgi-bin/mmpay-bin/genmallprepay";
        lVar.f66577d = 2755;
        lVar.f66578e = 189;
        lVar.f66579f = 1000000189;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f221204e = oVarA;
        uy2 uy2Var = (uy2) oVarA.f66620a.f66594a;
        uy2Var.f412082d = str;
        uy2Var.f412085g = str4;
        uy2Var.f412083e = str3;
        uy2Var.f412086h = str5;
        uy2Var.f412087i = str2;
        uy2Var.f412084f = str6;
        uy2Var.f412088m = str7;
        uy2Var.f412089n = str8;
        uy2Var.f412090o = i16;
        uy2Var.f412091p = str9;
        if (i17 > 0) {
            uy2Var.f412092q = i17;
        }
        String.format("appid:%s,packageExt:%s,nonceStr:%s,paySignature:%s,signtype:%s,timeStamp:%s,url:%s,bizUsername:%s,channel:%s,scene:%s", str, str4, str3, str5, str2, str6, str7, str8, Integer.valueOf(i16), Integer.valueOf(i17));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f221203d = u0Var;
        return dispatch(sVar, this.f221204e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2755;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        vy2 vy2Var = (vy2) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        m2.j("MicroMsg.NetSceneGenMallPrepay", "hy: errCode and errMsg in proto: errCode: %d, errMsg:%s", Integer.valueOf(vy2Var.f412963f), vy2Var.f412964g);
        if (i17 == 0 && i18 == 0) {
            this.f221205f = vy2Var.f412961d;
            this.f221206g = vy2Var.f412962e;
        }
        String str2 = vy2Var.f412964g;
        this.f221203d.onSceneEnd(i17, vy2Var.f412963f, str2, this);
    }
}
