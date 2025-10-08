package t34;

import com.tencent.mm.autogen.events.TalkRoomServerEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.ly;
import dl.my;

/* loaded from: classes9.dex */
public class u extends com.tencent.mm.sdk.event.n {
    public u() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        my myVar;
        TalkRoomServerEvent talkRoomServerEvent = (TalkRoomServerEvent) iEvent;
        if (talkRoomServerEvent == null) {
            return false;
        }
        ly lyVar = talkRoomServerEvent.f52222g;
        if (lyVar.f213550b) {
            u34.l.ga().i();
        } else {
            if (!lyVar.f213549a || (myVar = talkRoomServerEvent.f52223h) == null || u34.l.ga() == null) {
                return false;
            }
            myVar.f213620a = u34.l.ga().f369599h;
        }
        return true;
    }
}
