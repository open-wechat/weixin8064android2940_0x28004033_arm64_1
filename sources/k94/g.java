package k94;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.h20;
import wq4.l20;
import wq4.m20;

/* loaded from: classes8.dex */
public class g extends n1 implements l0 {

    /* renamed from: d */
    public u0 f287855d;

    /* renamed from: e */
    public final o f287856e;

    /* renamed from: f */
    public final long f287857f;

    public g(long j16, String str, String str2, String str3, gl.l0 l0Var, String str4) {
        m2.j("MicroMsg.TopStory.NetSceneTopStoryPostHaokan", "Create NetSceneTopStoryPostVideo ts:%s, extInfo:%s, comment:%s, requestId:%s, appVersion:%s", Long.valueOf(j16), str, str2, str3, str4);
        this.f287857f = System.currentTimeMillis();
        l lVar = new l();
        lVar.f66577d = 2534;
        lVar.f66576c = "/cgi-bin/mmsearch-bin/colikepost";
        lVar.f66574a = new l20();
        lVar.f66575b = new m20();
        o oVarA = lVar.a();
        this.f287856e = oVarA;
        l20 l20Var = (l20) oVarA.f66620a.f66594a;
        l20Var.f403679d = j16;
        l20Var.f403680e = str;
        l20Var.f403681f = str2;
        l20Var.f403682g = str3;
        h20 h20Var = new h20();
        l20Var.f403683h = h20Var;
        h20Var.f400476e = l0Var.field_appName;
        h20Var.f400475d = l0Var.field_appId;
        h20Var.f400477f = str4;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f287855d = u0Var;
        return dispatch(sVar, this.f287856e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2534;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.TopStory.NetSceneTopStoryPostHaokan", "netId %d | errType %d | errCode %d | errMsg %s useTime %d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str, Long.valueOf(System.currentTimeMillis() - this.f287857f));
        this.f287855d.onSceneEnd(i17, i18, str, this);
    }
}
