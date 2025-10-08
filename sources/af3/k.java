package af3;

import com.tencent.mm.autogen.events.AggressiveCleanCacheEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class k extends n {
    public k() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        AggressiveCleanCacheEvent event = (AggressiveCleanCacheEvent) iEvent;
        o.g(event, "event");
        ug0.i iVar = ug0.k.f372754h;
        if (((jf3.e) iVar.a(jf3.e.class)).L2() == null) {
            return true;
        }
        m2.s("MicroMsg.PriorityOnPreDownloadDBClearListener", "clear pre download check db", null);
        ((jf3.e) iVar.a(jf3.e.class)).onCleared();
        jf3.e.f279650m.a();
        return true;
    }
}
