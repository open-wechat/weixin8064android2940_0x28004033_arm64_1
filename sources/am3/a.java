package am3;

import com.tencent.mm.autogen.events.ChattingUIStatusEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import nt0.g9;
import tl3.b0;

/* loaded from: classes7.dex */
public final class a extends n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ChattingUIStatusEvent event = (ChattingUIStatusEvent) iEvent;
        o.g(event, "event");
        b0 b0Var = b0.f365481a;
        boolean z16 = event.f51392g.f213378a;
        b0.f365482b = z16;
        if (z16) {
            return false;
        }
        Iterator it = ((ArrayList) b0.f365484d).iterator();
        while (it.hasNext()) {
            i8 i8Var = (i8) it.next();
            i8Var.t1(i8Var.F | 16384);
            g9.C(i8Var);
        }
        ((ArrayList) b0.f365484d).clear();
        b0.f365483c.clear();
        return false;
    }
}
