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
import wq4.ar5;
import wq4.br5;
import wq4.nh5;
import wq4.yf5;

/* loaded from: classes9.dex */
public class k extends j {

    /* renamed from: f, reason: collision with root package name */
    public u0 f282267f;

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f282268g;

    public k(byte[] bArr, int i16, long j16, int i17, boolean z16, int i18) {
        float f16;
        float fK;
        super(bArr, i16, j16, i17, z16, i18);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ar5();
        lVar.f66575b = new br5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/shakemusic";
        lVar.f66577d = 367;
        lVar.f66578e = 177;
        lVar.f66579f = 1000000177;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f282268g = oVarA;
        ar5 ar5Var = (ar5) oVarA.f66620a.f66594a;
        nh5 nh5Var = new nh5();
        nh5Var.d(bArr);
        ar5Var.f395045d = nh5Var;
        ar5Var.f395046e = i17;
        ar5Var.f395047f = z16 ? 1 : 0;
        ar5Var.f395048g = i16;
        ar5Var.f395049h = v2.a(a3.f181960a) ? 1 : 2;
        ar5Var.f395050i = i18;
        int iD1 = 0;
        float fK2 = 0.0f;
        try {
            fK = x8.K((String) n8.b().q().m(y2.USERINFO_SHAKE_TV_LATITUDE_STRING, null), 0.0f);
            try {
                fK2 = x8.K((String) n8.b().q().m(y2.USERINFO_SHAKE_TV_LONGTITUDE_STRING, null), 0.0f);
                iD1 = x8.D1((String) n8.b().q().m(y2.USERINFO_SHAKE_TV_ACCURACY_STRING, null), 0);
            } catch (Exception unused) {
                f16 = fK2;
                fK2 = fK;
                float f17 = f16;
                fK = fK2;
                fK2 = f17;
                ar5Var.f395052n = fK;
                ar5Var.f395051m = fK2;
                ar5Var.f395053o = 1 ^ (iv0.q.a() ? 1 : 0);
                ar5Var.f395054p = iv0.q.b() ? 1 : 0;
                ((i50.u) ((j50.x) n0.c(j50.x.class))).aa(TXLiveConstants.PLAY_EVT_VOD_LOADING_END, ar5Var.f395051m, ar5Var.f395052n, iD1);
            }
        } catch (Exception unused2) {
            f16 = 0.0f;
        }
        ar5Var.f395052n = fK;
        ar5Var.f395051m = fK2;
        ar5Var.f395053o = 1 ^ (iv0.q.a() ? 1 : 0);
        ar5Var.f395054p = iv0.q.b() ? 1 : 0;
        ((i50.u) ((j50.x) n0.c(j50.x.class))).aa(TXLiveConstants.PLAY_EVT_VOD_LOADING_END, ar5Var.f395051m, ar5Var.f395052n, iD1);
    }

    @Override // jq3.j
    public yf5 K() {
        return (br5) this.f282268g.f66621b.f66604a;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        com.tencent.mm.modelbase.o oVar = this.f282268g;
        ar5 ar5Var = (ar5) oVar.f66620a.f66594a;
        int i16 = ar5Var.f395046e;
        int i17 = ar5Var.f395045d.f405658d;
        this.f282267f = u0Var;
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 367;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        com.tencent.mm.modelbase.o oVar = this.f282268g;
        ar5 ar5Var = (ar5) oVar.f66620a.f66594a;
        br5 br5Var = (br5) oVar.f66621b.f66604a;
        int i19 = ar5Var.f395046e;
        int i26 = br5Var.f395876d;
        if (i17 == 0 && i18 == 0 && br5Var.f395876d == 1) {
            this.f282265d = true;
        }
        this.f282267f.onSceneEnd(i17, i18, str, this);
    }
}
