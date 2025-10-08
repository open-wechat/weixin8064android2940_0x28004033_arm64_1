package sm4;

import bv4.n0;
import com.tencent.mm.autogen.events.OnSoterInitializedEvent;
import com.tencent.mm.plugin.wxpay.g;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import dl.cn;
import dq2.h;
import dq2.o;
import dq2.x;
import rg0.j1;
import tm4.i;
import vn.v1;

/* loaded from: classes10.dex */
public class e extends n {
    public e() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        g gVar = (g) n0.c(g.class);
        gVar.getClass();
        cn cnVar = ((OnSoterInitializedEvent) iEvent).f51929g;
        int i16 = cnVar.f212504a;
        if (i16 != 0 && v1.f384940h.f384922a) {
            i.f365905a.a("5", "1", String.valueOf(i16), cnVar.f212505b);
        }
        o xVar = new x();
        if (xVar.q9()) {
            xVar.prepare();
        } else {
            xVar = new dq2.n();
            if (xVar.q9()) {
                xVar.prepare();
            } else {
                xVar = new h();
            }
        }
        j1.q(o.class, xVar);
        gVar.f178354e = true;
        return false;
    }
}
