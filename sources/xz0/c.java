package xz0;

import com.tencent.mm.autogen.events.CheckCanSyncAddrBookEvent;
import com.tencent.mm.sdk.event.IEvent;
import rz0.p0;

/* loaded from: classes10.dex */
public class c extends com.tencent.mm.sdk.event.n {
    public c() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        CheckCanSyncAddrBookEvent checkCanSyncAddrBookEvent = (CheckCanSyncAddrBookEvent) iEvent;
        if (!(checkCanSyncAddrBookEvent instanceof CheckCanSyncAddrBookEvent)) {
            return false;
        }
        checkCanSyncAddrBookEvent.f51393g.f213481a = p0.a();
        return false;
    }
}
