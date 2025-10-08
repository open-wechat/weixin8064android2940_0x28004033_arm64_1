package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.loader.FinderAtFeedLoader;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class k1 implements com.tencent.mm.plugin.finder.feed.model.internal.q0 {

    /* renamed from: a */
    public final /* synthetic */ FinderAtTimelineUI f104465a;

    /* renamed from: b */
    public final /* synthetic */ FinderAtFeedLoader f104466b;

    public k1(FinderAtTimelineUI finderAtTimelineUI, FinderAtFeedLoader finderAtFeedLoader) {
        this.f104465a = finderAtTimelineUI;
        this.f104466b = finderAtFeedLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.q0
    public void call(int i16) {
        FinderAtTimelineUI activity = this.f104465a;
        com.tencent.mm.plugin.finder.feed.q qVar = activity.f103376x;
        if (qVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        RecyclerView.LayoutManager layoutManager = qVar.l().getRecyclerView().getLayoutManager();
        FinderLinearLayoutManager finderLinearLayoutManager = layoutManager instanceof FinderLinearLayoutManager ? (FinderLinearLayoutManager) layoutManager : null;
        if (finderLinearLayoutManager != null) {
            int initPos = this.f104466b.getInitPos();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            arrayList.add(Integer.valueOf(initPos));
            Collections.reverse(arrayList);
            ie0.a.d(finderLinearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderAtTimelineUI$initOnCreate$1$3", "call", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            finderLinearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(finderLinearLayoutManager, "com/tencent/mm/plugin/finder/feed/ui/FinderAtTimelineUI$initOnCreate$1$3", "call", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        }
        if (i16 > 0) {
            View viewFindViewById = activity.findViewById(R.id.imf);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderAtTimelineUI$initOnCreate$1$3", "call", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/FinderAtTimelineUI$initOnCreate$1$3", "call", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View viewFindViewById2 = activity.findViewById(R.id.imf);
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderAtTimelineUI$initOnCreate$1$3", "call", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/feed/ui/FinderAtTimelineUI$initOnCreate$1$3", "call", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById3 = activity.findViewById(R.id.oai);
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById3, arrayList4.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderAtTimelineUI$initOnCreate$1$3", "call", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/feed/ui/FinderAtTimelineUI$initOnCreate$1$3", "call", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        kotlin.jvm.internal.o.g(activity, "activity");
        com.tencent.mm.plugin.finder.viewmodel.component.pg pgVar = (com.tencent.mm.plugin.finder.viewmodel.component.pg) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.pg.class);
        com.tencent.mm.plugin.finder.feed.q qVar2 = activity.f103376x;
        if (qVar2 != null) {
            pgVar.D3(qVar2.getRecyclerView());
        } else {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
    }
}
