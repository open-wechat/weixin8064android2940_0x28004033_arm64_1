package ut;

import com.tencent.mm.autogen.events.MsgSynchronizeStartEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes7.dex */
public class y2 extends com.tencent.mm.sdk.event.n {
    public y2() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        MsgSynchronizeStartEvent msgSynchronizeStartEvent = (MsgSynchronizeStartEvent) iEvent;
        if (msgSynchronizeStartEvent == null || msgSynchronizeStartEvent.f51847g == null) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BackupCore", "receive msgSynchronizeStartEvent.", null);
        rg0.j1.e().j(new x2(this, msgSynchronizeStartEvent));
        return false;
    }
}
