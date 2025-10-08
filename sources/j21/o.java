package j21;

import com.tencent.mm.autogen.events.ANRDetectedEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes8.dex */
public final class o extends com.tencent.mm.sdk.event.n {
    public o() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ANRDetectedEvent event = (ANRDetectedEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        j.f276192a.a(j.f276196e);
        return false;
    }
}
