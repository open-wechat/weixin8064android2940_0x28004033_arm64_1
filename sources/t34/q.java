package t34;

import com.tencent.mm.autogen.events.LogoutEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes9.dex */
public class q extends com.tencent.mm.sdk.event.n {
    public q() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ((LogoutEvent) iEvent).f51831g.getClass();
        if (u34.l.ga() == null) {
            return false;
        }
        u34.l.ga().i();
        return false;
    }
}
