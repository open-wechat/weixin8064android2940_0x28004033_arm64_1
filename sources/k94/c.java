package k94;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.h43;
import wq4.i43;

/* loaded from: classes4.dex */
public class c extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f287845d;

    /* renamed from: e, reason: collision with root package name */
    public final o f287846e;

    /* renamed from: f, reason: collision with root package name */
    public final long f287847f = System.currentTimeMillis();

    public c(int i16, long j16, int i17) {
        l lVar = new l();
        lVar.f66577d = 2748;
        lVar.f66576c = "/cgi-bin/mmsearch-bin/getcolikeblocklist";
        lVar.f66574a = new h43();
        lVar.f66575b = new i43();
        o oVarA = lVar.a();
        this.f287846e = oVarA;
        h43 h43Var = (h43) oVarA.f66620a.f66594a;
        h43Var.f400510d = i16;
        h43Var.f400512f = j16;
        h43Var.f400511e = i17;
        m2.j("MicroMsg.TopStory.NetSceneTopStoryGetBlockList", "request NetSceneTopStoryGetBlockList: %d %d %d", Integer.valueOf(i16), Long.valueOf(j16), Integer.valueOf(i17));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f287845d = u0Var;
        return dispatch(sVar, this.f287846e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2748;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.TopStory.NetSceneTopStoryGetBlockList", "netId %d | errType %d | errCode %d | errMsg %s useTime %d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str, Long.valueOf(System.currentTimeMillis() - this.f287847f));
        this.f287845d.onSceneEnd(i17, i18, str, this);
    }
}
