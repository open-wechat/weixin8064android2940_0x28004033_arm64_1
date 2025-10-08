package du1;

import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;

/* loaded from: classes10.dex */
public class c implements u0 {
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (i16 == 0 && i17 == 0) {
            e.f216061g = 0;
            e.f().c(50L, 50L);
        } else {
            e.f().d();
            ((com.tencent.mm.feature.emoji.b0) n0.c(com.tencent.mm.feature.emoji.b0.class)).sa().a("17", 3, e.f216061g, "");
            e.g();
        }
    }
}
