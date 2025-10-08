package com.tencent.mm.plugin.appbrand.app;

import com.tencent.mm.sdk.event.IEvent;
import java.util.LinkedHashMap;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public final class e9 extends com.tencent.mm.sdk.event.n {
    public e9() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        LinkedList<com.tencent.mm.plugin.appbrand.k6> linkedList;
        CollectRuntimeInfoEvent event = (CollectRuntimeInfoEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        LinkedHashMap linkedHashMap = com.tencent.mm.plugin.appbrand.l.f79340b;
        synchronized (linkedHashMap) {
            linkedList = new LinkedList(linkedHashMap.values());
        }
        for (com.tencent.mm.plugin.appbrand.k6 k6Var : linkedList) {
            if (!(k6Var instanceof com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.t)) {
                k6Var.K2();
            }
        }
        return false;
    }
}
