package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class np implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tp f102719d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f102720e;

    public np(tp tpVar, int i16) {
        this.f102719d = tpVar;
        this.f102720e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h42.c cVarO0;
        tp tpVar = this.f102719d;
        RecyclerView recyclerView = tpVar.f103246h;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager");
        FinderLinearLayoutManager finderLinearLayoutManager = (FinderLinearLayoutManager) layoutManager;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        int i16 = this.f102720e;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(finderLinearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderProfileTimelineContract$ProfileTimelineViewCallback$initView$2$1$call$1$1", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        finderLinearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
        ie0.a.f(finderLinearLayoutManager, "com/tencent/mm/plugin/finder/feed/FinderProfileTimelineContract$ProfileTimelineViewCallback$initView$2$1$call$1$1", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        MMActivity context = tpVar.f103242d;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        if (jzVar == null || (cVarO0 = pp2.k9.O0(jzVar, 0, 1, null)) == null) {
            return;
        }
        cVarO0.b(new fk2.n5(i16));
    }
}
