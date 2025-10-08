package n50;

import bv4.n0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import f73.g2;
import rd5.t0;
import rg0.j1;

/* loaded from: classes7.dex */
public class l extends n {
    public l() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        if (!j1.a()) {
            return false;
        }
        int i16 = g2.D;
        g2 g2Var = (g2) n0.c(g2.class);
        g2Var.f226421y.b();
        ((t0) t0.f344539d).j(g2Var.f226421y, 3000L);
        return false;
    }
}
