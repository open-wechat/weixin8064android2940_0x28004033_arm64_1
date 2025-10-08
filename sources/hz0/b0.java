package hz0;

import com.tencent.mm.autogen.events.ReceiveAAMsgEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.tp;

/* loaded from: classes7.dex */
public class b0 extends com.tencent.mm.sdk.event.n {
    public b0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        tp tpVar = ((ReceiveAAMsgEvent) iEvent).f51998g;
        long j16 = tpVar.f214173a;
        String str = tpVar.f214174b;
        m2.j("ReceiveAAMsgEventListener", "ReceiveAAMsgEvent, localMsgId: %s, msgContent: %s", Long.valueOf(j16), x8.G1(str));
        iz0.o.s(j16, str);
        return false;
    }
}
