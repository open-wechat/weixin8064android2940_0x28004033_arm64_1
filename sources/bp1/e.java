package bp1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes4.dex */
public class e implements u0 {
    public e(f fVar) {
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        j1.i();
        j1.n().f345592b.s(304, this);
        if (i16 == 0 && i17 == 0) {
            return;
        }
        m2.j("MicroMsg.SubCoreCollect", "set sound fail!", null);
    }
}
