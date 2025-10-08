package d11;

import com.tencent.mm.autogen.events.RevokeMsgEvent;
import com.tencent.mm.plugin.announcement.w;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.ds;
import nt0.s1;

/* loaded from: classes7.dex */
public class o extends com.tencent.mm.sdk.event.n {
    public o() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        RevokeMsgEvent revokeMsgEvent = (RevokeMsgEvent) iEvent;
        if (x8.K0(revokeMsgEvent.f52060g.f212654f)) {
            return false;
        }
        ds dsVar = revokeMsgEvent.f52060g;
        s1.F(dsVar.f212651c.V0(), dsVar.f212654f);
        w.aa(dsVar.f212649a);
        return false;
    }
}
