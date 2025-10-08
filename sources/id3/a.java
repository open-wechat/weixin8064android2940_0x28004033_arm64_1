package id3;

import com.tencent.mm.autogen.events.FailMsgActiveChangeEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes5.dex */
public class a extends com.tencent.mm.sdk.event.n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        hd3.p.aa().getClass();
        ((FailMsgActiveChangeEvent) iEvent).f51582g.getClass();
        return false;
    }
}
