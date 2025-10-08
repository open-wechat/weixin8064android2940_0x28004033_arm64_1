package vu;

import com.tencent.mm.autogen.events.BrandEcsTmplMsgChangeEvent;
import com.tencent.mm.sdk.event.IEvent;
import rg0.j1;

/* loaded from: classes7.dex */
public final class b extends com.tencent.mm.sdk.event.n {
    public b() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        BrandEcsTmplMsgChangeEvent event = (BrandEcsTmplMsgChangeEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        if (!j1.a()) {
            return false;
        }
        rj1.m.a("BrandServiceWorkerThread", a.f386153d, 0L);
        return false;
    }
}
