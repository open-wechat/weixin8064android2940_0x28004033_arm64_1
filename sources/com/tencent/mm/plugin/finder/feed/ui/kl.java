package com.tencent.mm.plugin.finder.feed.ui;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.FinderTopicTimelineUIContract$TopicLoader;
import com.tencent.mm.plugin.finder.feed.g10;
import com.tencent.mm.plugin.finder.feed.n10;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class kl implements com.tencent.mm.plugin.finder.feed.model.internal.q0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderTopicTimelineUI f104487a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderTopicTimelineUIContract$TopicLoader f104488b;

    public kl(FinderTopicTimelineUI finderTopicTimelineUI, FinderTopicTimelineUIContract$TopicLoader finderTopicTimelineUIContract$TopicLoader) {
        this.f104487a = finderTopicTimelineUI;
        this.f104488b = finderTopicTimelineUIContract$TopicLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.q0
    public void call(int i16) {
        FinderTopicTimelineUI activity = this.f104487a;
        g10 g10Var = activity.B;
        if (g10Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        RecyclerView.LayoutManager layoutManager = g10Var.getRecyclerView().getLayoutManager();
        FinderTopicTimelineUIContract$TopicLoader finderTopicTimelineUIContract$TopicLoader = this.f104488b;
        if (layoutManager != null) {
            FinderLinearLayoutManager finderLinearLayoutManager = (FinderLinearLayoutManager) layoutManager;
            int initPos = finderTopicTimelineUIContract$TopicLoader.getInitPos();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            arrayList.add(Integer.valueOf(initPos));
            Collections.reverse(arrayList);
            ie0.a.d(finderLinearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderTopicTimelineUI$initOnCreate$5$1", "call", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            finderLinearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(finderLinearLayoutManager, "com/tencent/mm/plugin/finder/feed/ui/FinderTopicTimelineUI$initOnCreate$5$1", "call", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        }
        com.tencent.mm.plugin.finder.feed.model.s9 cache = finderTopicTimelineUIContract$TopicLoader.getCache();
        com.tencent.mm.plugin.finder.feed.model.d dVar = cache != null ? cache.f102469d : null;
        if (dVar instanceof n10) {
            FinderTopicTimelineUIContract$TopicLoader finderTopicTimelineUIContract$TopicLoader2 = activity.C;
            if (finderTopicTimelineUIContract$TopicLoader2 == null) {
                kotlin.jvm.internal.o.o("feedLoader");
                throw null;
            }
            finderTopicTimelineUIContract$TopicLoader2.f100358m = ((n10) dVar).f102688a;
        }
        kotlin.jvm.internal.o.g(activity, "activity");
        com.tencent.mm.plugin.finder.viewmodel.component.pg pgVar = (com.tencent.mm.plugin.finder.viewmodel.component.pg) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.pg.class);
        g10 g10Var2 = activity.B;
        if (g10Var2 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        pgVar.D3(g10Var2.getRecyclerView());
        if (!activity.Q || finderTopicTimelineUIContract$TopicLoader.getCache() == null) {
            return;
        }
        g10 g10Var3 = activity.B;
        if (g10Var3 != null) {
            g10Var3.w();
        } else {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
    }
}
