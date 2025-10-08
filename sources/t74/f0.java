package t74;

import bv4.n0;
import com.tencent.mm.autogen.events.FinderRedDotExpirationEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.xc;
import java.util.Objects;
import pa0.a4;
import vj.f9;
import wq4.lk2;

/* loaded from: classes9.dex */
public final class f0 extends com.tencent.mm.sdk.event.n {
    public f0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        FinderRedDotExpirationEvent event = (FinderRedDotExpirationEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        xc xcVar = event.f51664g;
        int i16 = xcVar.f214571a.field_ctrType;
        if (i16 < 600000 || i16 >= 699999) {
            return false;
        }
        m2.j("MicroMsg.TingRedDotExpiredEventListener", "handleTingRedDotExpiredEvent", null);
        f9 f9Var = (f9) n0.c(f9.class);
        lk2 lk2Var = xcVar.f214571a.field_ctrInfo;
        ((a4) f9Var).getClass();
        w84.c cVar = w84.c.f389853a;
        Objects.toString(lk2Var);
        if (lk2Var == null || !w84.c.f389853a.c(null)) {
            return false;
        }
        w84.c.d("red_dot_expired", w84.c.b(lk2Var, null, null, 4, null));
        return false;
    }
}
