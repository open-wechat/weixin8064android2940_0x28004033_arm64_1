package d45;

import bv4.n0;
import com.tencent.mm.autogen.events.ReportForwardCdnEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.storage.i8;
import dl.br;

/* loaded from: classes7.dex */
public final class r extends com.tencent.mm.sdk.event.n {
    public r() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        i8 i8Var;
        ReportForwardCdnEvent event = (ReportForwardCdnEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        br brVar = event.f52032g;
        if (brVar == null || (i8Var = brVar.f212436a) == null) {
            return false;
        }
        y yVar = y.f208167d;
        String strV0 = i8Var.V0();
        kotlin.jvm.internal.o.f(strV0, "getTalker(...)");
        yVar.d(strV0, i8Var.getMsgId());
        ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).sb("page_out", new q(i8Var));
        return false;
    }
}
