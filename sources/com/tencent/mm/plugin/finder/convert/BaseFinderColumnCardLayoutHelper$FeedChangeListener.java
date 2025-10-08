package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import java.lang.ref.WeakReference;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"com/tencent/mm/plugin/finder/convert/BaseFinderColumnCardLayoutHelper$FeedChangeListener", "Lcom/tencent/mm/sdk/event/IListener;", "Lcom/tencent/mm/autogen/events/FeedUpdateEvent;", "Ljava/lang/ref/WeakReference;", "Lcom/tencent/mm/plugin/finder/convert/b;", "helperRef", "<init>", "(Ljava/lang/ref/WeakReference;)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class BaseFinderColumnCardLayoutHelper$FeedChangeListener extends IListener<FeedUpdateEvent> {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f97305d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseFinderColumnCardLayoutHelper$FeedChangeListener(WeakReference<b> helperRef) {
        super(com.tencent.mm.app.b0.f50648d);
        kotlin.jvm.internal.o.g(helperRef, "helperRef");
        this.f97305d = helperRef;
        this.__eventId = 439877283;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        FeedUpdateEvent event = (FeedUpdateEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        b bVar = (b) this.f97305d.get();
        if (bVar == null) {
            return false;
        }
        ah0.v.T(0L, new a(event, bVar));
        return true;
    }
}
