package com.tencent.mm.plugin.finder;

import androidx.lifecycle.y;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.ka;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import pp2.j4;
import wq4.jp1;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"}, d2 = {"com/tencent/mm/plugin/finder/FinderCommonLiveService$getAnchorLastLive$1$2$eventListener$1", "Lcom/tencent/mm/sdk/event/IListener;", "Lcom/tencent/mm/autogen/events/FeedUpdateEvent;", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderCommonLiveService$getAnchorLastLive$1$2$eventListener$1 extends IListener<FeedUpdateEvent> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderObject f95984d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderCommonLiveService$getAnchorLastLive$1$2$eventListener$1(y yVar, FinderObject finderObject, j4 j4Var) {
        super(yVar);
        this.f95984d = finderObject;
        this.__eventId = 439877283;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        FeedUpdateEvent event = (FeedUpdateEvent) iEvent;
        o.g(event, "event");
        ka kaVar = event.f51600g;
        if (kaVar != null && kaVar.f213390b == 8) {
            jp1 liveInfo = this.f95984d.getLiveInfo();
            if (liveInfo != null && kaVar.f213389a == liveInfo.getLong(0)) {
                if (kaVar != null && kaVar.f213396h == 2) {
                    throw null;
                }
            }
        }
        return false;
    }
}
