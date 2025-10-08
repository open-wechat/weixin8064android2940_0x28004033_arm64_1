package uz2;

import com.tencent.mm.autogen.events.HomeUITabChangeEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes7.dex */
public final class v0 extends com.tencent.mm.sdk.event.n {
    public v0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        HomeUITabChangeEvent event = (HomeUITabChangeEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        if (event.f51785g.f213766a != 2) {
            return false;
        }
        ((rd5.t0) rd5.t0.f344539d).B(u0.f377101d);
        return false;
    }
}
