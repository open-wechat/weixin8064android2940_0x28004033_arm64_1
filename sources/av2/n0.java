package av2;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.d3;
import nt0.e2;
import r53.i3;
import rg0.j1;

/* loaded from: classes.dex */
public class n0 implements l44.d0 {
    @Override // l44.d0
    public void onDataChanged() {
        boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n("gh_25d9ac85a4bc", true);
        if (!zIsTeenMode || d3VarN == null) {
            return;
        }
        e2.j("gh_25d9ac85a4bc");
    }
}
