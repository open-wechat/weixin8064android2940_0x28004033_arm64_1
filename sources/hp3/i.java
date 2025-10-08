package hp3;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.d3;
import ht4.x0;
import ht4.y0;
import r53.i3;
import rg0.j1;

/* loaded from: classes4.dex */
public class i implements x0 {
    public i(j jVar) {
    }

    @Override // ht4.x0
    public void g(int i16, y0 y0Var, Object obj) {
        String str;
        d3 d3VarL;
        if (i16 != 2 || (d3VarL = ((u1) ((i3) j1.s(i3.class))).fa().L((str = (String) obj))) == null || d3VarL.u2()) {
            return;
        }
        if (!((2 & d3VarL.getType()) != 0) || d3VarL.t2()) {
            return;
        }
        j1.e().k(new h(this, str), 5000L);
    }
}
