package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView;
import com.tencent.mm.plugin.finder.feed.model.FinderTimelineFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class d4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderColumnFrameLayout f124017d;

    public d4(FinderColumnFrameLayout finderColumnFrameLayout) {
        this.f124017d = finderColumnFrameLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        oh5.f0 f0Var;
        DataBuffer<T> dataList;
        FinderColumnFrameLayout finderColumnFrameLayout = this.f124017d;
        finderColumnFrameLayout.getColumnFeedSelectorAdapter().d(false);
        to2.s sVar = finderColumnFrameLayout.f123130m;
        if (sVar != null) {
            int lastSnappedPosition = finderColumnFrameLayout.getLastSnappedPosition();
            DataBuffer dataBuffer = (DataBuffer) sVar.f366370s.getValue();
            String str = sVar.f366362h;
            if (dataBuffer == null) {
                com.tencent.mm.sdk.platformtools.m2.s(str, "Current feed list is null", null);
                return;
            }
            if (lastSnappedPosition < 0 || lastSnappedPosition >= dataBuffer.size()) {
                com.tencent.mm.sdk.platformtools.m2.e(str, "Invalid index: " + lastSnappedPosition + ", list size: " + dataBuffer.size(), null);
                return;
            }
            Object obj = dataBuffer.get(lastSnappedPosition);
            BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
            if (baseFinderFeed == null) {
                com.tencent.mm.sdk.platformtools.m2.s(str, "Feed at index " + lastSnappedPosition + " is not a BaseFinderFeed", null);
                return;
            }
            ((to2.w1) ((oh5.n) sVar.f366366o).getValue()).A3(20, ph5.b0.c(baseFinderFeed));
            FinderTimelineFeedLoader finderTimelineFeedLoader = sVar.f366361g;
            if (finderTimelineFeedLoader == null || (dataList = finderTimelineFeedLoader.getDataList()) == 0) {
                f0Var = null;
            } else {
                Iterator it = dataList.iterator();
                int i16 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i16 = -1;
                        break;
                    }
                    sf2.j5 j5Var = (sf2.j5) it.next();
                    if ((j5Var instanceof BaseFinderFeed) && j5Var.d(baseFinderFeed) == 0) {
                        break;
                    } else {
                        i16++;
                    }
                }
                if (i16 != -1) {
                    dataList.remove(i16);
                    Object obj2 = finderTimelineFeedLoader.f101783m;
                    FinderRecyclerView finderRecyclerView = obj2 instanceof FinderRecyclerView ? (FinderRecyclerView) obj2 : null;
                    if (finderRecyclerView != null) {
                        androidx.recyclerview.widget.c2 adapter = finderRecyclerView.getAdapter();
                        WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
                        if (wxRecyclerAdapter != null) {
                            wxRecyclerAdapter.notifyItemRangeRemoved(i16, 1);
                        }
                    }
                    com.tencent.mm.sdk.platformtools.m2.j(str, "Removed duplicate feed at index " + i16 + ": " + baseFinderFeed, null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s(str, "No duplicate found for feed at index " + lastSnappedPosition + ": " + baseFinderFeed, null);
                }
                f0Var = oh5.f0.f319900a;
            }
            if (f0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.s(str, "FeedLoader dataList is null", null);
            }
        }
    }
}
