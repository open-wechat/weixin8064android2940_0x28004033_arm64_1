package com.tencent.mm.plugin.finder.search;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;

/* loaded from: classes2.dex */
public final class b2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderFeedSearchUI f118197d;

    public b2(FinderFeedSearchUI finderFeedSearchUI) {
        this.f118197d = finderFeedSearchUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderFeedSearchUI finderFeedSearchUI = this.f118197d;
        RecyclerView recyclerView = finderFeedSearchUI.L;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        if (!(recyclerView.getLayoutManager() instanceof LinearLayoutManager)) {
            return;
        }
        RecyclerView recyclerView2 = finderFeedSearchUI.L;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iW = ((LinearLayoutManager) layoutManager).w();
        RecyclerView recyclerView3 = finderFeedSearchUI.L;
        if (recyclerView3 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        RecyclerView.LayoutManager layoutManager2 = recyclerView3.getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iY = ((LinearLayoutManager) layoutManager2).y();
        if (iW > iY) {
            return;
        }
        while (true) {
            if (iW >= 0) {
                DataBuffer dataBuffer = finderFeedSearchUI.f118119z;
                if (iW < dataBuffer.size()) {
                    finderFeedSearchUI.U6(((sf2.j5) dataBuffer.get(iW)).getItemId(), iW, 2);
                }
            }
            if (iW == iY) {
                return;
            } else {
                iW++;
            }
        }
    }
}
