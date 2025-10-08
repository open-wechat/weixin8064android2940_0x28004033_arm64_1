package com.tencent.mm.plugin.finder.feed.ui;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.FinderRingtoneTimelineLoader;
import com.tencent.mm.plugin.finder.feed.nq;
import com.tencent.mm.plugin.finder.feed.oq;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class sh implements com.tencent.mm.plugin.finder.feed.model.internal.q0 {

    /* renamed from: a */
    public final /* synthetic */ FinderRingtoneTimelineUI f104725a;

    /* renamed from: b */
    public final /* synthetic */ FinderRingtoneTimelineLoader f104726b;

    public sh(FinderRingtoneTimelineUI finderRingtoneTimelineUI, FinderRingtoneTimelineLoader finderRingtoneTimelineLoader) {
        this.f104725a = finderRingtoneTimelineUI;
        this.f104726b = finderRingtoneTimelineLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.q0
    public void call(int i16) {
        FinderRingtoneTimelineUI finderRingtoneTimelineUI = this.f104725a;
        nq nqVar = finderRingtoneTimelineUI.f103772u;
        if (nqVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        FinderRingtoneTimelineLoader finderRingtoneTimelineLoader = this.f104726b;
        nqVar.f102723v = finderRingtoneTimelineLoader.getInitPos();
        oq oqVar = finderRingtoneTimelineUI.f103773v;
        if (oqVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        RecyclerView.LayoutManager layoutManager = oqVar.getRecyclerView().getLayoutManager();
        if (layoutManager != null) {
            FinderLinearLayoutManager finderLinearLayoutManager = (FinderLinearLayoutManager) layoutManager;
            int initPos = finderRingtoneTimelineLoader.getInitPos();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            arrayList.add(Integer.valueOf(initPos));
            Collections.reverse(arrayList);
            ie0.a.d(finderLinearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderRingtoneTimelineUI$initData$3$1", "call", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            finderLinearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(finderLinearLayoutManager, "com/tencent/mm/plugin/finder/feed/ui/FinderRingtoneTimelineUI$initData$3$1", "call", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        }
    }
}
