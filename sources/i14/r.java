package i14;

import com.tencent.mm.autogen.events.GetIsSupportSoterEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public class r extends com.tencent.mm.sdk.event.n {
    public r() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        GetIsSupportSoterEvent getIsSupportSoterEvent = (GetIsSupportSoterEvent) iEvent;
        if (getIsSupportSoterEvent instanceof GetIsSupportSoterEvent) {
            m2.j("MicroMsg.GetSoterSupportEventListener", "hy: request is support soter", null);
            m2.j("MicroMsg.GetSoterSupportEventListener", "isSupportSoter: %b", Boolean.valueOf(g0.c()));
            if (g0.c()) {
                getIsSupportSoterEvent.f51748g.f212601a = 1;
            } else {
                getIsSupportSoterEvent.f51748g.f212601a = 0;
            }
        }
        return true;
    }
}
