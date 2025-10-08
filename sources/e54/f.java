package e54;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes.dex */
public final class f implements u0 {
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var instanceof t54.j) {
            s1 s1VarD = j1.d();
            ((t54.j) n1Var).getClass();
            s1VarD.s(4099, this);
            if (i16 == 0 && i17 == 0) {
                m2.j("MicroMsg.TextStatus.SquareItemConvert", "onSceneEnd NetSceneTextStatusLike ok", null);
            }
        }
    }
}
