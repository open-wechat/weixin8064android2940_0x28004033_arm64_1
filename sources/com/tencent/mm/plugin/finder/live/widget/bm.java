package com.tencent.mm.plugin.finder.live.widget;

import android.view.ViewGroup;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public final class bm extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveLoopBannerView f111349d;

    public bm(FinderLiveLoopBannerView finderLiveLoopBannerView) {
        this.f111349d = finderLiveLoopBannerView;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        LinkedList dataList = this.f111349d.getDataList();
        if (dataList != null) {
            return dataList.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        this.f111349d.d(holder, i16);
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        return this.f111349d.e(parent, i16);
    }
}
