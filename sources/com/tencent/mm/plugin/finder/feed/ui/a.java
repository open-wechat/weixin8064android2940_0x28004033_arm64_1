package com.tencent.mm.plugin.finder.feed.ui;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.biz.FinderBizProfileLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class a implements com.tencent.mm.plugin.finder.feed.model.internal.q0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BizProfileTimelineUI f103913a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderBizProfileLoader f103914b;

    public a(BizProfileTimelineUI bizProfileTimelineUI, FinderBizProfileLoader finderBizProfileLoader) {
        this.f103913a = bizProfileTimelineUI;
        this.f103914b = finderBizProfileLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.q0
    public void call(int i16) {
        BizProfileTimelineUI bizProfileTimelineUI = this.f103913a;
        d32.f0 f0Var = bizProfileTimelineUI.f103329v;
        if (f0Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        RecyclerView.LayoutManager layoutManager = f0Var.getRecyclerView().getLayoutManager();
        FinderBizProfileLoader finderBizProfileLoader = this.f103914b;
        if (layoutManager != null) {
            FinderLinearLayoutManager finderLinearLayoutManager = (FinderLinearLayoutManager) layoutManager;
            int initPos = finderBizProfileLoader.getInitPos();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            arrayList.add(Integer.valueOf(initPos));
            Collections.reverse(arrayList);
            ie0.a.d(finderLinearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/BizProfileTimelineUI$initOnCreate$1$1", "call", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            finderLinearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(finderLinearLayoutManager, "com/tencent/mm/plugin/finder/feed/ui/BizProfileTimelineUI$initOnCreate$1$1", "call", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        }
        AbstractCollection<sf2.j5> dataList = finderBizProfileLoader.getDataList();
        bizProfileTimelineUI.getClass();
        ArrayList arrayList2 = new ArrayList();
        for (sf2.j5 j5Var : dataList) {
            FinderItem feedObject = j5Var instanceof BaseFinderFeed ? ((BaseFinderFeed) j5Var).getFeedObject() : null;
            if (feedObject != null) {
                arrayList2.add(feedObject);
            }
        }
        d05.u uVar = d05.u.f207372a;
        androidx.lifecycle.c1 c1VarA = uVar.e(pp2.f5.class).a(y42.i0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        y42.i0.Q3((y42.i0) c1VarA, arrayList2, 120, null, 0, null, 28, null);
        com.tencent.mm.plugin.finder.viewmodel.component.pg pgVar = (com.tencent.mm.plugin.finder.viewmodel.component.pg) uVar.c(bizProfileTimelineUI).a(com.tencent.mm.plugin.finder.viewmodel.component.pg.class);
        d32.f0 f0Var2 = bizProfileTimelineUI.f103329v;
        if (f0Var2 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        pgVar.D3(f0Var2.getRecyclerView());
    }
}
