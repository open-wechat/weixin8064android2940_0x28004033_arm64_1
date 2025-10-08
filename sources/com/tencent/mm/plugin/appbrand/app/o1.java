package com.tencent.mm.plugin.appbrand.app;

import com.tencent.mm.autogen.events.ExptChangeEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes5.dex */
public final class o1 extends com.tencent.mm.sdk.event.n {
    public o1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ExptChangeEvent event = (ExptChangeEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        a2.f70660d.sa();
        return false;
    }
}
