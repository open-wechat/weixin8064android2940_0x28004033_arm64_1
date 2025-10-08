package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class ho implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f101076d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f101077e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f101078f;

    public ho(View view, int i16, RecyclerView recyclerView) {
        this.f101076d = view;
        this.f101077e = i16;
        this.f101078f = recyclerView;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        this.f101076d.getViewTreeObserver().removeOnPreDrawListener(this);
        int i16 = this.f101077e;
        if (i16 > 0) {
            RecyclerView recyclerView = this.f101078f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16 - 1));
            Collections.reverse(arrayList);
            ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderProfileTimelineContract$ProfileTimelinePresenter$getTimelineFeedLoader$1$1$invoke$lambda$1$$inlined$doOnPreDraw$1", "onPreDraw", "()Z", "Undefined", "smoothScrollToPosition", "(I)V");
            recyclerView.b1(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/feed/FinderProfileTimelineContract$ProfileTimelinePresenter$getTimelineFeedLoader$1$1$invoke$lambda$1$$inlined$doOnPreDraw$1", "onPreDraw", "()Z", "Undefined", "smoothScrollToPosition", "(I)V");
        }
        return true;
    }
}
