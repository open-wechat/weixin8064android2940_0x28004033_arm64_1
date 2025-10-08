package k94;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.fh3;
import wq4.gh3;
import xa0.y;

/* loaded from: classes.dex */
public class d extends n1 implements l0, y {

    /* renamed from: d */
    public u0 f287848d;

    /* renamed from: e */
    public final o f287849e;

    public d(String str) {
        l lVar = new l();
        lVar.f66577d = 2830;
        lVar.f66576c = "/cgi-bin/mmsearch-bin/getuserattrbyopenid";
        lVar.f66574a = new fh3();
        lVar.f66575b = new gh3();
        o oVarA = lVar.a();
        this.f287849e = oVarA;
        ((fh3) oVarA.f66620a.f66594a).f399085d = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f287848d = u0Var;
        return dispatch(sVar, this.f287849e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2830;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.TopStory.NetSceneTopStoryGetUsername", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f287848d.onSceneEnd(i17, i18, str, this);
    }
}
