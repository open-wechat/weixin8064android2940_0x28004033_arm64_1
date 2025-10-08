package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public final class oe extends com.tencent.mm.plugin.finder.feed.mi {

    /* renamed from: r */
    public final oh5.g f104592r;

    /* renamed from: s */
    public final oh5.g f104593s;

    /* renamed from: t */
    public final oh5.g f104594t;

    /* renamed from: u */
    public final oh5.g f104595u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oe(MMActivity context, ge presenter, int i16, int i17) {
        super(context, presenter, i16, i17);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(presenter, "presenter");
        this.f104592r = oh5.h.a(new le(context));
        this.f104593s = oh5.h.a(new he(context));
        this.f104594t = oh5.h.a(new me(context));
        this.f104595u = oh5.h.a(new ne(context));
    }

    @Override // com.tencent.mm.plugin.finder.feed.r0
    public View g() {
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.r0
    public void p(ArrayList data) {
        kotlin.jvm.internal.o.g(data, "data");
        super.p(data);
        RefreshLoadMoreLayout refreshLoadMoreLayoutL = l();
        MMActivity mMActivity = this.f103030d;
        View viewInflate = com.tencent.mm.ui.ad.b(mMActivity).inflate(R.layout.bk2, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        refreshLoadMoreLayoutL.setRefreshHeaderView(viewInflate);
        RefreshLoadMoreLayout refreshLoadMoreLayoutL2 = l();
        View viewInflate2 = com.tencent.mm.ui.ad.b(mMActivity).inflate(R.layout.bs8, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
        refreshLoadMoreLayoutL2.setLoadMoreFooter(viewInflate2);
        RefreshLoadMoreLayout.StickTopLoadingLayout stickTopLoadingLayout = (RefreshLoadMoreLayout.StickTopLoadingLayout) mMActivity.findViewById(R.id.ghe);
        stickTopLoadingLayout.setPadding(0, ((Number) ((oh5.n) this.f104592r).getValue()).intValue() + (((Number) ((oh5.n) this.f104593s).getValue()).intValue() / 2), 0, 0);
        l().setStickTopLoadingLayout(stickTopLoadingLayout);
        int dimension = (int) mMActivity.getResources().getDimension(R.dimen.zi);
        l().setLimitTopRequest(dimension - ((int) ((Number) ((oh5.n) this.f104595u).getValue()).floatValue()));
        l().setRefreshTargetY(-dimension);
        l().setDamping(1.6f);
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
        Pattern pattern = ah0.v.f3296a;
        ah0.v.I(e65.u.d(), new ie(this));
    }
}
