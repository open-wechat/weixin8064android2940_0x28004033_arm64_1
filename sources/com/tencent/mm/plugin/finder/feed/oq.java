package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class oq extends mi {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oq(MMActivity context, nq presenter, int i16, int i17) {
        super(context, presenter, i16, i17);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(presenter, "presenter");
    }

    @Override // com.tencent.mm.plugin.finder.feed.r0
    public View g() {
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.r0
    public void p(ArrayList data) {
        kotlin.jvm.internal.o.g(data, "data");
        super.p(data);
        l0 l0Var = this.f103031e;
        kotlin.jvm.internal.o.e(l0Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.FinderRingtoneTimelineContract.Presenter");
        MMActivity mMActivity = this.f103030d;
        if (((nq) l0Var).f102721t) {
            RefreshLoadMoreLayout refreshLoadMoreLayoutL = l();
            View viewInflate = com.tencent.mm.ui.ad.b(mMActivity).inflate(R.layout.bs8, (ViewGroup) null);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
            refreshLoadMoreLayoutL.setLoadMoreFooter(viewInflate);
        }
        View viewFindViewById = mMActivity.findViewById(R.id.la3);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        if (recyclerView instanceof FinderRecyclerView) {
            FinderRecyclerView finderRecyclerView = (FinderRecyclerView) recyclerView;
            if (finderRecyclerView.getLayoutManager() instanceof LinearLayoutManager) {
                RecyclerView.LayoutManager layoutManager = finderRecyclerView.getLayoutManager();
                kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                FinderRecyclerView.h1(finderRecyclerView, (LinearLayoutManager) layoutManager, null, 2, null);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.mi, com.tencent.mm.plugin.finder.feed.r0
    public void s() {
        RecyclerView recyclerView = getRecyclerView();
        recyclerView.setItemAnimator(new pn2.l0());
        recyclerView.setHasFixedSize(true);
        l0 l0Var = this.f103031e;
        kotlin.jvm.internal.o.e(l0Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.FinderRingtoneTimelineContract.Presenter");
        nq nqVar = (nq) l0Var;
        BaseFinderFeed baseFinderFeed = nqVar.f102726y;
        if (baseFinderFeed != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedDetailRelUIContract.ViewCallback", "cache exist!,show cache first", null);
            ArrayList arrayListE = nqVar.e();
            if (arrayListE != null) {
                arrayListE.clear();
            }
            ArrayList arrayListE2 = nqVar.e();
            if (arrayListE2 != null) {
                arrayListE2.add(baseFinderFeed);
            }
            e().notifyDataSetChanged();
        }
        super.s();
    }
}
