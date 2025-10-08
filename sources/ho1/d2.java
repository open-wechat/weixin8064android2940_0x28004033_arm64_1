package ho1;

import com.tencent.mm.autogen.events.BeforeAggressiveCleanCacheEvent;
import com.tencent.mm.sdk.event.IEvent;
import dz0.w6;
import pp2.f5;

/* loaded from: classes8.dex */
public final class d2 extends com.tencent.mm.sdk.event.n {
    public d2() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        BeforeAggressiveCleanCacheEvent event = (BeforeAggressiveCleanCacheEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        if ((event.f51346g.f213888a & 32) == 0) {
            return false;
        }
        ((w6) ((f5) bv4.n0.c(f5.class))).getClass();
        dl2.w.f214876a.a();
        return true;
    }
}
