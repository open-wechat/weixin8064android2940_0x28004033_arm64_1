package qu0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;

/* loaded from: classes7.dex */
public class c implements u0 {

    /* renamed from: d */
    public final /* synthetic */ d f340160d;

    public c(d dVar) {
        this.f340160d = dVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        n1Var.getType();
        d dVar = this.f340160d;
        if (i16 == 0 && i17 == 0) {
            g gVar = dVar.f340162e;
            gVar.doScene(gVar.dispatcher(), dVar.f340162e.f340167e);
        } else {
            g gVar2 = dVar.f340162e;
            gVar2.f340167e.onSceneEnd(i16, i17, "", gVar2);
        }
    }
}
