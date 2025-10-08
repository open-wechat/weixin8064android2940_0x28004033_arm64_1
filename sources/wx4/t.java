package wx4;

import com.tencent.mm.autogen.events.DeleteMsgEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.z3;

/* loaded from: classes7.dex */
public final class t extends com.tencent.mm.sdk.event.n {
    public t() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        DeleteMsgEvent event = (DeleteMsgEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        z3 z3Var = event.f51433g;
        long j16 = z3Var.f214698a;
        String str = z3Var.f214700c;
        r rVar = r.f418064d;
        kotlin.jvm.internal.o.d(str);
        rVar.b(j16, str);
        return true;
    }
}
