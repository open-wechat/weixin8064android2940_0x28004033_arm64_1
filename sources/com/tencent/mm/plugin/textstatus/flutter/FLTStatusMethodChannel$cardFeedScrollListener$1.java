package com.tencent.mm.plugin.textstatus.flutter;

import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.StatusCardFeedItemScrollEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import dl.rx;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import p54.a;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"}, d2 = {"com/tencent/mm/plugin/textstatus/flutter/FLTStatusMethodChannel$cardFeedScrollListener$1", "Lcom/tencent/mm/sdk/event/IListener;", "Lcom/tencent/mm/autogen/events/StatusCardFeedItemScrollEvent;", "plugin-textstatus_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class FLTStatusMethodChannel$cardFeedScrollListener$1 extends IListener<StatusCardFeedItemScrollEvent> {
    public FLTStatusMethodChannel$cardFeedScrollListener$1(a aVar, b0 b0Var) {
        super(b0Var);
        this.__eventId = 484873098;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        StatusCardFeedItemScrollEvent event = (StatusCardFeedItemScrollEvent) iEvent;
        o.g(event, "event");
        rx rxVar = event.f52203g;
        m2.j("MicroMsg.FLTStatusMethodChannel", "StatusCardFeedItemScrollEvent " + rxVar.f214025b + " username:" + rxVar.f214024a, null);
        throw null;
    }
}
