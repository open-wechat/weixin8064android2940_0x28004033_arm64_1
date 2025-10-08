package fa3;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import iv0.q;
import wq4.jc3;
import wq4.kc3;
import yy0.j1;

/* loaded from: classes4.dex */
public class b extends n1 implements l0 {

    /* renamed from: d */
    public u0 f227630d;

    /* renamed from: e */
    public final o f227631e;

    /* renamed from: f */
    public kc3 f227632f;

    /* renamed from: g */
    public final ia3.a f227633g;

    /* renamed from: h */
    public final boolean f227634h;

    /* renamed from: i */
    public final boolean f227635i;

    public b(ia3.a aVar, boolean z16, boolean z17) {
        this.f227633g = aVar;
        this.f227634h = z16;
        this.f227635i = z17;
        l lVar = new l();
        lVar.f66574a = new jc3();
        lVar.f66575b = new kc3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getqqmusiclyric";
        lVar.f66577d = 520;
        o oVarA = lVar.a();
        this.f227631e = oVarA;
        jc3 jc3Var = (jc3) oVarA.f66620a.f66594a;
        jc3Var.f402260d = aVar.field_songId;
        String str = aVar.field_songWebUrl;
        if (str != null) {
            jc3Var.f402261e = j1.a(str.getBytes());
        }
        String str2 = aVar.field_songMId;
        if (str2 != null) {
            jc3Var.f402264h = j1.a(str2.getBytes());
        }
        jc3Var.f402262f = !q.a() ? 1 : 0;
        jc3Var.f402263g = q.b() ? 1 : 0;
        m2.j("MicroMsg.Music.NetSceneGetQQMusicLyric", "songId=%d, url=%s IsOutsideGFW=%d ShakeMusicGlobalSwitch=%d", Integer.valueOf(aVar.field_songId), aVar.field_songWebUrl, Integer.valueOf(jc3Var.f402262f), Integer.valueOf(jc3Var.f402263g));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f227630d = u0Var;
        return dispatch(sVar, this.f227631e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 520;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.Music.NetSceneGetQQMusicLyric", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 != 0 || i18 != 0) {
            this.f227630d.onSceneEnd(i17, i18, str, this);
        } else {
            this.f227632f = (kc3) this.f227631e.f66621b.f66604a;
            this.f227630d.onSceneEnd(i17, i18, str, this);
        }
    }
}
