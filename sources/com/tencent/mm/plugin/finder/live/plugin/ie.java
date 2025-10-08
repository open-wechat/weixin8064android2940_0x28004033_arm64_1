package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveOverScrollRecyclerView;

/* loaded from: classes3.dex */
public final class ie extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f106997d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vf f106998e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ie(ViewGroup viewGroup, vf vfVar) {
        super(0);
        this.f106997d = viewGroup;
        this.f106998e = vfVar;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f106997d.findViewById(R.id.ev9);
        kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.FinderLiveOverScrollRecyclerView");
        FinderLiveOverScrollRecyclerView finderLiveOverScrollRecyclerView = (FinderLiveOverScrollRecyclerView) viewFindViewById;
        if (((Number) x52.nl.H.p()).intValue() == 0) {
            finderLiveOverScrollRecyclerView.setRemoveAnimatorWhenDetach(true);
            finderLiveOverScrollRecyclerView.setItemAnimator(null);
        }
        vf vfVar = this.f106998e;
        finderLiveOverScrollRecyclerView.f(new fe(vfVar));
        finderLiveOverScrollRecyclerView.setOnTouchListener(new ge(vfVar));
        finderLiveOverScrollRecyclerView.setCanScrollListener(he.f106864d);
        return finderLiveOverScrollRecyclerView;
    }
}
