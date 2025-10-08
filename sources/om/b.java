package om;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.g7;
import ht4.y0;
import r53.i3;
import rd5.t0;
import rg0.j1;

/* loaded from: classes.dex */
public class b implements g7 {
    @Override // com.tencent.mm.storage.g7
    public void g(int i16, y0 y0Var, Object obj) {
        if (obj != null && (obj instanceof String) && i16 == 2 && y0Var == ((u1) ((i3) j1.s(i3.class))).fa()) {
            String str = (String) obj;
            if (d3.A4(str)) {
                ((t0) t0.f344539d).g(new a(this, str));
            }
        }
    }
}
