package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;

/* loaded from: classes2.dex */
public final class g4 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ FinderColumnFrameLayout f124227d;

    public g4(FinderColumnFrameLayout finderColumnFrameLayout) {
        this.f124227d = finderColumnFrameLayout;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        DataBuffer dataBuffer = (DataBuffer) obj;
        FinderColumnFrameLayout finderColumnFrameLayout = this.f124227d;
        androidx.recyclerview.widget.c2 adapter = finderColumnFrameLayout.getRecyclerView().getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        to2.s sVar = finderColumnFrameLayout.f123130m;
        if (!(sVar != null && sVar.f366368q == finderColumnFrameLayout.getLastSnappedPosition())) {
            finderColumnFrameLayout.b(finderColumnFrameLayout.getLastSnappedPosition(), dataBuffer.size());
        }
        finderColumnFrameLayout.getRecyclerView().post(new f4(finderColumnFrameLayout));
    }
}
