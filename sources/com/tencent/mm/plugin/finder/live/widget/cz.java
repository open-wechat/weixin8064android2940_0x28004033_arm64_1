package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import wq4.vp0;

/* loaded from: classes14.dex */
public final class cz extends androidx.recyclerview.widget.n1 {

    /* renamed from: e */
    public final /* synthetic */ FinderLiveVisitorActiveDetailWidget f111495e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cz(FinderLiveVisitorActiveDetailWidget finderLiveVisitorActiveDetailWidget) {
        super(new bz());
        this.f111495e = finderLiveVisitorActiveDetailWidget;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        az holder = (az) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = this.f7856d.f7804e.get(i16);
        kotlin.jvm.internal.o.f(obj, "getItem(...)");
        vp0 vp0Var = (vp0) obj;
        holder.f111283d.setText(vp0Var.getString(1) + ' ' + vp0Var.getString(2));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        FinderLiveVisitorActiveDetailWidget finderLiveVisitorActiveDetailWidget = this.f111495e;
        View viewInflate = com.tencent.mm.ui.ad.b(finderLiveVisitorActiveDetailWidget.getContext()).inflate(R.layout.dob, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new az(finderLiveVisitorActiveDetailWidget, viewInflate);
    }
}
