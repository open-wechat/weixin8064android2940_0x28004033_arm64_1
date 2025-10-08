package com.tencent.mm.plugin.finder.live.wish.view;

import androidx.recyclerview.widget.t0;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes.dex */
public final class k extends t0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f113858b;

    public k(w wVar) {
        this.f113858b = wVar;
    }

    @Override // androidx.recyclerview.widget.t0
    public int c(int i16) {
        WxRecyclerAdapter wxRecyclerAdapter = this.f113858b.f113885b;
        kotlin.jvm.internal.o.d(wxRecyclerAdapter);
        int itemViewType = wxRecyclerAdapter.getItemViewType(i16);
        return (itemViewType == 2 || itemViewType == 3) ? 3 : 1;
    }
}
