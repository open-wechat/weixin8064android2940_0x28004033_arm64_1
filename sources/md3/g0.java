package md3;

import bv4.n0;
import com.tencent.mm.autogen.events.OfflineUpdateCardListEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.dm;
import rg0.j1;

/* loaded from: classes4.dex */
public class g0 extends com.tencent.mm.sdk.event.n {
    public g0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        OfflineUpdateCardListEvent offlineUpdateCardListEvent = (OfflineUpdateCardListEvent) iEvent;
        m2.j("UpdateCardListEventIListener", "update card list: %s", Integer.valueOf(offlineUpdateCardListEvent.f51904g.f212611a));
        dm dmVar = offlineUpdateCardListEvent.f51904g;
        if (dmVar.f212611a == 2 && pd3.l.i()) {
            m2.j("UpdateCardListEventIListener", "unbind card, offline kinda enable, check ifneed userbindquery in kinda", null);
            ((mq4.p) n0.c(mq4.p.class)).checkIfNeedRequestUserBindqueryWhenUnBindCard(dmVar.f212612b);
            return true;
        }
        if (pd3.l.k()) {
            j1.d().g(new nd3.p(13, null, 8, 0, ""));
        }
        return false;
    }
}
