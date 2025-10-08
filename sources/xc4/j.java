package xc4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;

/* loaded from: classes4.dex */
public class j implements u0 {

    /* renamed from: d */
    public final /* synthetic */ k f422421d;

    public j(k kVar) {
        this.f422421d = kVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        n1Var.getType();
        k kVar = this.f422421d;
        if (i16 == 0 && i17 == 0) {
            l lVar = kVar.f422423e;
            lVar.doScene(lVar.dispatcher(), kVar.f422423e.f422424d);
        } else {
            l lVar2 = kVar.f422423e;
            lVar2.f422424d.onSceneEnd(i16, i17, "", lVar2);
        }
    }
}
