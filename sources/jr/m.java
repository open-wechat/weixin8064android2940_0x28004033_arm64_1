package jr;

import com.tencent.mm.autogen.events.SessionChangeEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.rt;

/* loaded from: classes9.dex */
public class m extends com.tencent.mm.sdk.event.n {
    public m() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SessionChangeEvent sessionChangeEvent = (SessionChangeEvent) iEvent;
        x01.i iVar = (x01.i) bv4.n0.c(x01.i.class);
        iVar.getClass();
        if (sessionChangeEvent == null) {
            return false;
        }
        rt rtVar = sessionChangeEvent.f52099g;
        if (rtVar.f214019c != 0) {
            return false;
        }
        iVar.aa(rtVar.f214017a, rtVar.f214018b);
        return false;
    }
}
