package jq3;

import bv4.n0;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.network.v2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.rtmp.TXLiveConstants;
import nt0.n8;
import wq4.er5;
import wq4.fr5;
import wq4.nh5;
import wq4.yf5;

/* loaded from: classes8.dex */
public class m extends j {

    /* renamed from: f, reason: collision with root package name */
    public u0 f282271f;

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f282272g;

    public m(byte[] bArr, int i16, long j16, int i17, boolean z16, int i18) {
        float f16;
        float fK;
        super(bArr, i16, j16, i17, z16, i18);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new er5();
        lVar.f66575b = new fr5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/shaketv";
        lVar.f66577d = 408;
        int iD1 = 0;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f282272g = oVarA;
        er5 er5Var = (er5) oVarA.f66620a.f66594a;
        nh5 nh5Var = new nh5();
        nh5Var.d(bArr);
        er5Var.f398443d = nh5Var;
        er5Var.f398444e = i17;
        er5Var.f398445f = z16 ? 1 : 0;
        er5Var.f398446g = i16;
        er5Var.f398447h = v2.a(a3.f181960a) ? 1 : 2;
        er5Var.f398448i = i18;
        float fK2 = 0.0f;
        try {
            fK = x8.K((String) n8.b().q().m(y2.USERINFO_SHAKE_TV_LATITUDE_STRING, null), 0.0f);
        } catch (Exception unused) {
            f16 = 0.0f;
        }
        try {
            fK2 = x8.K((String) n8.b().q().m(y2.USERINFO_SHAKE_TV_LONGTITUDE_STRING, null), 0.0f);
            iD1 = x8.D1((String) n8.b().q().m(y2.USERINFO_SHAKE_TV_ACCURACY_STRING, null), 0);
        } catch (Exception unused2) {
            f16 = fK2;
            fK2 = fK;
            float f17 = f16;
            fK = fK2;
            fK2 = f17;
            er5Var.f398450n = fK;
            er5Var.f398449m = fK2;
            ((i50.u) ((j50.x) n0.c(j50.x.class))).aa(TXLiveConstants.PLAY_EVT_CHANGE_RESOLUTION, er5Var.f398449m, er5Var.f398450n, iD1);
        }
        er5Var.f398450n = fK;
        er5Var.f398449m = fK2;
        ((i50.u) ((j50.x) n0.c(j50.x.class))).aa(TXLiveConstants.PLAY_EVT_CHANGE_RESOLUTION, er5Var.f398449m, er5Var.f398450n, iD1);
    }

    @Override // jq3.j
    public yf5 K() {
        return (fr5) this.f282272g.f66621b.f66604a;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        com.tencent.mm.modelbase.o oVar = this.f282272g;
        er5 er5Var = (er5) oVar.f66620a.f66594a;
        int i16 = er5Var.f398444e;
        int i17 = er5Var.f398443d.f405658d;
        this.f282271f = u0Var;
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 408;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        com.tencent.mm.modelbase.o oVar = this.f282272g;
        er5 er5Var = (er5) oVar.f66620a.f66594a;
        fr5 fr5Var = (fr5) oVar.f66621b.f66604a;
        int i19 = er5Var.f398444e;
        int i26 = fr5Var.f399337d;
        if (i17 == 0 && i18 == 0 && fr5Var.f399337d == 1) {
            this.f282265d = true;
        }
        this.f282271f.onSceneEnd(i17, i18, str, this);
    }
}
