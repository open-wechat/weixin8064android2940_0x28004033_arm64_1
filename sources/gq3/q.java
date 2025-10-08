package gq3;

import bv4.n0;
import com.tencent.mm.autogen.events.ShakeMessageStorageNotifyEvent;
import com.tencent.mm.autogen.events.SwitcherEvent;
import com.tencent.mm.sdk.event.IEvent;
import eq3.h0;

/* loaded from: classes9.dex */
public class q extends com.tencent.mm.sdk.event.n {
    public q() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SwitcherEvent switcherEvent = (SwitcherEvent) iEvent;
        if (!switcherEvent.f52213g.f212524b.equals(ShakeMessageStorageNotifyEvent.class.getName())) {
            return false;
        }
        if (switcherEvent.f52213g.f212523a == 1) {
            ((h0) n0.c(h0.class)).f223137m.c();
            return false;
        }
        ((h0) n0.c(h0.class)).f223137m.d();
        return false;
    }
}
