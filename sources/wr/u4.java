package wr;

import com.tencent.mm.autogen.events.RetransmitMsgEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.as;

/* loaded from: classes14.dex */
public class u4 extends com.tencent.mm.sdk.event.n {
    public u4() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        as asVar = ((RetransmitMsgEvent) iEvent).f52057g;
        com.tencent.mm.ui.chatting.t3.d(asVar.f212333a, asVar.f212334b, asVar.f212335c, asVar.f212336d, asVar.f212337e);
        return false;
    }
}
