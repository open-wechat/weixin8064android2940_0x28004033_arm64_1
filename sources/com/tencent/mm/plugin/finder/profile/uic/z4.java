package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class z4 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f117544d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f117545e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f117546f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderProfileFeedUIC f117547g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f117548h;

    public z4(View view, RecyclerView recyclerView, int i16, FinderProfileFeedUIC finderProfileFeedUIC, int i17) {
        this.f117544d = view;
        this.f117545e = recyclerView;
        this.f117546f = i16;
        this.f117547g = finderProfileFeedUIC;
        this.f117548h = i17;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        this.f117544d.getViewTreeObserver().removeOnPreDrawListener(this);
        RecyclerView recyclerView = this.f117545e;
        RecyclerView.LayoutManager layoutManager = this.f117547g.getRecyclerView().getLayoutManager();
        GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
        int i16 = this.f117546f + ((gridLayoutManager != null ? gridLayoutManager.f7537w : 0) * 2);
        int i17 = this.f117548h;
        if (i16 > i17) {
            i16 = i17;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFeedUIC$onCreate$1$2$invoke$lambda$1$$inlined$doOnPreDraw$1", "onPreDraw", "()Z", "Undefined", "scrollToPosition", "(I)V");
        recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFeedUIC$onCreate$1$2$invoke$lambda$1$$inlined$doOnPreDraw$1", "onPreDraw", "()Z", "Undefined", "scrollToPosition", "(I)V");
        return true;
    }
}
