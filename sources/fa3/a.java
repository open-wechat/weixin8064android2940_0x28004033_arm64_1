package fa3;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.sy;
import wq4.ty;

/* loaded from: classes9.dex */
public class a extends n1 implements l0 {

    /* renamed from: d */
    public u0 f227627d;

    /* renamed from: e */
    public final o f227628e;

    /* renamed from: f */
    public final sy f227629f;

    public a(int i16, ia3.a aVar) {
        l lVar = new l();
        lVar.f66577d = 940;
        lVar.f66576c = "/cgi-bin/micromsg-bin/checkmusic";
        lVar.f66574a = new sy();
        lVar.f66575b = new ty();
        o oVarA = lVar.a();
        this.f227628e = oVarA;
        sy syVar = (sy) oVarA.f66620a.f66594a;
        this.f227629f = syVar;
        syVar.f410287o = i16;
        syVar.f410286n = aVar.field_appId;
        syVar.f410281f = aVar.field_songAlbumUrl;
        syVar.f410282g = aVar.field_songHAlbumUrl;
        syVar.f410284i = aVar.field_songWifiUrl;
        syVar.f410285m = aVar.field_songWapLinkUrl;
        syVar.f410283h = aVar.field_songWebUrl;
        syVar.f410280e = aVar.field_songName;
        syVar.f410279d = aVar.field_musicId;
        syVar.f410290r = aVar.field_songSinger;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f227627d = u0Var;
        return dispatch(sVar, this.f227628e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 940;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.Music.NetSceneCheckMusic", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f227627d.onSceneEnd(i17, i18, str, this);
    }
}
