package id3;

import com.tencent.mm.autogen.events.SendMsgFailEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes7.dex */
public class f1 extends com.tencent.mm.sdk.event.n {
    public f1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        hd3.k kVarFa = hd3.p.aa().fa();
        kVarFa.getClass();
        x3.h(new hd3.h(kVarFa, (SendMsgFailEvent) iEvent));
        return false;
    }
}
