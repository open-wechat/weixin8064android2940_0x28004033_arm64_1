package s03;

import android.os.Bundle;
import bv4.n0;
import iw1.d0;
import iw1.e0;

/* loaded from: classes.dex */
public class e implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_flutter_game_enable, 0);
        Bundle bundle = new Bundle();
        bundle.putBoolean("result", iSa == 1);
        if (rVar != null) {
            rVar.a(bundle);
        }
    }
}
