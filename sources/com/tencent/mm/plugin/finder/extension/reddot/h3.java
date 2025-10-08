package com.tencent.mm.plugin.finder.extension.reddot;

import com.tencent.mm.autogen.events.RedDotExposureEventEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes9.dex */
public final class h3 extends com.tencent.mm.sdk.event.n {
    public h3() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        RedDotExposureEventEvent event = (RedDotExposureEventEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().M0(event);
        return false;
    }
}
