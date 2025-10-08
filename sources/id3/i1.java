package id3;

import com.tencent.mm.autogen.events.SendMsgSuccessEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes7.dex */
public class i1 extends com.tencent.mm.sdk.event.n {
    public i1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        hd3.k kVarFa = hd3.p.aa().fa();
        kVarFa.getClass();
        x3.h(new hd3.i(kVarFa, (SendMsgSuccessEvent) iEvent));
        return false;
    }
}
