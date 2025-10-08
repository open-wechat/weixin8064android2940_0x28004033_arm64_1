package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.autogen.events.FeedContactChangeEvent;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00020\u00040\u0003B\u001d\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u00a2\u0006\u0004\b\t\u0010\n\u00a8\u0006\u000b"}, d2 = {"com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$StateListener", "Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/tencent/mm/sdk/event/IListener;", "Lcom/tencent/mm/autogen/events/FeedContactChangeEvent;", "Lcom/tencent/mm/plugin/finder/convert/od;", "parent", "Lc75/s0;", "holder", "<init>", "(Lcom/tencent/mm/plugin/finder/convert/od;Lc75/s0;)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderFeedFullConvert$StateListener<T extends BaseFinderFeed> extends IListener<FeedContactChangeEvent> {

    /* renamed from: d, reason: collision with root package name */
    public final od f97310d;

    /* renamed from: e, reason: collision with root package name */
    public final c75.s0 f97311e;

    /* JADX WARN: Illegal instructions before constructor call */
    public FinderFeedFullConvert$StateListener(od parent, c75.s0 holder) {
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(holder, "holder");
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        super((MMActivity) context);
        this.f97310d = parent;
        this.f97311e = holder;
        if (context instanceof MMActivity) {
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((MMActivity) context).getLifecycle().a(parent.f98483J);
        }
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        FeedContactChangeEvent event = (FeedContactChangeEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        ah0.v.V(new y7(this, event));
        return false;
    }
}
