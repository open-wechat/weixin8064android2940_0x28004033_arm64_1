package d11;

import com.tencent.mm.autogen.events.DeleteMsgEvent;
import com.tencent.mm.plugin.announcement.w;
import com.tencent.mm.sdk.event.IEvent;
import dl.z3;
import p53.o1;
import v55.s0;
import v55.t;

/* loaded from: classes7.dex */
public class m extends com.tencent.mm.sdk.event.n {
    public m() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        z3 z3Var = ((DeleteMsgEvent) iEvent).f51433g;
        if (z3Var.f214701d == 1107296305) {
            w.aa(z3Var.f214698a);
        }
        o1.f324448a.k(z3Var.f214700c, z3Var.f214698a);
        v55.p pVarB = v55.p.b(z3Var.f214700c, z3Var.f214698a, z3Var.f214699b, 0L, "", s0.b(z3Var.f214701d, null), v55.w.f378984i);
        if (pVarB.c() == 0) {
            t tVar = t.f378974a;
            tVar.c(v55.q.d(pVarB, false), true);
            tVar.c(v55.q.a(pVarB, false), true);
        }
        return false;
    }
}
