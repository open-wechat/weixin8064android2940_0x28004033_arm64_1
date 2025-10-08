package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class km extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderHorizontalVideoDrawerUIC f126908d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public km(FinderHorizontalVideoDrawerUIC finderHorizontalVideoDrawerUIC) {
        super(0);
        this.f126908d = finderHorizontalVideoDrawerUIC;
    }

    @Override // di5.a
    public Object invoke() {
        AppCompatActivity activity = this.f126908d.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        RecyclerView.LayoutManager layoutManager = ((pn) d05.z.f207384a.a(activity).a(pn.class)).G3().getRecyclerView().getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        return Boolean.valueOf(linearLayoutManager == null || linearLayoutManager.t() == 0);
    }
}
