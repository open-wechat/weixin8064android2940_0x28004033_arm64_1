package ho1;

import com.tencent.mm.autogen.events.DeleteMsgEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.z3;

/* loaded from: classes7.dex */
public final class l2 extends com.tencent.mm.sdk.event.n {
    public l2() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        DeleteMsgEvent event = (DeleteMsgEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        z3 z3Var = event.f51433g;
        long j16 = z3Var.f214698a;
        String str = z3Var.f214700c;
        if (j16 > 0) {
            vl1.x.f384279a.p(j16);
        } else if (str != null) {
            n.a(new j2(str));
        } else {
            n.a(k2.f263690d);
        }
        j0 j0Var = k0.f263672p;
        vl1.x xVar = vl1.x.f384279a;
        vl1.x.f384289k = System.currentTimeMillis();
        return true;
    }
}
