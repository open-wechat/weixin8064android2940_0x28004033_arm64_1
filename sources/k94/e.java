package k94;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.List;
import wq4.a95;
import wq4.ja6;
import wq4.q50;
import wq4.z85;

/* loaded from: classes4.dex */
public class e extends n1 implements l0 {

    /* renamed from: d */
    public u0 f287850d;

    /* renamed from: e */
    public final o f287851e;

    public e(ja6 ja6Var, List list) {
        m2.j("MicroMsg.TopStory.NetSceneTopStoryGetVideoUrl", "Create NetSceneTopStoryGetVideoUrl Video", null);
        l lVar = new l();
        lVar.f66577d = 2579;
        lVar.f66576c = "/cgi-bin/mmsearch-bin/recommendgetvideourl";
        lVar.f66574a = new z85();
        lVar.f66575b = new a95();
        o oVarA = lVar.a();
        this.f287851e = oVarA;
        z85 z85Var = (z85) oVarA.f66620a.f66594a;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            q50 q50Var = new q50();
            q50Var.f408040d = str;
            z85Var.f415847d.add(q50Var);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f287850d = u0Var;
        return dispatch(sVar, this.f287851e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2579;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.TopStory.NetSceneTopStoryGetVideoUrl", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f287850d.onSceneEnd(i17, i18, str, this);
    }
}
