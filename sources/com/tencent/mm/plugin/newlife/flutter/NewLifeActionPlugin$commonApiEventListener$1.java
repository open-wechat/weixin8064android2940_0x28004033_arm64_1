package com.tencent.mm.plugin.newlife.flutter;

import ac3.a;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.NewLifeCommonApiEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"}, d2 = {"com/tencent/mm/plugin/newlife/flutter/NewLifeActionPlugin$commonApiEventListener$1", "Lcom/tencent/mm/sdk/event/IListener;", "Lcom/tencent/mm/autogen/events/NewLifeCommonApiEvent;", "plugin-newlife_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class NewLifeActionPlugin$commonApiEventListener$1 extends IListener<NewLifeCommonApiEvent> {
    public NewLifeActionPlugin$commonApiEventListener$1(a aVar, b0 b0Var) {
        super(b0Var);
        this.__eventId = 1090607959;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        NewLifeCommonApiEvent event = (NewLifeCommonApiEvent) iEvent;
        o.g(event, "event");
        throw null;
    }
}
