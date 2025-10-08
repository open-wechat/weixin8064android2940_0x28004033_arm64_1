package t74;

import bv4.n0;
import com.tencent.mm.autogen.events.FinderRedDotEraseEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.wc;
import pa0.a4;
import vj.f9;
import wq4.kr2;
import wq4.lk2;

/* loaded from: classes9.dex */
public final class d0 extends com.tencent.mm.sdk.event.n {
    public d0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        FinderRedDotEraseEvent event = (FinderRedDotEraseEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        wc wcVar = event.f51663g;
        int i16 = wcVar.f214462a.field_ctrType;
        if (i16 < 600000 || i16 >= 699999) {
            return false;
        }
        m2.j("MicroMsg.TingRedDotEraseEventListener", "handleTingRedDotEraseEvent", null);
        f9 f9Var = (f9) n0.c(f9.class);
        lk2 lk2Var = wcVar.f214462a.field_ctrInfo;
        kr2 kr2Var = wcVar.f214463b;
        ((a4) f9Var).getClass();
        if (lk2Var == null) {
            w84.c cVar = w84.c.f389853a;
            return false;
        }
        if (!w84.c.f389853a.c(kr2Var != null ? kr2Var.f403377i : null)) {
            return false;
        }
        w84.c.d("red_dot_erase", w84.c.b(lk2Var, kr2Var, null, 4, null));
        return false;
    }
}
