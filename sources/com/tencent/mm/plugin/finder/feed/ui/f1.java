package com.tencent.mm.plugin.finder.feed.ui;

import android.os.Message;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.loader.FinderAtFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;

/* loaded from: classes2.dex */
public final class f1 implements com.tencent.mm.sdk.platformtools.n3 {

    /* renamed from: d */
    public final /* synthetic */ FinderAtTimelineUI f104246d;

    public f1(FinderAtTimelineUI finderAtTimelineUI) {
        this.f104246d = finderAtTimelineUI;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int iT;
        kotlin.jvm.internal.o.g(message, "message");
        int i16 = message.what;
        FinderAtTimelineUI finderAtTimelineUI = this.f104246d;
        if (i16 == 1000) {
            com.tencent.mm.plugin.finder.feed.q qVar = finderAtTimelineUI.f103376x;
            if (qVar == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            RecyclerView.LayoutManager layoutManager = qVar.l().getRecyclerView().getLayoutManager();
            FinderLinearLayoutManager finderLinearLayoutManager = layoutManager instanceof FinderLinearLayoutManager ? (FinderLinearLayoutManager) layoutManager : null;
            iT = finderLinearLayoutManager != null ? finderLinearLayoutManager.t() : -1;
            FinderAtFeedLoader finderAtFeedLoader = finderAtTimelineUI.f103377y;
            if (finderAtFeedLoader == null) {
                kotlin.jvm.internal.o.o("feedLoader");
                throw null;
            }
            finderAtFeedLoader.c(iT, true);
        } else if (i16 == 1001) {
            com.tencent.mm.plugin.finder.feed.q qVar2 = finderAtTimelineUI.f103376x;
            if (qVar2 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            RecyclerView.LayoutManager layoutManager2 = qVar2.l().getRecyclerView().getLayoutManager();
            FinderLinearLayoutManager finderLinearLayoutManager2 = layoutManager2 instanceof FinderLinearLayoutManager ? (FinderLinearLayoutManager) layoutManager2 : null;
            iT = finderLinearLayoutManager2 != null ? finderLinearLayoutManager2.t() : -1;
            Object obj = message.obj;
            if (obj != null) {
                FinderAtFeedLoader finderAtFeedLoader2 = finderAtTimelineUI.f103377y;
                if (finderAtFeedLoader2 == null) {
                    kotlin.jvm.internal.o.o("feedLoader");
                    throw null;
                }
                DataBuffer dataListJustForAdapter = finderAtFeedLoader2.getDataListJustForAdapter();
                if (!(iT >= 0 && iT < dataListJustForAdapter.size())) {
                    dataListJustForAdapter = null;
                }
                sf2.j5 j5Var = dataListJustForAdapter != null ? (sf2.j5) dataListJustForAdapter.get(iT) : null;
                kotlin.jvm.internal.o.e(j5Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.BaseFinderFeed");
                if (kotlin.jvm.internal.o.b(obj, Long.valueOf(((BaseFinderFeed) j5Var).getFeedObject().getId()))) {
                    com.tencent.mm.sdk.platformtools.m2.j(finderAtTimelineUI.f103373u, "DISMISS_AT_FEED_TIP feedId:" + obj + " pos:" + iT, null);
                    FinderAtFeedLoader finderAtFeedLoader3 = finderAtTimelineUI.f103377y;
                    if (finderAtFeedLoader3 == null) {
                        kotlin.jvm.internal.o.o("feedLoader");
                        throw null;
                    }
                    finderAtFeedLoader3.c(iT, false);
                }
            }
        }
        return true;
    }
}
