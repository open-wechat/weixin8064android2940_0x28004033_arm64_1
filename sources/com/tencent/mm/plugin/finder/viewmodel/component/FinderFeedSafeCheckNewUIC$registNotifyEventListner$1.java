package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.autogen.events.BypCommonBizFinderCheckPreFetchNotifyEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"}, d2 = {"com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedSafeCheckNewUIC$registNotifyEventListner$1", "Lcom/tencent/mm/sdk/event/IListener;", "Lcom/tencent/mm/autogen/events/BypCommonBizFinderCheckPreFetchNotifyEvent;", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderFeedSafeCheckNewUIC$registNotifyEventListner$1 extends IListener<BypCommonBizFinderCheckPreFetchNotifyEvent> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jf f125533d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderFeedSafeCheckNewUIC$registNotifyEventListner$1(jf jfVar, com.tencent.mm.app.b0 b0Var) {
        super(b0Var);
        this.f125533d = jfVar;
        this.__eventId = -1620974377;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        BypCommonBizFinderCheckPreFetchNotifyEvent event = (BypCommonBizFinderCheckPreFetchNotifyEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedSafeCheckUIC", "on BypCommonBizFinderCheckPreFetchNotifyEvent", null);
        this.f125533d.G3(true);
        return true;
    }
}
