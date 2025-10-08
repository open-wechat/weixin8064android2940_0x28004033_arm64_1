package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.autogen.events.FinderExposeInfoChangeEvent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import kotlin.Metadata;
import wq4.ud2;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderExposeChangedEventListener;", "Lcom/tencent/mm/sdk/event/IListener;", "Lcom/tencent/mm/autogen/events/FinderExposeInfoChangeEvent;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public abstract class FinderExposeChangedEventListener extends IListener<FinderExposeInfoChangeEvent> {
    public FinderExposeChangedEventListener() {
        super(com.tencent.mm.app.b0.f50648d);
        this.__eventId = 1962199586;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        FinderExposeInfoChangeEvent event = (FinderExposeInfoChangeEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        ah0.v.V(new v7(event, this));
        return false;
    }

    public abstract FinderItem d(long j16);

    /* renamed from: e */
    public abstract String getF118122d();

    public abstract void f(long j16, ud2 ud2Var);
}
