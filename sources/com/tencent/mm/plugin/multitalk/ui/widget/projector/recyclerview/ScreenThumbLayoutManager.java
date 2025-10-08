package com.tencent.mm.plugin.multitalk.ui.widget.projector.recyclerview;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.w2;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/multitalk/ui/widget/projector/recyclerview/ScreenThumbLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "plugin-multitalk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class ScreenThumbLayoutManager extends LinearLayoutManager {

    /* renamed from: v, reason: collision with root package name */
    public int f141584v;

    /* renamed from: w, reason: collision with root package name */
    public int f141585w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenThumbLayoutManager(RecyclerView recyclerView, Context context, int i16) {
        super(context, i16, false);
        o.g(context, "context");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(w2 recycler, e3 state) {
        o.g(recycler, "recycler");
        o.g(state, "state");
        super.onLayoutChildren(recycler, state);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i16, w2 recycler, e3 state) {
        o.g(recycler, "recycler");
        o.g(state, "state");
        return super.scrollHorizontallyBy(i16, recycler, state);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i16) {
        int i17 = (this.f141585w - this.f141584v) / 2;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/projector/recyclerview/ScreenThumbLayoutManager", "scrollToPosition", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
        a.f(this, "com/tencent/mm/plugin/multitalk/ui/widget/projector/recyclerview/ScreenThumbLayoutManager", "scrollToPosition", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, e3 state, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(state, "state");
        if (i16 == -1) {
            return;
        }
        Context context = recyclerView.getContext();
        o.f(context, "getContext(...)");
        p83.a aVar = new p83.a(context);
        aVar.f7684a = i16;
        startSmoothScroll(aVar);
    }
}
