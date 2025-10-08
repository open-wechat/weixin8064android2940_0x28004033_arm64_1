package xc4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;

/* loaded from: classes8.dex */
public class m implements u0 {

    /* renamed from: d */
    public final /* synthetic */ n f422428d;

    public m(n nVar) {
        this.f422428d = nVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        n1Var.getType();
        n nVar = this.f422428d;
        if (i16 == 0 && i17 == 0) {
            o oVar = nVar.f422430e;
            oVar.doScene(oVar.dispatcher(), nVar.f422430e.f422431d);
        } else {
            o oVar2 = nVar.f422430e;
            oVar2.f422431d.onSceneEnd(i16, i17, "", oVar2);
        }
    }
}
