package rn0;

import com.tencent.mm.autogen.events.AppMsgInsertEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public final class n1 extends com.tencent.mm.sdk.event.n {
    public n1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        AppMsgInsertEvent event = (AppMsgInsertEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        i8 i8Var = event.f51334g.f212356a;
        if (i8Var == null) {
            return true;
        }
        if (i8Var.V0() == null || !d3.a4(i8Var.V0())) {
            m2.s("MicroMsg.AppMsgInsertEventListener", "doReportReceiveAppMsgFromNotifyMessage not from notifymessage and ignore", null);
            return true;
        }
        ((rd5.t0) rd5.t0.f344539d).b(new m1(this, i8Var), "ReportAppMsg");
        return true;
    }
}
