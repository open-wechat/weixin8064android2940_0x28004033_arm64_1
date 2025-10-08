package com.tencent.mm.plugin.luckymoney.flux;

import com.tencent.mm.app.b0;
import com.tencent.mm.enjoylife.flux.events.FluxActionDispatchEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import x13.a;

/* loaded from: classes10.dex */
public abstract class BaseStore extends IListener<FluxActionDispatchEvent> {
    public BaseStore() {
        super(b0.f50648d);
        a.f419395b.f419396a.getAndIncrement();
        this.__eventId = 775538386;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        FluxActionDispatchEvent fluxActionDispatchEvent = (FluxActionDispatchEvent) iEvent;
        if (!(fluxActionDispatchEvent instanceof FluxActionDispatchEvent)) {
            return false;
        }
        fluxActionDispatchEvent.f61853g.getClass();
        return false;
    }
}
