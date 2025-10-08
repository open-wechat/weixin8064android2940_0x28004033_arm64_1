package wx4;

import com.tencent.mm.autogen.events.RevokeMsgEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.ds;

/* loaded from: classes7.dex */
public final class w extends com.tencent.mm.sdk.event.n {
    public w() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        RevokeMsgEvent event = (RevokeMsgEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        ds dsVar = event.f52060g;
        long j16 = dsVar.f212649a;
        String strV0 = dsVar.f212651c.V0();
        r rVar = r.f418064d;
        kotlin.jvm.internal.o.d(strV0);
        rVar.b(j16, strV0);
        return true;
    }
}
