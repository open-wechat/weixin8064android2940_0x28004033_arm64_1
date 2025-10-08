package o01;

import com.tencent.mm.autogen.events.RcptAddressEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import rg0.j1;

/* loaded from: classes8.dex */
public class s extends com.tencent.mm.sdk.event.n {
    public s() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        RcptAddressEvent rcptAddressEvent = (RcptAddressEvent) iEvent;
        m2.j("MicroMsg.RcptAddressEventListener", "revent " + rcptAddressEvent.f51990g.f213534a, null);
        String strH = j1.u().h();
        w6.c(rcptAddressEvent.f51990g.f213534a, strH + "address");
        m01.l.fa().f315817b = true;
        return false;
    }
}
