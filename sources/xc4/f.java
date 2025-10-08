package xc4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;

/* loaded from: classes4.dex */
public class f implements u0 {

    /* renamed from: d */
    public final /* synthetic */ g f422402d;

    public f(g gVar) {
        this.f422402d = gVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        n1Var.getType();
        g gVar = this.f422402d;
        if (i16 == 0 && i17 == 0) {
            h hVar = gVar.f422407e;
            hVar.doScene(hVar.dispatcher(), gVar.f422407e.f422408d);
        } else {
            h hVar2 = gVar.f422407e;
            hVar2.f422408d.onSceneEnd(i16, i17, "", hVar2);
        }
    }
}
