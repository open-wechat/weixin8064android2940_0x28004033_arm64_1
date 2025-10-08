package eq3;

import com.tencent.mm.autogen.events.TVOperationEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.gy;
import dl.hy;

/* loaded from: classes7.dex */
public class k0 extends com.tencent.mm.sdk.event.n {
    public k0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        TVOperationEvent tVOperationEvent = (TVOperationEvent) iEvent;
        gy gyVar = tVOperationEvent.f52217g;
        gyVar.getClass();
        lq3.i iVarB = lq3.j.b(gyVar.f212972b);
        gy gyVar2 = tVOperationEvent.f52217g;
        hy hyVar = tVOperationEvent.f52218h;
        if (iVarB == null) {
            m2.s("MicroMsg.TVOperationListener", "error, xml[%s] can not parse", gyVar2.f212972b);
            hyVar.f213095a = false;
        } else {
            hyVar.f213096b = lq3.j.c(gyVar2.f212971a, iVarB);
            hyVar.f213097c = h0.da(iVarB.field_thumburl, "@B");
            hyVar.f213095a = true;
        }
        return false;
    }
}
