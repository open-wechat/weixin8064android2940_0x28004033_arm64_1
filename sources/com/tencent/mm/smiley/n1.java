package com.tencent.mm.smiley;

import com.tencent.mm.autogen.events.MMTrimMemoryEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class n1 extends com.tencent.mm.sdk.event.n {
    public n1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        MMTrimMemoryEvent event = (MMTrimMemoryEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        bq.q qVar = bq.q.f17332a;
        bq.r rVar = bq.q.f17333b;
        m2.e("MicroMsg.QQSmileyManager", "received MMTrimMemoryEvent: clear cache size: %s", Integer.valueOf(rVar.b(true)));
        rVar.a(true);
        return false;
    }
}
