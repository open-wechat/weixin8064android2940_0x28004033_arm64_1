package xr2;

import com.tencent.mm.autogen.events.ManualAuthEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class q0 extends com.tencent.mm.sdk.event.n {
    public q0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ManualAuthEvent event = (ManualAuthEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        m2.j("MicroMsg.ForceNotifyService", "[callback] event:%s", event);
        new yr2.f().j();
        return true;
    }
}
