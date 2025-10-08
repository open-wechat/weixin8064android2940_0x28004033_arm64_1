package t34;

import com.tencent.mm.autogen.events.TalkRoomReportMgrEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class s extends com.tencent.mm.sdk.event.n {
    public s() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        TalkRoomReportMgrEvent talkRoomReportMgrEvent = (TalkRoomReportMgrEvent) iEvent;
        if (!(talkRoomReportMgrEvent instanceof TalkRoomReportMgrEvent)) {
            m2.f("MicroMsg.TalkRoomReportMgrListener", "mismatch %s", talkRoomReportMgrEvent.getClass().getName());
            return false;
        }
        if (!talkRoomReportMgrEvent.f52221g.f213453a) {
            return false;
        }
        u34.l.fa().f369682l = 1;
        return true;
    }
}
