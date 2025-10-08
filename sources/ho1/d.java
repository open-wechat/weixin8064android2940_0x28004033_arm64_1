package ho1;

import com.tencent.mm.autogen.events.BeforeAggressiveCleanCacheEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes8.dex */
public final class d extends com.tencent.mm.sdk.event.n {
    public d() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        BeforeAggressiveCleanCacheEvent event = (BeforeAggressiveCleanCacheEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        if ((event.f51346g.f213888a & 8) == 0) {
            return false;
        }
        ((yr.e) bv4.n0.c(yr.e.class)).r4();
        return true;
    }
}
