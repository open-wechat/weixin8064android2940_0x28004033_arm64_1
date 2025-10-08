package id3;

import com.tencent.mm.autogen.events.SnsPostSuccessEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
public class o1 extends com.tencent.mm.sdk.event.n {
    public o1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        hd3.o oVarGa = hd3.p.aa().ga();
        oVarGa.getClass();
        x3.h(new hd3.l(oVarGa, (SnsPostSuccessEvent) iEvent));
        return false;
    }
}
