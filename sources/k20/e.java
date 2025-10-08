package k20;

import bv4.n0;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.m2;
import dl.ka;
import j20.u;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class e extends n {
    public e() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        FeedUpdateEvent event = (FeedUpdateEvent) iEvent;
        o.g(event, "event");
        u uVar = (u) n0.c(u.class);
        uVar.getClass();
        ka kaVar = event.f51600g;
        if (kaVar != null && kaVar.f213390b == 8) {
            if (kaVar != null && kaVar.f213396h == 2) {
                m2.j("MicroMsg.PluginGameLive", uVar.Ca("received live end event"), null);
            }
        }
        return false;
    }
}
