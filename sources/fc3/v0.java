package fc3;

import com.tencent.mm.autogen.events.ForwardChattingReportEndEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.storage.i8;
import dl.ae;

/* loaded from: classes9.dex */
public final class v0 extends com.tencent.mm.sdk.event.n {
    public v0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ForwardChattingReportEndEvent event = (ForwardChattingReportEndEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        sn0.f0 f0Var = sn0.g0.U0;
        ae aeVar = event.f51693g;
        i8 i8VarN = f0Var.n(aeVar.f212310g, aeVar.f212306c);
        if (i8VarN == null || aeVar.f212305b != 51) {
            return false;
        }
        i8VarN.j();
        return false;
    }
}
