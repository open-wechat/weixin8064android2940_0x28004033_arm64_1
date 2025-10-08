package d45;

import bv4.n0;
import com.tencent.mm.autogen.events.UpdateForwardMsgIdEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.uz;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class c0 extends com.tencent.mm.sdk.event.n {
    public c0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        boolean zContains;
        UpdateForwardMsgIdEvent event = (UpdateForwardMsgIdEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        uz uzVar = event.f52257g;
        if (uzVar == null || uzVar.f214305b != 0) {
            return false;
        }
        y yVar = y.f208167d;
        String talker = uzVar.f214306c;
        kotlin.jvm.internal.o.f(talker, "talker");
        long j16 = uzVar.f214304a;
        yVar.getClass();
        synchronized (yVar.f233191c) {
            zContains = ((ArrayList) yVar.f233191c).contains(Long.valueOf(j16));
        }
        if (zContains || !y.f208168e) {
            return false;
        }
        m2.j("MicroMsg.ForwardChattingReporter", "forward msg insert receiver db", null);
        yVar.d(talker, j16);
        ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).sb("page_out", new x(j16, talker));
        return false;
    }
}
