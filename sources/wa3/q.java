package wa3;

import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes.dex */
public final class q extends com.tencent.mm.sdk.event.n {
    public q() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        MusicPlayerEvent event = (MusicPlayerEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        if (event.f51857g.f213155a != 2) {
            return false;
        }
        xa3.y.f422005b.clear();
        xa3.y.f422006c.clear();
        return false;
    }
}
