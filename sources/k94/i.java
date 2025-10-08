package k94;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import wq4.i20;
import wq4.j20;
import wq4.k20;

/* loaded from: classes4.dex */
public class i extends n1 implements l0 {

    /* renamed from: d */
    public long f287861d;

    /* renamed from: e */
    public u0 f287862e;

    /* renamed from: f */
    public o f287863f;

    /* renamed from: g */
    public List f287864g;

    /* renamed from: h */
    public List f287865h;

    /* renamed from: i */
    public int f287866i;

    public i(i iVar) {
        this.f287866i = 0;
        m2.j("MicroMsg.TopStory.NetSceneTopStorySetBlockList", "copy NetSceneTopStorySetBlockList", Integer.valueOf(iVar.f287864g.size()), Integer.valueOf(iVar.f287865h.size()));
        this.f287866i = iVar.f287866i;
        K(iVar.f287864g, iVar.f287865h);
    }

    public final void K(List list, List list2) {
        this.f287861d = System.currentTimeMillis();
        this.f287864g = list;
        this.f287865h = list2;
        l lVar = new l();
        lVar.f66577d = 2859;
        lVar.f66576c = "/cgi-bin/mmsearch-bin/colikeblock";
        lVar.f66574a = new i20();
        lVar.f66575b = new k20();
        o oVarA = lVar.a();
        this.f287863f = oVarA;
        i20 i20Var = (i20) oVarA.f66620a.f66594a;
        for (int i16 = 0; i16 < list.size(); i16++) {
            j20 j20Var = new j20();
            j20Var.f402046d = ((Integer) list2.get(i16)).intValue();
            j20Var.f402047e = (String) list.get(i16);
            i20Var.f401262d.add(j20Var);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f287862e = u0Var;
        return dispatch(sVar, this.f287863f, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2859;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.TopStory.NetSceneTopStorySetBlockList", "netId %d | errType %d | errCode %d | errMsg %s useTime %d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str, Long.valueOf(System.currentTimeMillis() - this.f287861d));
        this.f287862e.onSceneEnd(i17, i18, str, this);
    }

    public i(List list, List list2) {
        this.f287866i = 0;
        m2.j("MicroMsg.TopStory.NetSceneTopStorySetBlockList", "create NetSceneTopStorySetBlockList, users size:%s, type size:%s", Integer.valueOf(list.size()), Integer.valueOf(list2.size()));
        K(list, list2);
    }
}
