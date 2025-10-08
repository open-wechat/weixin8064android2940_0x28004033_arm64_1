package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class tp implements gj2.c {

    /* renamed from: d */
    public final MMActivity f103242d;

    /* renamed from: e */
    public final String f103243e;

    /* renamed from: f */
    public final gp f103244f;

    /* renamed from: g */
    public final RefreshLoadMoreLayout f103245g;

    /* renamed from: h */
    public final RecyclerView f103246h;

    /* renamed from: i */
    public boolean f103247i;

    /* renamed from: m */
    public final s65.q1 f103248m;

    /* renamed from: n */
    public final oh5.g f103249n;

    public tp(MMActivity context, final gp presenter) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(presenter, "presenter");
        this.f103242d = context;
        this.f103243e = "Finder.FinderProfileTimelineContract.ProfileTimelineViewCallback";
        this.f103244f = presenter;
        this.f103247i = true;
        this.f103249n = oh5.h.a(sp.f103169d);
        oh5.g gVarA = oh5.h.a(jp.f101255d);
        View viewFindViewById = context.findViewById(R.id.m6e);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        RefreshLoadMoreLayout refreshLoadMoreLayout = (RefreshLoadMoreLayout) viewFindViewById;
        this.f103245g = refreshLoadMoreLayout;
        RecyclerView recyclerView = refreshLoadMoreLayout.getRecyclerView();
        this.f103246h = recyclerView;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        FinderLinearLayoutManager finderLinearLayoutManager = new FinderLinearLayoutManager(context);
        finderLinearLayoutManager.f124614x = 25.0f;
        ((ap.i) bv4.n0.c(ap.i.class)).getClass();
        finderLinearLayoutManager.f124615y = ((Number) a20.f118939a.w0().p()).intValue();
        finderLinearLayoutManager.f124616z = 100;
        recyclerView.setLayoutManager(finderLinearLayoutManager);
        recyclerView.setRecycledViewPool((androidx.recyclerview.widget.v2) ((oh5.n) gVarA).getValue());
        recyclerView.setTag(R.id.swn, Boolean.TRUE);
        recyclerView.setAdapter(new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.feed.FinderProfileTimelineContract$ProfileTimelinePresenter$buildItemCoverts$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type != 2) {
                    if (type != 4) {
                        if (type == 9) {
                            gp gpVar = presenter;
                            xm2.j7 j7Var = gpVar.E;
                            MMActivity context2 = gpVar.f100963d;
                            kotlin.jvm.internal.o.g(context2, "context");
                            com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context2).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
                            return new com.tencent.mm.plugin.finder.convert.xe(j7Var, gpVar, false, 0, jzVar != null ? jzVar.f126830m : 0);
                        }
                        if (type != 3001) {
                            if (type != 3002) {
                                j42.k.a(presenter.f100974r, type);
                                return new com.tencent.mm.plugin.finder.convert.l2();
                            }
                        }
                    }
                    gp gpVar2 = presenter;
                    return new com.tencent.mm.plugin.finder.convert.ag(gpVar2.E, gpVar2, false, 0, false, 28, null);
                }
                return new com.tencent.mm.plugin.finder.convert.ee(presenter, false, 0, false, 14, null);
            }
        }, presenter.n().getDataListJustForAdapter(), false));
        new com.tencent.mm.plugin.finder.ui.i6().b(recyclerView);
        this.f103248m = new hp(this, presenter);
        if (presenter.f100967h) {
            int dimension = (int) context.getResources().getDimension(R.dimen.dj);
            int dimension2 = (int) context.getResources().getDimension(R.dimen.cf);
            View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.d0x, (ViewGroup) null);
            ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
            layoutParams = layoutParams == null ? new ViewGroup.MarginLayoutParams(-1, dimension2) : layoutParams;
            layoutParams.height = dimension2;
            viewInflate.setMinimumHeight(dimension2);
            viewInflate.setLayoutParams(layoutParams);
            refreshLoadMoreLayout.setEnableRefresh(true);
            refreshLoadMoreLayout.setRefreshHeaderView(viewInflate);
            refreshLoadMoreLayout.setLimitTopRequest(dimension2 - dimension);
            refreshLoadMoreLayout.setRefreshTargetY(dimension - dimension2);
            refreshLoadMoreLayout.setDamping(1.6f);
        }
    }

    public final int a(int i16) {
        String str;
        DataBuffer dataBuffer;
        Object next;
        boolean z16;
        gp gpVar = this.f103244f;
        com.tencent.mm.plugin.finder.feed.model.s9 cache = gpVar.n().getCache();
        com.tencent.mm.plugin.finder.feed.model.d dVar = cache != null ? cache.f102469d : null;
        com.tencent.mm.plugin.finder.profile.uic.i2 i2Var = dVar instanceof com.tencent.mm.plugin.finder.profile.uic.i2 ? (com.tencent.mm.plugin.finder.profile.uic.i2) dVar : null;
        if (i2Var != null) {
            DataBuffer dataListJustForAdapter = gpVar.n().getDataListJustForAdapter();
            dl2.s sVar = dl2.t.f214868a;
            List listC = ph5.b0.c(i2Var.f116905b);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listC) {
                if (j42.i0.x((FinderObject) obj)) {
                    arrayList.add(obj);
                }
            }
            MMActivity activity = this.f103242d;
            kotlin.jvm.internal.o.g(activity, "activity");
            List listJ = sVar.j(arrayList, 2, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3());
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(listJ, 10));
            Iterator it = listJ.iterator();
            while (it.hasNext()) {
                arrayList2.add(dl2.t.f214868a.p((FinderItem) it.next()));
            }
            Iterator it5 = arrayList2.iterator();
            while (true) {
                boolean zHasNext = it5.hasNext();
                str = this.f103243e;
                if (!zHasNext) {
                    dataBuffer = dataListJustForAdapter;
                    next = null;
                    break;
                }
                next = it5.next();
                BaseFinderFeed baseFinderFeed = (BaseFinderFeed) next;
                baseFinderFeed.u1(true);
                boolean z17 = false;
                if (baseFinderFeed.getFeedObject().isUrlValid()) {
                    z16 = true;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j(str, "checkInsertFeed return isUrlValid " + j42.w.e(baseFinderFeed, true), null);
                    z16 = false;
                }
                dataBuffer = dataListJustForAdapter;
                if (((to2.w1) ((oh5.n) this.f103249n).getValue()).C3(104, baseFinderFeed.getItemId())) {
                    com.tencent.mm.sdk.platformtools.m2.j(str, "checkInsertFeed return isRead " + j42.w.e(baseFinderFeed, true), null);
                } else {
                    z17 = z16;
                }
                if (z17) {
                    break;
                }
                dataListJustForAdapter = dataBuffer;
            }
            BaseFinderFeed baseFinderFeed2 = (BaseFinderFeed) next;
            if (baseFinderFeed2 != null) {
                int i17 = i2Var.f116904a;
                int i18 = i16 + i17;
                if (i18 <= dataBuffer.size() && i18 >= 0) {
                    gpVar.n().getDataListJustForAdapter().add(i18, baseFinderFeed2);
                    ((hp) this.f103248m).onItemRangeInserted(i18, 1);
                    return i18;
                }
                com.tencent.mm.sdk.platformtools.m2.j(str, "checkInsertFeed return insertIndex:" + i18 + " initPos:" + i16 + " adPos:" + i17, null);
                return i18;
            }
        }
        return -1;
    }

    public final void e(RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager");
        int iW = ((FinderLinearLayoutManager) layoutManager).w() + 1;
        com.tencent.mm.sdk.platformtools.m2.j(this.f103243e, "[smoothScrollToNextPosition] nextPosition=" + iW, null);
        recyclerView.post(new rp(recyclerView, iW));
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f103242d;
    }

    public final RecyclerView getRecyclerView() {
        RecyclerView recyclerView = this.f103246h;
        if (recyclerView != null) {
            return recyclerView;
        }
        kotlin.jvm.internal.o.o("recyclerView");
        throw null;
    }
}
