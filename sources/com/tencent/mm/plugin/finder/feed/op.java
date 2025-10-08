package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class op extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tp f102808d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f102809e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public op(tp tpVar, int i16) {
        super(0);
        this.f102808d = tpVar;
        this.f102809e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        tp tpVar = this.f102808d;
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
        int i16 = this.f102809e;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(finderLinearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderProfileTimelineContract$ProfileTimelineViewCallback$initView$2$1$call$1", "invoke", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        finderLinearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
        ie0.a.f(finderLinearLayoutManager, "com/tencent/mm/plugin/finder/feed/FinderProfileTimelineContract$ProfileTimelineViewCallback$initView$2$1$call$1", "invoke", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        RecyclerView recyclerView2 = tpVar.f103246h;
        if (recyclerView2 != null) {
            recyclerView2.post(new np(tpVar, i16));
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("recyclerView");
        throw null;
    }
}
