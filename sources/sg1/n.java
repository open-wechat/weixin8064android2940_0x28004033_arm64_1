package sg1;

import com.tencent.mm.autogen.events.AccountExpiredEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class n extends com.tencent.mm.sdk.event.n {
    public n() {
        super(1000);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        AccountExpiredEvent event = (AccountExpiredEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        dl.c cVar = event.f51309g;
        m2.j("MM.Mig.AccountExpiredListener", "[AccountExpired] " + cVar.f212454c + ", " + cVar.f212452a + ", " + cVar.f212453b, null);
        i0 i0Var = i0.f355834a;
        synchronized (i0Var) {
            if (!i0Var.f()) {
                m2.j("MM.Mig.MigrationGlobalHolder", "[onLogoutEvent] Migration is not initialized, ignore event", null);
                return false;
            }
            m2.j("MM.Mig.MigrationGlobalHolder", "[onLogoutEvent] event=" + event, null);
            i0.f355843j = event;
            return false;
        }
    }
}
