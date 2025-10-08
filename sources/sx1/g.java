package sx1;

import com.tencent.mm.autogen.events.EnterFinderHomeTaskTypeEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.m2;
import dl.x4;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class g extends n {
    public g() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        EnterFinderHomeTaskTypeEvent event = (EnterFinderHomeTaskTypeEvent) iEvent;
        o.g(event, "event");
        x4 x4Var = event.f51457g;
        if (x4Var == null) {
            return false;
        }
        ay1.c cVarG = ay1.c.g();
        int i16 = x4Var.f214551b;
        int i17 = x4Var.f214552c;
        cVarG.f10301g = i16;
        cVarG.f10302h = i17;
        m2.j("MicroMsg.IEnterFinderTaskTypeListener", "enterPage " + x4Var.f214550a + ", " + x4Var.f214551b + ' ' + x4Var.f214552c, null);
        return false;
    }
}
