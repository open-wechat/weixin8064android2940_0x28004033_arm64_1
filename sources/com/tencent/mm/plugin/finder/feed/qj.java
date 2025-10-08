package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class qj extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zk f102989d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qj(zk zkVar) {
        super(0);
        this.f102989d = zkVar;
    }

    @Override // di5.a
    public Object invoke() {
        final zk zkVar = this.f102989d;
        final MMActivity mMActivity = zkVar.f105435d;
        return new IListener<FeedUpdateEvent>(mMActivity) { // from class: com.tencent.mm.plugin.finder.feed.FinderLongVideoShareContract$feedChangeListener$2$1
            {
                this.__eventId = 439877283;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedUpdateEvent event = (FeedUpdateEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                ah0.v.T(0L, new pj(event, zkVar));
                return false;
            }
        };
    }
}
